package CoreEngine;
import java.util.*;

/**
 * ReturnDB 반납 객체를 저장하는 클래스
 *
 * @author (2023320023 이현회)
 * @version (2026.12.07)
 */
public class ReturnDB
{
    private ArrayList<Return> returnDB; // ArrayList

    /**
     * ReturnDB 클래스의 객체 생성자
     */
    public ReturnDB()
    {
        this.returnDB = new ArrayList<Return>();
    }

    /**
     * save - 반납기록을 저장하는 메소드
     *
     * @param  returnRecord 반납기록
     */
    public void save(Return returnRecord)
    {
        this.returnDB.add(returnRecord);
    }
}