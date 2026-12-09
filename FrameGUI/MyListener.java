package FrameGUI;
import javax.swing.*;
import java.awt.event.*;
import CoreEngine.NewLibMS;

/**
 * MyListener 리스너 클래스
 *
 * @author (2023320035 윤효준)
 * @version (2026.12.07)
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
     * actionPerformed - 버튼을 눌렀을때 실행되는 메소드 
     *
     * @param  e 이벤트 객체
     */
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource() == myPanel.run){
            String stID = myPanel.myStIDTF.getText();
            String name = myPanel.myNameTF.getText();
            String bookID = myPanel.myBookIDTF.getText();
            String title = myPanel.myTitleTF.getText();
            String author = myPanel.myAuthorTF.getText();

            switch(myPanel.myCB.getSelectedIndex()){
                case 0 :
                    if(stID.length() == 0 && bookID.length() == 0){
                        myPanel.myTA.append("학번과 책 등록번호를 입력해주세요.\n\n\n");
                        break;
                    }
                    else if(stID.length() == 0){
                        myPanel.myTA.append("학번을 입력해주세요.\n\n\n");
                        break;
                    }
                    else if(bookID.length() == 0){
                        myPanel.myTA.append("책 등록번호를 입력해주세요.\n\n\n");
                        break;
                    }
                    else{
                        myPanel.myTA.append(newLibMS.borrowBook(stID, bookID));
                        break;
                    }

                case 1 : 
                    if(stID.length() == 0 && name.length() == 0){
                        myPanel.myTA.append("학번과 이름을 입력해주세요.\n\n\n");
                        break;
                    }                  
                    else if(stID.length() == 0){
                        myPanel.myTA.append("학번을 입력해주세요.\n\n\n");
                        break;
                    }
                    else if(name.length() == 0){
                        myPanel.myTA.append("이름을 입력해주세요.\n\n\n");
                        break;
                    }
                    else{
                        myPanel.myTA.append(newLibMS.registerUser(stID, name));
                        break;
                    }

                case 2 :
                    if(title.length() == 0 && author.length() == 0){
                        myPanel.myTA.append("책 제목과 저자명을 입력해주세요.\n\n\n");
                        break;
                    }
                    else if(title.length() == 0){
                        myPanel.myTA.append("책 제목을 입력해주세요.\n\n\n");
                        break;
                    }
                    else if(author.length() == 0){
                        myPanel.myTA.append("저자명을 입력해주세요.\n\n\n");
                        break;
                    }
                    else{        
                        myPanel.myTA.append(newLibMS.registerBook(title, author));
                        break;
                    }

                case 3 : 
                    if(bookID.length() == 0){
                        myPanel.myTA.append("반납할 책 등록번호를 입력해주세요.\n\n\n");
                        break;
                    }
                    else{
                        myPanel.myTA.append(newLibMS.returnBook(bookID));
                        break;
                    }
                    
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