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
    protected JTextField myStID;
    protected JTextField myName;
    protected JTextField myBookID;
    protected JTextField myTitle;
    protected JTextField myAuthor;
    protected JComboBox<String> myCB;
    protected JButton run;
    protected JButton clear;
    protected JTextArea myTA;
    
    
    /**
     * MyPanel 클래스의 객체 생성자
     */
    public MyPanel()
    {
        this.setBackground(Color.GRAY);
        this.setLayout(new BorderLayout());
        
        JPanel top = new JPanel(new GridLayout(7, 2, 5, 5));
        
        myStID = new JTextField(20);
        top.add(new JLabel("이용자 학번 : "));
        top.add(myStID);
        
        myName = new JTextField(20);
        top.add(new JLabel("이용자 이름 : "));
        top.add(myName);
        
        myBookID = new JTextField(20);
        top.add(new JLabel("책 등록번호 : "));
        top.add(myBookID);
        
        myTitle = new JTextField(20);
        top.add(new JLabel("책 제목 : "));
        top.add(myTitle);
        
        myAuthor = new JTextField(20);
        top.add(new JLabel("책 저자 : "));
        top.add(myAuthor);
        
        String[] items = {"대출", "이용자 등록", "책 등록", "반납", "대출 중인 책 출력", "대출 가능한 책 출력"};
        
        myCB = new JComboBox<String>(items);
        top.add(new JLabel("선택"));
        top.add(myCB);
        
        run = new JButton("실행");
        clear = new JButton("Clear");
        
        top.add(run);
        top.add(clear);
        
        myTA = new JTextArea();
        JScrollPane scrollTA = new JScrollPane(myTA);
        this.add(scrollTA, BorderLayout.CENTER);
        
        this.add(top, BorderLayout.NORTH);
        
        MyListener listener = new MyListener(this);
        run.addActionListener(listener);
        clear.addActionListener(listener);
    }
}