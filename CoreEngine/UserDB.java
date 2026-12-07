package CoreEngine;
import java.util.*;

/**
 * UserDB 도서관 이용자 데이터베이스 관리하는 클래스
 *
 * @author (2023320030 권종빈)
 * @version (2026.12.07)
 */
public class UserDB
{
    private TreeSet<User> userDB;

    /**
     * UserDB 객체 생성자
     * 학번(stID)을 기준으로 오름차순 정렬되는 TreeSet을 초기화합니다.
     */
    public UserDB()
    {
        userDB = new TreeSet<User>((u1, u2) -> u1.getStID().compareTo(u2.getStID()));
    }

    /**
     * search - 학번으로 등록된 이용자를 검색하는 메소드
     *
     * @param stID 이용자의 학번
     * @return 동일한 학번 존재 시 user 반환, 없을 시 null 반환
     */
    public User search(String stID)
    {
        for(User user : userDB){
            if(stID.equals(user.getStID())){
                return user;
            }
        }
        return null;
    }

    /**
     * save - 이용자를 이용자DB에 저장하는 메소드
     * @param user 이용자
     */
    public void save(User user)
    {
        userDB.add(user);
    }
}