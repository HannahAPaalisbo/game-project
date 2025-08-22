import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class Rules extends JFrame implements MouseListener{
	
	Font font = new Font("Arial", Font.BOLD, 40); 
	
	JButton startBtn = new JButton("START");
	JButton nextBtn = new JButton("CONTINUE");
	
	JLabel label = new JLabel("Rules");
	JLabel rules = new JLabel("Follow what the instructions says. Hover over on '?' to show the hint. Goodluck");
	
	Rules() {
		setTitle("Semi IQ Test Game");
		setSize(700, 300);
		setFocusable(true);
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(null);
		
		add(startBtn);
		
		add(nextBtn);
		add(label);
		add(rules);
		
		startBtn.setBounds(100, 90, 500, 100);
		
		label.setBounds(296,40, 200, 45);
		label.setVisible(false);
		label.setFont(font);
		
		rules.setBounds(45 , 120, 700, 20);
		rules.setVisible(false);
		rules.setFont(new Font("Sanserif", Font.PLAIN, 16));
		
		nextBtn.setBounds(178, 180, 350, 60);
		nextBtn.setVisible(false);
		
		startBtn.addMouseListener(this);
		nextBtn.addMouseListener(this);
		
		setVisible(true);
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		
		if(e.getSource() == startBtn) {
			nextBtn.setVisible(true);
			label.setVisible(true);
			rules.setVisible(true);
			
			startBtn.setEnabled(false);
			startBtn.setVisible(false);
			
		}
		
		if(e.getSource() == nextBtn) {
			new LetterFinder();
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