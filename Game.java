import javax.swing.JFrame;
import java.awt.Container;
import java.awt.Color;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JTextArea;
public class Game{
  
  public static void main(String args[]){
    new Game();
  }
public Game(){
  JFrame window=new JFrame();
  window.setSize(800,600);
  window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
  window.getContentPane().setBackground(Color.black);
  window.setVisible(true);
  window.setLayout(null); //simple window

  Container con=new Container();
  con = window.getContentPane();
  
  JPanel title=new JPanel();
  title.setBounds(200,100,400,150);
  title.setBackground(Color.black); //title window ek text area

  Font new_font=new Font("Times New Roman",Font.PLAIN,100);
  Font start_button_font=new Font("Times New Roman",Font.PLAIN,30);

  JLabel title_name=new JLabel("HEVIL");
  title_name.setForeground(Color.white);
  title_name.setFont(new_font); //adding font to the title

  JPanel start_button=new JPanel();
  start_button.setBounds(300,400,150,100);
  start_button.setBackground(Color.black); //text area for start button

  JButton start=new JButton("Start");
  start.setBackground(Color.black);
  start.setForeground(Color.white);//start button name,backgroouonf color aur text ka Color
  start.setFont(start_button_font);

  title.add(title_name);//ADDING TITLE NAME TO THE TEXT AREA
  start_button.add(start);

  con.add(title);
  con.add(start_button);//start_button is a panel toh container me add usko hi krenge
}    
}
public class game_screen(){
  JPanel main_textpanel=new JPanel();
  main_textpanel.setBounds(100,100,600,250);
  main_textpanel.setBackground(Color.black);
  con.add(main_textpanel);

  JTextArea main_textarea=new JTextArea();
  main_textarea.setBounds(100,100,600,250);
  main_textarea.setBackground(Color.black);
  main_textarea.setForeground(Color.white);
  main_textarea.setFont(start_button_font);
  main_textarea.setLineWrap(true);
  main_textpanel.add(main_textarea);

}























