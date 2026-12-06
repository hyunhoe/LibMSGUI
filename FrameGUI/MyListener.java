package FrameGUI;
import javax.swing.*;
import java.awt.event.*;
import CoreEngine.NewLibMS;

/**
 * MyListener 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
 */
public class MyListener implements ActionListener
{
    protected MyPanel myPanel;
    protected NewLibMS newLibMS;
    
    /**
     * MyFrame 클래스의 객체 생성자
     */
    public MyListener(MyPanel myPanel)
    {
        this.myPanel = myPanel;
        this.newLibMS = new NewLibMS();
    }
    
    /**
     * 예제 메소드 - 이 주석을 사용자에 맞게 바꾸십시오
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 더하기 y의 결과값을 반환
     */
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource() == myPanel.run){
            String stID = myPanel.myStID.getText();
            String name = myPanel.myName.getText();
            String bookID = myPanel.myBookID.getText();
            String title = myPanel.myTitle.getText();
            String author = myPanel.myAuthor.getText();
            
            switch(myPanel.myCB.getSelectedIndex()){
                case 0 :
                    myPanel.myTA.append(newLibMS.borrowBook(stID, bookID));
                    break;
                    
                case 1 : 
                    myPanel.myTA.append(newLibMS.registerUser(stID, name));
                    break;
                    
                case 2 :
                    myPanel.myTA.append(newLibMS.registerBook(title, author));
                    break;
                    
                case 3 : 
                    myPanel.myTA.append(newLibMS.returnBook(bookID));
                    break;
                    
                case 4 :
                    myPanel.myTA.append(newLibMS.displayBooksOnLoan());
                    break;
                    
                case 5 : 
                    myPanel.myTA.append(newLibMS.displayBooksForLoan());
                    break;
            }
        }
        else if(e.getSource() == myPanel.clear){
            myPanel.myTA.setText("");
        }
    }
}