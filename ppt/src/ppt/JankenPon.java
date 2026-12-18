package ppt;
// Por Alan Adrian Fernandez Soto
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
	
	// variables
	private int playerVar = -1; // eleccion de jugador 
	private int cpuVar = -1;	// eleccion maquina
	private String chooseVar = ""; // texto de lo que eligio la cpu
	
	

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
		setTitle("JanKenPon");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 838, 450);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		

		// Labels
		// win lose draw 
		JLabel resultLabel = new JLabel("resultado");
		resultLabel.setFont(new Font("Comic Sans MS", Font.PLAIN, 24));
		resultLabel.setHorizontalAlignment(SwingConstants.CENTER);
		resultLabel.setBounds(329, 183, 85, 36);
		contentPane.add(resultLabel);
		
		// label donde ira lo que decida la cpu
		JLabel cpu = new JLabel("CPU");
		cpu.setHorizontalAlignment(SwingConstants.CENTER);
		cpu.setBounds(285, 244, 182, 14);
		contentPane.add(cpu);
		
		// label para indicar tu eleccion
		JLabel tu = new JLabel("TU");
		tu.setHorizontalAlignment(SwingConstants.CENTER);
		tu.setBounds(285, 324, 182, 14);
		contentPane.add(tu);
		
		// decorativo
		JLabel VS = new JLabel("VS");
		VS.setHorizontalAlignment(SwingConstants.CENTER);
		VS.setFont(new Font("Comic Sans MS", Font.PLAIN, 24));
		VS.setBounds(329, 269, 85, 36);
		contentPane.add(VS);
		
		// botones
		JButton piedraButton = new JButton("PIEDRA");
		piedraButton.setBackground(Color.RED);
		piedraButton.setFont(new Font("Comic Sans MS", Font.BOLD, 32));
		piedraButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				play(0, tu, cpu, resultLabel);
			}
		});
		piedraButton.setBounds(25, 209, 182, 129);
		contentPane.add(piedraButton);
		
		JButton papelButton = new JButton("PAPEL");
		papelButton.setBackground(Color.BLUE);
		papelButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				play(1, tu, cpu, resultLabel);
			}
		});
		papelButton.setFont(new Font("Comic Sans MS", Font.BOLD, 32));
		papelButton.setBounds(285, 43, 182, 129);
		contentPane.add(papelButton);
		
		JButton tijerasButton = new JButton("TIJERAS");
		tijerasButton.setBackground(Color.GREEN);
		tijerasButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				play(2, tu, cpu, resultLabel);
			}
		});
		tijerasButton.setFont(new Font("Comic Sans MS", Font.BOLD, 32));
		tijerasButton.setBounds(552, 209, 182, 129);
		contentPane.add(tijerasButton);

	}
	
	// lo que pasa despues de pulsar boton
		private void play (int playerVar, JLabel tuLabel, JLabel cpuLabel, JLabel resultLabel) {
			// var interna
			cpuVar = (int) (Math.random() * 3 );  // num random entre 1 y 3 
			String[] opciones = {"PIEDRA", "PAPEL", "TIJERAS"};
			
			// guardar el nombre de eleccion
			String playerChoose = opciones[playerVar];
			String cpuChoose = opciones[cpuVar];
			
			// actualizar texto de juego
			tuLabel.setText("tu: "+playerChoose);
			cpuLabel.setText("cpu: "+cpuChoose);
			
			if (playerVar == cpuVar) resultLabel.setText("DRAW");
			
			else if ((playerVar + 2) % 3 == cpuVar) resultLabel.setText("WIN");
			else resultLabel.setText("LOSE");
			 
			
		}
	
	
}
