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
        
        this.setLayout(new BorderLayout());
        
        JPanel top = new JPanel(new GridLayout(4, 2, 5, 5));
        
        JTextField mystID = new JTextField(20);
        top.add(new JLabel("이용자 학번 : "));
        top.add(mystID);
        
        JTextField mybookID = new JTextField(20);
        top.add(new JLabel("책 등록번호 : "));
        top.add(mybookID);
        
        String[] items = {"대출"};
        
        JButton Run = new JButton("실행");
        JButton Clear = new JButton("Clear");
        
        
        JComboBox myCB = new JComboBox<String>(items);
        top.add(new JLabel("선택"));
        top.add(myCB);
        
        JButton run = new JButton("실행");
        JButton clear = new JButton("Clear");
        top.add(run);
        top.add(clear);
        
        JTextArea myTA = new JTextArea();
        JScrollPane scrollTA = new JScrollPane(myTA);
        this.add(scrollTA);
        
        this.add(top, BorderLayout.NORTH);
        
        MyListener listener = new MyListener();
        myCB.addActionListener(listener);
    }
}