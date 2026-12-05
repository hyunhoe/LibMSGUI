package CoreEngine;

/**
 * Book 책에 대한 클래스
 *
 * @author (2023320035 윤효준)
 * @version (2026.12.05)
 */
public class Book
{
    private String title;
    private String author;
    private String bookID;
    Loan loanData;

    /**
     * Book 클래스의 객체 생성자
     */
    public Book()
    {
        this.title = title;
        this.author = author;
        this.bookID = bookID;
        this.loanData = null;
    }

    /**
     * display - 책 정보를 화면에 출력하는 메소드
     */
    public void display()
    {
        System.out.println("책 제목: " + title);
        System.out.println("저자: " + author);
        System.out.println("책 등록번호: " + bookID);
    }

    /**
     * check - 책의 대출 가능 여부를 확인하는 메소드
     *
     * @return 대출 가능하면 true, 대출 중이면 false
     */
    public boolean check()
    {
        boolean resultBook = (loanData == null);
        return resultBook;
    }

    /**
     * getBookID - private 필드인 책 등록번호를 반환하는 메소드
     *
     * @return 책 등록번호
     */
    public String getBookID()
    {
        return bookID;
    }
}