package CoreEngine;
import java.util.*;

/**
 * BookDB 책 정보를 저장하는 클래스
 *
 * @author (2023320035 윤효준)
 * @version (2026.12.05)
 */
public class BookDB
{
    private TreeSet<Book> bookDB;
    private int nextID;

    /**
     * BookDB 클래스의 객체 생성자
     */
    public BookDB()
    {
        bookDB = new TreeSet<Book>((b1, b2) -> b1.getBookID().compareTo(b2.getBookID()));
        this.nextID = 1;
    }

    /**
     * getGenerateBookID - 새로운 책 등록번호를 자동으로 생성해주는 메소드
     * 
     * @return 자동 생성된 책 등록번호
     */
    public String getGenerateBookID()
    {
        return String.format("B%06d", nextID++);
    }

    /**
     * search - 책 등록번호로 책을 검색하는 메소드
     *
     * @param bookID 책 등록번호
     * @return 검색한 책, 없으면 null
     */
    public Book search(String bookID)
    {
        for(Book book : bookDB){
            if(book.getBookID().equals(bookID)){
                return book;
            }
        }
        return null;
    }

    /**
     * save - 신규 책을 목록에 저장하는 메소드
     *
     * @param book 저장한 책 객체
     */
    public void save(Book book)
    {
        bookDB.add(book);
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public String displayBooksOnLoan()
    {
        String output = "";
        boolean anyBooksOnLoan = false;
        
        Iterator<Book> it = bookDB.iterator();
        while(it.hasNext()){
            Book book = it.next();
            boolean resultBook = book.check();
            if(resultBook == false){
                    output += book.display();
                    output += "\n";
                    anyBooksOnLoan = true;
            }
        }
        
        if(anyBooksOnLoan == false){
            return "[ 대출 중인 책이 존재하지 않습니다 ]";
        }
        else{
            output += "[ 대출 중인 책 모두 출력 완료 ]";
            return output;
        }
    }
    
    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public String displayBooksForLoan()
    {
        String output = "";
        boolean anyBooksForLoan = false;
        
        Iterator<Book> it = bookDB.iterator();
        while(it.hasNext()){
            Book book = it.next();
            boolean resultBook = book.check();
            if(resultBook == false){
                    output += book.display();
                    output += "\n";
                    anyBooksForLoan = true;
            }
        }
        
        if(anyBooksForLoan == false){
            return "[ 대출 가능한 책이 존재하지 않습니다 ]";
        }
        else{
            output += "[ 대출 가능한 책 모두 출력 완료 ]";
            return output;
        }
    }
}