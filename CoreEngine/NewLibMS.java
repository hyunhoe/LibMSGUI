package CoreEngine;
import java.util.*;

/**
 * NewLibMS 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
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
     * 예제 메소드 - 이 주석을 사용자에 맞게 바꾸십시오
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 더하기 y의 결과값을 반환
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