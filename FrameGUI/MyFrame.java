package FrameGUI;
import javax.swing.*;

/**
 * MyFrame 프레임 클래스
 *
 * @author (2023320030 권종빈)
 * @version (2026.12.07)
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