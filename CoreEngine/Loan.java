package CoreEngine;
import java.time.*;

/**
 * Loan 도서 대출 정보를 관리하는 클래스
 *
 * @author (2023320023 이현회)
 * @version (2026.12.07)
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
     * display - 대출 정보를 리턴해주는 메소드
     * 
     * @return 대출 정보
     */
    public String display()
    {
        return (borrower.display() + "\n\n" + borrowedBook.display() + "\n\n" + 
        "대출일시 : " + loanDate + "\n" + "반납기한 : " + dueDate + "\n" + borrower.loanData.size() + "권 대출 중 입니다.") + "\n";
    }

    /**
     * findUser - 대출 객체와 링크된 이용자 객체를 찾아 리턴해주는 메소드
     *
     * @return borrower 링크된 이용자 객체
     */
    public User findUser()
    {
        return borrower;
    }

    /**
     * deleteLink - 이용자 객체와 책 객체와의 링크를 삭제하는 메소드
     */
    public void deleteLink()
    {
        this.borrower = null;
        this.borrowedBook = null;
    }

    /**
     * getLoanDate - 대출일시를 리턴해주는 메소드
     *
     * @return loanDate 대출일시
     */
    public LocalDate getLoanDate()
    {
        return loanDate;
    }
}