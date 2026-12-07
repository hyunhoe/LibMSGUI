package CoreEngine;
import java.util.*;
/**
 * User 도서관 이용자의 정보를 관리하는 클래스
 *
 * @author (2023320030 권종빈)
 * @version (2026.12.07)
 */
public class User
{
    private String stID;
    private String name;
    ArrayList<Loan> loanData;

    /**
     * User 클래스의 객체 생성자
     * 
     * @param stID 학번
     * @param name 이름
     */
    public User(String stID, String name)
    {
        this.stID = stID;
        this.name = name;
        this.loanData = new ArrayList<Loan>();
    }

    /**
     * getStID - priavte 필드인 학번을 리턴해주는 메소드
     *
     * @return stID 학번
     */
    public String getStID()
    {
        return stID;
    }

    /**
     * display - 이용자 정보를 리턴해주는 메소드
     * 
     * @return 이용자 정보
     */
    public String display()
    {
        return ("학번 :" + stID + "\n" + "이름 :" + name + "\n");
    }

    /**
     * check - 이용자의 대출 가능 여부를 확인하고 결과를 리턴해주는 메소드
     *
     * @return 대출 권수가 3권 미만이면 true, 3권 이상이면 false
     */
    public boolean check()
    {
        boolean resultUser = loanData.size() < 3;
        return resultUser;
    }

    /**
     * deleteLink - 대출 객체와의의 링크를 삭제하는 메소드
     *
     * @param loan 대출 객체
     */
    public void deleteLink(Loan loan)
    {
        this.loanData.remove(loan);
    }
}