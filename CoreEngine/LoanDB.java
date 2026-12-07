package CoreEngine;
import java.util.*;

/**
 * LoanDB 도서 대출 정보를 관리하는 클래스
 *
 * @author (2023320023 이현회)
 * @version (2026.12.07)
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
     * removeLoan - 대출 객체를 삭제하는 메소드
     *
     * @param loan 삭제할 대출 객체
     */
    public void removeLoan(Loan loan)
    {
        loanDB.remove(loan);
    }
}