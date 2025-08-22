import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Riddle extends JFrame implements MouseListener{
	
	Font font = new Font("Century", Font.PLAIN, 25);
	
	JLabel instruct = new JLabel("Input your answer on the box, and click Enter to submit.");
	
	JLabel hint = new JLabel("?");
	
	JLabel riddle = new JLabel("What is four times hotter than the sun");
	JLabel errorMsg = new JLabel(" ");
	
	JButton submitBtn = new JButton("ENTER");
	
	JTextField answer = new JTextField(10);
	
	String correctAnswer = "Lightning";
	String guessAnswer;
	
	
	Riddle() {
		setTitle("Semi IQ Test Game");
		setSize(700, 300);
		setFocusable(true);
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(null);
		
		hint.setBounds(20,15, 30, 30);
		
		hint.setFont(new Font("Century", Font.BOLD, 20));
		
		hint.setToolTipText("three-second count = 1 kilometer away");
		
		instruct.setBounds(115,40, 700, 45);
		riddle.setBounds(115 , 100, 700, 20);
		answer.setBounds(100, 135, 390, 60);
		submitBtn.setBounds(505, 135, 90, 60);
		errorMsg.setBounds(296, 210, 350, 60);
		
		instruct.setFont(new Font("Arial", Font.BOLD, 18));
		
		riddle.setFont(font);
		
		add(hint);
		add(instruct);
		add(riddle);
		add(answer);
		
		add(submitBtn);
		
		add(errorMsg);
		
		submitBtn.addMouseListener(this);
		answer.addMouseListener(this);
		
		setVisible(true);
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		if(e.getSource()==submitBtn) {
			guessAnswer = answer.getText();
			if(correctAnswer.equals(guessAnswer)) {
				new End();
				dispose();
			}
			else {
				errorMsg.setText("Wrong! Try Again");
			}
		}
		
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
}