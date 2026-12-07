package CoreEngine;

/**
 * Book 책에 대한 클래스
 *
 * @author (2023320035 윤효준)
 * @version (2026.12.07)
 */
public class Book
{
    private String title;
    private String author;
    private String bookID;
    Loan loanData;

    /**
     * Book 클래스의 객체 생성자
     * @param title 제목
     * @param author 저자
     * @param bookID 책 등록번호
     */
    public Book(String title, String author, String bookID)
    {
        this.title = title;
        this.author = author;
        this.bookID = bookID;
        this.loanData = null;
    }

    /**
     * display - 책 정보를 리턴해주는 메소드
     * 
     * @return 책 정보
     */
    public String display()
    {
        return ("책 제목: " + title + "\n" + "저자: " + author + "\n" + "책 등록번호: " + bookID + "\n");
    }

    /**
     * check - 책의 대출 가능 여부를 확인하고 결과를 리턴해주는 메소드
     *
     * @return 대출 가능하면 true, 대출 중이면 false
     */
    public boolean check()
    {
        boolean resultBook = (loanData == null);
        return resultBook;
    }

    /**
     * getBookID - private 필드인 책 등록번호를 리턴해주는 메소드
     *
     * @return bookID 책 등록번호
     */
    public String getBookID()
    {
        return bookID;
    }

    /**
     * findLoan - 책 객체와 링크된 대출 객체를 찾아 리턴해주는 메소드
     *
     * @return 링크된 대출 객체
     */
    public Loan findLoan()
    {
        return loanData;
    }

    /**
     * deleteLink - 대출 객체와의 링크를 삭제하는 메소드
     */
    public void deleteLink()
    {
        this.loanData = null;
    }
}