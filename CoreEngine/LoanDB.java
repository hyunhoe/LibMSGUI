package CoreEngine;
import java.util.*;

/**
 * LoanDB 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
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
}