package CoreEngine;
import java.time.*;

/**
 * Return 도서 반납 정보를 관리하는 클래스
 *
 * @author (2023320023 이현회)
 * @version (2026.12.07)
 */
public class Return
{
    private LocalDate loanDate;             //책 대출 날짜
    private LocalDate returnDate;           //책 반납 날짜
    private String stID;                    //이용자의 학번
    private String bookID;                  //책 등록번호

    /**
     * Return 클래스의 객체 생성자
     * 
     * @param loanDate 반납하려는 책의 대출 일시
     * @param stID 반납하는 User의 stID
     * @param bookID 반납하는 Book의 bookID
     */
    public Return(LocalDate loanDate, String stID, String bookID)
    {
        this.loanDate = loanDate;                   //전달받은 대출 날짜 저장
        this.returnDate = LocalDate.now();          //현재 날짜를 반납 날짜로 저장
        this.stID = stID;                           //전달받은 이용자의 학번 저장
        this.bookID = bookID;                       //전달받은 책 등록번호 저장
    }

    /**
     * display - 반납 정보를 리턴해주는 메소드
     * 
     * @return 반납 정보
     */
    public String display()
    {
        return ("대출일시: " + loanDate + "\n반납일시: " + returnDate + "\n학번: " + stID + "\n책ID: " + bookID) + "\n";                 //책 등록번호 출력
    }
}