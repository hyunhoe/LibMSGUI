package FrameGUI;
import javax.swing.*;
import java.awt.*;

/**
 * MyPanel 패널 클래스
 *
 * @author (2023320023 이현회)
 * @version (2026.12.07)
 */
public class MyPanel extends JPanel
{
    protected JTextField myStIDTF;
    protected JTextField myNameTF;
    protected JTextField myBookIDTF;
    protected JTextField myTitleTF;
    protected JTextField myAuthorTF;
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
        
        myStIDTF = new JTextField(20);
        top.add(new JLabel("이용자 학번 : "));
        top.add(myStIDTF);
        
        myNameTF = new JTextField(20);
        top.add(new JLabel("이용자 이름 : "));
        top.add(myNameTF);
        
        myBookIDTF = new JTextField(20);
        top.add(new JLabel("책 등록번호 : "));
        top.add(myBookIDTF);
        
        myTitleTF = new JTextField(20);
        top.add(new JLabel("책 제목 : "));
        top.add(myTitleTF);
        
        myAuthorTF = new JTextField(20);
        top.add(new JLabel("책 저자 : "));
        top.add(myAuthorTF);
        
        String[] items = {"대출", "이용자 등록", "책 등록", "반납", "대출 중인 책 출력", "대출 가능한 책 출력"};
        
        myCB = new JComboBox<String>(items);
        top.add(new JLabel("선택 : "));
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