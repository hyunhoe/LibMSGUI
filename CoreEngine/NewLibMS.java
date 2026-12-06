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