package CoreEngine;
import java.util.*;

/**
 * NewLibMS 도서관 관리 시스템의 메인 제어 클래스
 *
 * @author (2023320023 이현회)
 * @version (2026.12.05)
 */
public class NewLibMS
{
    private String name;
    private UserDB userDB;
    private BookDB bookDB;
    private LoanDB loanDB;

    /**
     * NewLibMS 클래스의 객체 생성자
     */  
    public NewLibMS()
    {
        this.name = "NewLibMS System";
        this.userDB = new UserDB();
        this.bookDB = new BookDB();
        this.loanDB = new LoanDB();
    }
    
    /**
     * 신규 회원 가입 기능
     * 중복 학번 여부를 확인한 후 신규 이용자를 생성하여 UserDB에 저장합니다.
     * 
     * @param stID 이용자 학번
     * @param name 이용자 이름
     */
    public String registerUser(String stID, String name) {
        // 1. 학번 중복 확인
        if (userDB.search(stID) != null) {
            return "이미 등록된 학번입니다.\n";
        }
        // 2. 신규 이용자 객체 생성 및 DB 저장
        User newUser = new User(stID, name);
        userDB.save(newUser);
        return (name + " 이용자가 성공적으로 등록되었습니다.\n");
    }
    
    /**
     * 신규 책 등록 기능
     * BookDB에서 자동으로 도서 등록번호를 발급받아 신규 도서를 생성하고 저장합니다.
     * 
     * @param title 책 제목
     * @param author 저자
     */
    public String registerBook(String title, String author) {
        // 1. 자동 도서 등록번호 발급
        String generatedBookID = bookDB.getGenerateBookID();
        // 2. 신규 도서 객체 생성 및 DB 저장
        Book newBook = new Book(title, author, generatedBookID);
        bookDB.save(newBook);
        return ("도서 '" + title + "' 등록이 완료되었습니다. (등록번호: " + generatedBookID + ")");
    }
    
    /**
     * 도서 대출 기능
     * 이용자와 도서의 존재 여부 및 대출 가능 조건(도서 대출 중 여부, 이용자 최대 3권 제한)을 확인한 뒤 대출을 처리합니다.
     * 
     * @param stID 이용자 학번
     * @param bookID 대출할 도서 등록번호
     */
    public String borrowBook(String stID, String bookID)
    {
        String output = "";
        
        Book book = bookDB.search(bookID);
        User user = userDB.search(stID);

        if (user == null) {
            return "이용자를 찾을 수 없음!\n";
        } else if (book == null) {
            return"책을 찾을 수 없음!\n";
        } else {
            output += book.display();
            output += user.display();
        }

        boolean resultBook = book.check();
        boolean resultUser = user.check();

        if ((resultBook == false) && (resultUser == false)) {
            return output += "해당 책은 대출중! & 이용자는 3권까지만 대출 가능!\n";
        } else if ((resultBook == true) && (resultUser == false)) {
            return output += "책 대출가능! & 이용자는 3권까지만 대출 가능!\n";
        } else if ((resultBook == false) && (resultUser == true)) {
            return output += "해당 책은 대출중! & 이용자 대출 가능!\n";
        } else {
            output += "책 대출가능! & 이용자 대출 가능!\n";
        }

        Loan loan = new Loan(user, book);

        output += "\n=== 대출 확인증 ===\n";
        output += loan.display();
        loanDB.save(loan);

        output += "현재 총 대출 권수: " + user.loanData.size() + "권";
        output += "===================\n";
        
        return output;
    }
}