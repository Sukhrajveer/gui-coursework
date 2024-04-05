package hangman;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
public class ButtonPanel extends JPanel implements ActionListener {
	
	private JButton[] Button;
	private static WordPanel wordPanel;
	
	public ButtonPanel(WordPanel wordPanel)
	{
		Button = new JButton[26];
		this.wordPanel = wordPanel;
		setLayout(new GridLayout(4 ,1));
		for (char letter = 'A' ; letter <= 'Z'; letter++)
		{
	int index = letter - 'A';
	Button[index] = new JButton(String.valueOf(letter));
	Button[index].addActionListener(this);
	
	add(Button[index]);
		}
}

public void actionPerformed(ActionEvent e)
	{
	int res;
	JButton source = (JButton) e.getSource();
	
	String letter = source.getText();
	source.setEnabled(false);
	
	if(wordPanel.guess(letter)) {
		if(WordPanel.checkIfFinished()) {
            res = JOptionPane.showConfirmDialog(MainWindow2.getJPane(), "Congrats! You guessed the word successfully. \nWould you like to guess a new word?","Game Over.",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
			
			if (res == JOptionPane.YES_OPTION)
			{
				MainWindow2.resetGame();
			}else {
				System.exit(0);
			}
		}
	}
	
	else {
		if(!HealthPanel.removeLife()) {
			System.out.println(1);
			res = JOptionPane.showConfirmDialog(MainWindow2.getJPane(), "The word is " +  WordPanel.getWord() +"\nWould you like to guess a new word?","You failed.",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
			
			if (res == JOptionPane.OK_OPTION)
			{
				MainWindow2.resetGame();
			} else {
				System.exit(0);
			}
		}
	}
	} 
	}
