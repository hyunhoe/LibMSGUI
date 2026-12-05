package CoreEngine;
import java.time.*;

/**
 * Loan 도서 대출 정보를 관리하는 클래스
 *
 * @author (2023320023 이현회)
 * @version (2026.12.05)
 */
public class Loan
{
    private LocalDate loanDate;
    private LocalDate dueDate;
    private User borrower;
    private Book borrowedBook;
    
    /**
     * Loan 클래스의 객체 생성자
     * 
     * @param user 대출하는 이용자(User) 객체
     * @param book 대출되는 도서(Book) 객체
     */
    public Loan(User user, Book book)
    {
        this.loanDate = LocalDate.now();
        this.dueDate = loanDate.plusDays(14);
        this.borrower = user;
        this.borrowedBook = book;
        
        user.loanData.add(this);
        book.loanData = this;
    }

    /**
     * display - 대출 정보를 화면에 출력하는 메소드
     */
    public void display()
    {
        borrower.display();
        borrowedBook.display();
        System.out.print("대출일시 : " + loanDate);
        System.out.print("반납기한 : " + dueDate);
    }
}