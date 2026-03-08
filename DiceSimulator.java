package com.DiceRollingSimulator;

import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class DiceSimulator extends JFrame implements ActionListener {
	
	private JLabel resultLabel;
	private JButton rollButton;
	private Random random;
	
	public DiceSimulator() {
		// TODO Auto-generated constructor stub
		
		setTitle("Dice Rolling Simulator");
		setSize(300,200);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new FlowLayout());
		
		random = new Random();
		
		resultLabel = new JLabel("Roll the Dice!!!");
		resultLabel.setFont(new Font("Arial",Font.BOLD,20));
		
		rollButton = new JButton("Roll Dice");
		rollButton.addActionListener(this);
		
		add(resultLabel);
		add(rollButton);
		
		setVisible(true);
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		
		int dice= random.nextInt(6)+1;
		resultLabel.setText("Dice: "+dice);
		
		
	}
	
	public static void main(String[] args) {
		
		
		new DiceSimulator();
	}
	
	
	

}
