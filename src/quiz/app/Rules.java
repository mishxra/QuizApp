package quiz.app;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Rules extends JFrame implements ActionListener {

    JButton Start, Back;
    String name;

    Rules(String name){

        this.name= name;

        JLabel heading = new JLabel("Welcome"+ name +"to QUIZ TEST");
        heading.setBounds(150,100,700,30);
        heading.setFont(new Font("Viner Hand ITC",Font.BOLD,28));
        heading.setForeground(new Color(22,99,54));
        add(heading);

        JLabel Rules = new JLabel();
        Rules.setBounds(70,150,700,350);
        Rules.setFont(new Font("Tahoma",Font.PLAIN,16));
        Rules.setForeground(new Color(22,99,54));
        Rules.setText(
                "<html>"+
                        "1. Participation is Free"+"<br><br>" +
                        "2. There are 10 Questions"+"<br><br>"+
                        "3. You have only 15 sec to answer the Questions"+"<br><br>"+
                        "4. No cell phones"+"<br><br>"+
                        "5. No Talking"+"<br><br>"+
                        "<html>"
        );
        add(Rules);

        Back= new JButton("Back");
        Back.setBounds(300,500,100,30);
        Back.setBackground(new Color(22,99,54));
        Back.setForeground(Color.WHITE);
        Back.addActionListener(this::actionPerformed);
        add(Back);

        Start= new JButton("Start");
        Start.setBounds(450,500,100,30);
        Start.setBackground(new Color(22,99,54));
        Start.setForeground(Color.WHITE);
        Start.addActionListener(this::actionPerformed);
        add(Start);

        ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("icons/back.png"));
        Image i= i1.getImage().getScaledInstance(800,650,Image.SCALE_DEFAULT);
        ImageIcon i2= new ImageIcon(i);
        JLabel image= new JLabel(i2);
        image.setBounds(0,0,800,650);
        add(image);

        setSize(800,650);
        setLocation(350,100);
        setLayout(null);
        setUndecorated(true);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()== Start){
        setVisible(false);
        new Quiz(name);
        } else if (e.getSource()== Back) {
            setVisible(false);
            new Login();
        }
    }

    public static void main(String[]args){
        new Rules("User");
    }
}
