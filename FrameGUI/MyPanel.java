package FrameGUI;
import javax.swing.*;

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
        String[] items = {"대출"};
        JList myList = new JList<String>();
        myList.setListData(items);
        this.add(myList);
        
        JComboBox myCB = new JComboBox<String>(items);
        this.add(myCB);
        
        MyListener listener = new MyListener();
        myCB.addActionListener(listener);
    }
}