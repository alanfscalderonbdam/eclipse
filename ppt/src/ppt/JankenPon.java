package ppt;

import java.awt.EventQueue;


import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.ImageIcon;
import java.awt.Image;
import java.awt.Color;

public class JankenPon extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					JankenPon frame = new JankenPon();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public JankenPon() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 838, 450);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton piedraButton = new JButton("PIEDRA");
		piedraButton.setBackground(Color.RED);
		piedraButton.setFont(new Font("Comic Sans MS", Font.BOLD, 32));
		piedraButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		piedraButton.setBounds(89, 209, 182, 129);
		contentPane.add(piedraButton);
		
		JButton papelButton = new JButton("PAPEL");
		papelButton.setBackground(Color.BLUE);
		papelButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		papelButton.setFont(new Font("Comic Sans MS", Font.BOLD, 32));
		papelButton.setBounds(285, 43, 182, 129);
		contentPane.add(papelButton);
		
		JButton tijerasButton = new JButton("TIJERAS");
		tijerasButton.setBackground(Color.GREEN);
		tijerasButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		tijerasButton.setFont(new Font("Comic Sans MS", Font.BOLD, 32));
		tijerasButton.setBounds(529, 226, 182, 129);
		contentPane.add(tijerasButton);
		
		// win lose draw 
		JLabel resultLabel = new JLabel("resultado");
		resultLabel.setFont(new Font("Comic Sans MS", Font.PLAIN, 24));
		resultLabel.setHorizontalAlignment(SwingConstants.CENTER);
		resultLabel.setBounds(323, 239, 85, 36);
		contentPane.add(resultLabel);

	}
}
