import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class Correct extends JFrame implements MouseListener{
	
	Font font = new Font("Century", Font.BOLD, 50);
	
	JButton continueBtn = new JButton("CONTINUE");
	
	JLabel label = new JLabel("You got it!");
	
	Correct() {
		setTitle("Semi IQ Test Game");
		setSize(700, 300);
		setFocusable(true);
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(null);
		
		label.setBounds(210,70, 500, 60);
		label.setFont(font);
		
		continueBtn.setBounds(175, 150, 350, 60);
		
		add(label);
		add(continueBtn);
		
		setVisible(true);
		
		continueBtn.addMouseListener(this);
	}
	
	@Override
	public void mouseClicked(MouseEvent e) {
		if(e.getSource() == continueBtn) {
			new Riddle();
			dispose();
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