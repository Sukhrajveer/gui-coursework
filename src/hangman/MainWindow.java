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

public class MainWindow extends JFrame implements WindowListener {
	
	
	
	private ArrayList <JButton> letterButtons;
	
	private static int incorrectGuesses;
	private final int maxIncorrectGuesses = 6;
	
	private List<String> wordList;
	private static HealthPanel healthPanel;
	
	String wordToGuess;
	
	private AbstractButton wordLabel;
	
	public static void main(String[]args)
	
	{
		
	}

	public MainWindow()
	{
		
		setSize(800,400);
		setTitle("Hangman Game");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		addWindowListener(this);
		setLayout(new GridLayout(2,1));
		setVisible(true);
		
		healthPanel = new HealthPanel();
		add(healthPanel,BorderLayout.NORTH);
		setVisible(true);
		
		
		setLayout(new BorderLayout());
		JLabel wordLabel = new JLabel();
		add(wordLabel,BorderLayout.CENTER);
		setVisible(true);
	}
	
	
	
	


	@Override
	public void windowOpened(WindowEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void windowClosing(WindowEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void windowClosed(WindowEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void windowIconified(WindowEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void windowDeiconified(WindowEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void windowActivated(WindowEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void windowDeactivated(WindowEvent e) {
		// TODO Auto-generated method stub
		
	}

}
