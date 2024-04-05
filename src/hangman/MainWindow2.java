package hangman;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MainWindow2 extends JFrame  {
	
	
	
	
	private static Container JPane;

	private  HealthPanel healthPanel;
	
	
	
	
	private static WordPanel wordPanel;

	private ButtonPanel buttonPanel;
	
	 
	
	public MainWindow2()
	{
		
		 JPane = this.getContentPane();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(800,800);
		setTitle("Hangman Game");
		
		
		setLayout(new GridLayout(3,1));
		setVisible(true);
		
		healthPanel = new HealthPanel();
		JPane.add(healthPanel,BorderLayout.NORTH);
		setVisible(true);
		
		wordPanel = new WordPanel();
		JPane.add(wordPanel,BorderLayout.CENTER);
		setVisible(true);
		
		buttonPanel = new ButtonPanel(wordPanel);
		JPane.add(buttonPanel,BorderLayout.SOUTH);
		setVisible(true);
	}
	
	public static Container getJPane() {
		return JPane;
	}

	public static void resetGame()
	{
		JPane.removeAll();
		WordPanel.setWord(WordPanel.getWord());
		JPane.add(new HealthPanel());	
		JPane.add(new WordPanel());
		JPane.add(new ButtonPanel(wordPanel));
		JPane.revalidate();
		JPane.repaint();
	}
	
	
	


}