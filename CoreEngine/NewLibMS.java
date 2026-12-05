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
    public void borrowBook(String stID, String bookID)
    {
        Book book = bookDB.search(bookID);
        User user = userDB.search(stID);

        if (user == null) {
            System.out.println("이용자를 찾을 수 없음!");
            return;
        } else if (book == null) {
            System.out.println("책을 찾을 수 없음!");
            return;
        } else {
            book.display();
            user.display();
        }

        boolean resultBook = book.check();
        boolean resultUser = user.check();

        if ((resultBook == false) && (resultUser == false)) {
            System.out.println("해당 책은 대출중! & 이용자는 3권까지만 대출 가능!");
            return;
        } else if ((resultBook == true) && (resultUser == false)) {
            System.out.println("책 대출가능! & 이용자는 3권까지만 대출 가능!");
            return;
        } else if ((resultBook == false) && (resultUser == true)) {
            System.out.println("해당 책은 대출중! & 이용자 대출 가능!");
            return;
        } else {
            System.out.println("책 대출가능! & 이용자 대출 가능!");
        }

        Loan loan = new Loan(user, book);

        System.out.println("\n=== 대출 확인증 ===");
        loan.display();
        loanDB.save(loan);

        System.out.println("현재 총 대출 권수: " + user.loanData.size() + "권");
        System.out.println("===================");
    }
}