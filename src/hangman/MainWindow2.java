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

	public class MainWindow2 extends JFrame implements WindowListener {
		
		
		
		
		Container JPane;

		private  HealthPanel healthPanel;
		
		
		
		
		private WordPanel wordPanel;
		
		 
		
		public MainWindow2()
		{
			
			 JPane = this.getContentPane();
			setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			setSize(800,800);
			setTitle("Hangman Game");
			
			addWindowListener(this);
			setLayout(new GridLayout(3,1));
			setVisible(true);
			
			healthPanel = new HealthPanel();
			JPane.add(healthPanel,BorderLayout.NORTH);
			setVisible(true);
			
			wordPanel = new WordPanel();
			JPane.add(wordPanel,BorderLayout.CENTER);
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




