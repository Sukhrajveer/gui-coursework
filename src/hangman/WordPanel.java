package hangman;


import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import javax.swing.JLabel;
import javax.swing.JPanel;


public class WordPanel extends JPanel {
private static JLabel[] wordLabel;
private static String Word;

public static String getWord() {
	return Word;
}
public static void setWord(String word) {
	Word = word;
}

private List<String> wordList;
public WordPanel()
{
	setLayout(new FlowLayout());
	wordList = readTextFile("words.txt");
	Word = RandomWord();
	
	System.out.println(Word);
	
	setLabel(Word.length());
	Display();
	
	
	
}
private String RandomWord() {
	Random random = new Random();
	return wordList.get(random.nextInt(wordList.size()));
	
}





private List<String> readTextFile(String fileName) {
	List<String> wordList = new ArrayList<>();
	try (BufferedReader Reader = new BufferedReader(new FileReader(fileName)))
			{
				String Line;
				while((Line = Reader.readLine())  != null)
{
	wordList.add(Line);
			}
} catch (IOException e) {
	e.printStackTrace();
}
	return wordList;
}


private void setLabel(int length) {
	wordLabel = new JLabel[length];
	Font labelFont = new Font("SANS SERIF", Font.BOLD, 46);
	 
	for (int i = 0; i < length ; i++ ) {
		wordLabel[i] = new JLabel("_");
		wordLabel[i].setFont(labelFont);
		
		add(wordLabel[i]);
		
	}
}

public boolean guess(String letter) {
	boolean correct = false;
	for (int i = 0; i < Word.length(); i++) {
		if ( Word.substring(i,i + 1).equalsIgnoreCase(letter)) {
			wordLabel[i].setText(letter);
			setOpaque(true);
			correct = true;
		}
	}
return correct;
}

public boolean WordGuessed() {
	for (JLabel label : wordLabel)   {
		if (label.getText().equals("_")) {
			//HealthPanel.removeLife();
			return false;
			
		}
	}
	return true;
}


public static boolean checkIfFinished() {
	for(JLabel label: wordLabel)
		if(label.getText().equals("_"))
			return false;
	return true;
}

private void Display() {
	for (int i = 0; i < Word.length();i++) {
		
		wordLabel[i].setText("_");
		
	}
}
}



