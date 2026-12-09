package CoreEngine;
import java.util.*;

/**
 * NewLibMS 도서관 관리 시스템의 메인 제어 클래스
 *
 * @author (2023320023 이현회)
 * @version (2026.12.07)
 */
public class NewLibMS
{
    private String name;
    private UserDB userDB;
    private BookDB bookDB;
    private LoanDB loanDB;
    private ReturnDB returnDB;

    /**
     * NewLibMS 클래스의 객체 생성자
     */  
    public NewLibMS()
    {
        this.name = "SM도서관";
        this.userDB = new UserDB();
        this.bookDB = new BookDB();
        this.loanDB = new LoanDB();
        this.returnDB = new ReturnDB();
    }

    /**
     * 신규 회원 가입 기능
     * 중복 학번 여부를 확인한 후 신규 이용자를 생성하여 UserDB에 저장합니다.
     * 
     * @param stID 이용자 학번
     * @param name 이용자 이름
     * 
     * @return name + " 이용자가 성공적으로 등록되었습니다.\n" 
     */
    public String registerUser(String stID, String name) {
        // 1. 학번 중복 확인
        if(userDB.search(stID) != null){
            return "[ 이미 등록된 학번입니다. ]\n\n\n";
        }
        // 2. 신규 이용자 객체 생성 및 DB 저장
        User newUser = new User(stID, name);
        userDB.save(newUser);
        return (name + " 이용자가 성공적으로 등록되었습니다.\n\n\n");
    }

    /**
     * 신규 책 등록 기능
     * BookDB에서 자동으로 도서 등록번호를 발급받아 신규 도서를 생성하고 저장합니다.
     * 
     * @param title 책 제목
     * @param author 저자
     * 
     * @return "도서 '" + title + "' 등록이 완료되었습니다. (등록번호: " + generatedBookID + ")"
     */
    public String registerBook(String title, String author) {
        // 1. 자동 도서 등록번호 발급
        String generatedBookID = bookDB.getGenerateBookID();
        // 2. 신규 도서 객체 생성 및 DB 저장
        Book newBook = new Book(title, author, generatedBookID);
        bookDB.save(newBook);
        return ("도서 '" + title + "' 등록이 완료되었습니다. (등록번호: " + generatedBookID + "\n\n\n");
    }

    /**
     * 도서 대출 기능
     * 이용자와 도서의 존재 여부 및 대출 가능 조건(도서 대출 중 여부, 이용자 최대 3권 제한)을 확인한 뒤 대출을 처리합니다.
     * 
     * @param stID 이용자 학번
     * @param bookID 대출할 도서 등록번호
     * 
     * @return output GUI에 화면에 표시할 문자열
     */
    public String borrowBook(String stID, String bookID)
    {
        String output = "";

        Book book = bookDB.search(bookID);
        User user = userDB.search(stID);

        if(user == null && book == null){
            return "[ 이용자와 책을 찾을 수 없음 ]\n\n";
        }
        else if(user == null){
            return "[ 이용자를 찾을 수 없음 ]\n\n";
        }
        else if(book == null){
            return"[ 책을 찾을 수 없음 ]\n\n";
        }
        else{
            output += book.display() + "\n" + "===================\n";
            output += user.display() + "\n\n";
        }

        boolean resultBook = book.check();
        boolean resultUser = user.check();

        if((resultBook == false) && (resultUser == false)){
            return output += "[ 대출 중인 책이므로 대출이 불가능합니다. 이용자는 3권까지만 대출 가능하므로 대출이 불가능합니다. ]\n\n\n";
        }
        else if((resultBook == true) && (resultUser == false)) {
            return output += "[ 책은 대출 가능. 이용자는 3권까지만 대출 가능하므로 대출이 불가능합니다. ]\n\n\n";
        }
        else if((resultBook == false) && (resultUser == true)) {
            return output += "[ 이용자는 대출 가능. 대출 중인 책이므로 대출이 불가능합니다. ]\n\n\n";
        }
        else{
            output += "[ 대출 가능 ]\n\n";
        }

        Loan loan = new Loan(user, book);

        output += "\n=== [ 대출 정보 ] ===\n";
        output += loan.display();
        output += "====================\n\n\n";

        loanDB.save(loan);
        
        return output;
    }

    /**
     * 도서 반납 기능
     * 도서의 존재 여부 및 현재 대출 중 상태를 확인한 뒤, 기존 대출 객체의 링크를 모두 해제하고 반납 기록을 생성·저장합니다.
     *
     * @param bookID 반납하려는 도서의 등록번호
     * 
     * @return output GUI에 화면에 표시할 문자열
     */
    public String returnBook(String bookID)
    {
        String output = "";

        // 1. 책 검색 및 1차 alt(존재 여부 확인)
        Book book = bookDB.search(bookID);

        if(book == null){
            return "[ 책을 찾을 수 없습니다. ]\n\n\n";
        }
        else{
            output += book.display();
        }

        // 2. 반납 가능 여부 확인 및 2차 alt(대출 중 상태 확인)
        boolean resultBook = book.check();
        if(resultBook == true){
            return "[ 대출 중인 책이 아니므로 반납이 불가능합니다. ]\n\n\n";
        }
        else{
            output += "[ 책 반납 가능 ]\n\n\n";
        }

        // 3. Book 객체와 링크된 기존 Loan 객체 조회
        Loan temporaryLoan = book.findLoan();
        // 4. Loan 객체와 링크된 대출자(User) 객체 조회
        User user = temporaryLoan.findUser();
        // 5. Book 객체의 Loan 링크 해제
        book.deleteLink();
        // 6. Loan 객체 내부 User와 Book을 null로 초기화하여 링크 해제
        temporaryLoan.deleteLink();
        // 7. User 객체의 대출 목록에서 해당 Loan 링크 해제
        user.deleteLink(temporaryLoan);
        // 8. LoanDB에서 완료된 Loan 객체 삭제
        loanDB.removeLoan(temporaryLoan);
        // 9. 반납 기록(Return) 객체 생성
        Return returnRecord = new Return(temporaryLoan.getLoanDate(), user.getStID(), bookID);
        // 10. 반납 확인증(반납 정보) 및 잔여 대출 권수 출력
        output += "\n==== 반납정보 ====\n";
        output += user.display();
        output += book.display();
        output += returnRecord.display();
        output += "===================\n\n\n";
        // 11. 반납 기록을 ReturnDB에 저장
        returnDB.save(returnRecord);       

        return output;
    }

    /**
     * displayBooksOnLoan - 대출 중인 책을 모두 리턴해주는 메소드
     *
     * @return 대출 중인 책 목록
     */
    public String displayBooksOnLoan()
    {
        return bookDB.displayBooksOnLoan();
    }

    /**
     * displayBooksForLoan - 대출 가능한 책을 모두 리턴해주는 메소드
     *
     * @return 대출 가능한 책 목록
     */
    public String displayBooksForLoan()
    {
        return bookDB.displayBooksForLoan();
    }
}