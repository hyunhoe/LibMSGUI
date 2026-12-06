package FrameGUI;
import javax.swing.*;

/**
 * MyFrame 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
 */
public class MyFrame extends JFrame
{
    /**
     * MyFrame 클래스의 객체 생성자
     */
    public MyFrame()
    {
        this.setTitle("도서관관리시스템");
        this.setSize(400,500);
        
        MyPanel myPanel = new MyPanel();
        this.add(myPanel);
        
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
    }
}