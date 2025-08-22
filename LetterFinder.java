import java.awt.event.*;
import java.awt.*;
import javax.swing.*;

class LetterFinder extends JFrame implements MouseListener{
	
	Font aFont = new Font("Arial", Font.BOLD, 100);
	Font bFont = new Font("Century", Font.BOLD, 20);
	
	JLabel instruct = new JLabel("Find the Hidden Letter");
	
	JLabel hint = new JLabel("?");
	
	JLabel lb1 = new JLabel("A");
	JLabel lb2 = new JLabel("B");
	JLabel lb3 = new JLabel("C");
	JLabel lb4 = new JLabel("D");
	JLabel lb5 = new JLabel("E");
	JLabel lb6 = new JLabel("F");
	JLabel lb7 = new JLabel("G");
	JLabel lb8 = new JLabel("H");
	JLabel lb9 = new JLabel("I");
	JLabel lb10 = new JLabel(" ");
	
	int tries=0;
	int min=1;
	int max=9;
	
	String secretLetter = "E";
	String guessLetter;
	
	LetterFinder() {
		setTitle("Semi IQ Test Game");
		setSize(700, 300);
		setFocusable(true);
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(null);
		
		instruct.setFont(new Font("Century", Font.PLAIN, 40));
		
		hint.setFont(bFont);
		
		instruct.setBounds(140, 30, 700, 40);
		hint.setBounds(20,15, 30, 30);
		
		hint.setToolTipText("It's too shy to show up.");
		
		lb1.setBounds(30, 85, 90, 150);
		lb2.setBounds(115, 85, 90, 150);
		lb3.setBounds(195, 85, 90, 150);
		lb4.setBounds(275, 85, 90, 150);
		lb5.setBounds(687, 85, 90, 150);
		lb6.setBounds(365, 85, 90, 150);
		lb7.setBounds(440, 85, 90, 150);
		lb8.setBounds(540, 85, 90, 150);
		lb9.setBounds(630, 85, 90, 150);
		lb10.setBounds(130, 225, 700, 25);
		
		
		
		lb1.setFont(aFont);
		lb2.setFont(aFont);
		lb3.setFont(aFont);
		lb4.setFont(aFont);
		lb5.setFont(aFont);
		lb6.setFont(aFont);
		lb7.setFont(aFont);
		lb8.setFont(aFont);
		lb9.setFont(aFont);
		lb10.setFont(bFont);
		
		add(instruct);
		add(hint);
		
		add(lb1);
		add(lb2);
		add(lb3);
		add(lb4);
		add(lb5);
		add(lb6);
		add(lb7);
		add(lb8);
		add(lb9);
		
		add(lb10);
		
		lb1.addMouseListener(this);
		lb2.addMouseListener(this);
		lb3.addMouseListener(this);
		lb4.addMouseListener(this);
		lb5.addMouseListener(this);
		lb6.addMouseListener(this);
		lb7.addMouseListener(this);
		lb8.addMouseListener(this);
		lb9.addMouseListener(this);
		
		setVisible(true);
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		if(e.getSource() == lb1) {
			guessLetter= lb1.getText();
			if(guessLetter == secretLetter) {
			}
			else {
				lb10.setText("Try again. Your guessed letter is not correct.");
				lb1.setEnabled(false);
			}
		}
		if(e.getSource() == lb2) {
			guessLetter= lb2.getText();
			if(guessLetter == secretLetter) {
			}
			else {
				lb10.setText("Try again. Your guessed letter is not correct.");
				lb2.setEnabled(false);
			}
		}
		if(e.getSource() == lb3) {
			guessLetter= lb3.getText();
			if(guessLetter == secretLetter) {
			}
			else {
				lb10.setText("Try again. Your guessed letter is not correct.");
				lb3.setEnabled(false);
			}
		}
		if(e.getSource() == lb4) {
			guessLetter= lb4.getText();
			if(guessLetter == secretLetter) {
			}
			else {
				lb10.setText("Try again. Your guessed letter is not correct.");
				lb4.setEnabled(false);
			}
		}
		if(e.getSource() == lb5) {
			guessLetter = lb5.getText();
			if(guessLetter == secretLetter) {
				new Correct();
				dispose();
			}
			else {
				lb10.setText("Try again. Your guessed letter is not correct.");
				lb5.setEnabled(false);
			}
		}
		if(e.getSource()==lb6) {
			guessLetter= lb6.getText();
			if(guessLetter==secretLetter) {
			}
			else {
				lb10.setText("Try again. Your guessed letter is not correct.");
				lb6.setEnabled(false);
			}
		}
		if(e.getSource()==lb7) {
			guessLetter= lb7.getText();
			if(guessLetter==secretLetter) {
			}
			else {
				lb10.setText("Try again. Your guessed letter is not correct.");
				lb7.setEnabled(false);
			}
		}
		if(e.getSource()==lb8) {
			guessLetter= lb8.getText();
			if(guessLetter==secretLetter) {
			}
			else {
				lb10.setText("Try again. Your guessed letter is not correct.");
				lb8.setEnabled(false);
			}
		}
		if(e.getSource()==lb9) {
			guessLetter= lb9.getText();
			if(guessLetter==secretLetter) {
			}
			else {
				lb10.setText("Try again. Your guessed letter is not correct.");
				lb9.setEnabled(false);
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