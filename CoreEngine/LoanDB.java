package CoreEngine;
import java.util.*;

/**
 * LoanDB 도서 대출 정보를 관리하는 클래스
 *
 * @author (2023320023 이현회)
 * @version (2026.12.05)
 */
public class LoanDB
{
    private ArrayList<Loan> loanDB;

    /**
     * LoanDB 클래스의 객체 생성자
     */
    public LoanDB()
    {
        this.loanDB = new ArrayList<Loan>();
    }

    /**
     * save - 대출 정보를 저장하는 메소드
     * 
     * @param loan 새로 추가할 대출 객체(Loan)
     */
    public void save(Loan loan)
    {
        this.loanDB.add(loan);
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public void removeLoan(Loan loan)
    {
        loanDB.remove(loan);
    }
}