package FrameGUI;
import javax.swing.*;
import java.awt.event.*;

/**
 * MyListener 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
 */
public class MyListener implements ActionListener
{
    private JTextField myStID;
    private JTextField myBookID;
    private JComboBox<String> myCB;
    private JTextArea myTA;
    private JButton run;
    private JButton clear;
    
    /**
     * MyFrame 클래스의 객체 생성자
     */
    public MyListener(JTextField myStID, JTextField myBookID, JComboBox<String> myCB, JTextArea myTA, JButton run, JButton clear)
    {
        this.myStID = myStID;
        this.myBookID = myBookID;
        this.myCB = myCB;
        this.myTA = myTA;
        this.run = run;
        this.clear = clear;
    }
    
    /**
     * 예제 메소드 - 이 주석을 사용자에 맞게 바꾸십시오
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 더하기 y의 결과값을 반환
     */
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource() == run){
            String stID = myStID.getText();
            String bookID = myBookID.getText();
            
            switch(myCB.getSelectedIndex()){
                case 0 :
                    myTA.append("학번" + stID + "의 이용자가 등록번호" + bookID + "의 책을 대출했습니다.");
            }
        }
        else if(e.getSource() == clear){
            myTA.setText("");
        }
    }
}