import java.awt.*;
import javax.swing.*;

public class End extends JFrame{
	Font font = new Font("Century", Font.BOLD, 25);
	
	JLabel msg1 = new JLabel("Congratulations you have finished the game!");
	JLabel msg2 = new JLabel("You may now exit the application");
	
	
	End(){
		setTitle("Semi IQ Test Game");
		setSize(700, 300);
		setFocusable(true);
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(null);
		
		msg1.setBounds(65,80, 700, 60);
		msg1.setFont(font);
		
		msg2.setBounds(220, 135, 500, 20);
		msg2.setFont(new Font("Arial", Font.PLAIN, 18));
		
		add(msg1);
		add(msg2);
		
		setVisible(true);
		
		setEnabled(false);
	}
}