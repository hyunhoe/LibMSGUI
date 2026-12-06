package FrameGUI;
import javax.swing.*;
import java.awt.*;

/**
 * MyPanel 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
 */
public class MyPanel extends JPanel
{
    /**
     * MyPanel 클래스의 객체 생성자
     */
    public MyPanel()
    {
        this.setBackground(Color.GRAY);
        
        JTextField mystID = new JTextField(20);
        this.add(new JLabel("이용자 학번 : "));
        this.add(mystID);
        
        JTextField mybookID = new JTextField(20);
        this.add(new JLabel("책 등록번호 : "));
        this.add(mybookID);
        
        String[] items = {"대출"};
        
        JButton Run = new JButton("실행");
        JButton Clear = new JButton("Clear");
        
        
        JComboBox myCB = new JComboBox<String>(items);
        this.add(myCB);
        
        MyListener listener = new MyListener();
        myCB.addActionListener(listener);
    }
}