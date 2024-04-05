package hangman;



import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.ArrayList;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class HealthPanel extends JPanel{
	
 private static JLabel [] lifeLabels = new JLabel[7];
 private static int incorrGuess;
 private static int no = JOptionPane.NO_OPTION;
 private static int yes = JOptionPane.YES_OPTION;
 
 public HealthPanel()
 
 {
	 incorrGuess=0;
	 //creates a grid layout with 1 row 7 columns 4 represents the horizontal cap and 2 represents the vertical gap between the components
	 setLayout(new GridLayout(1,7,4,2));
	 
	 for(int i = 0;i < 7; i++ )
		 
	 {
		 //this helps to position the numbers into the centre of the jlabel
		 lifeLabels[i] = new JLabel((i+1)+"",JLabel.CENTER);
		 lifeLabels[i].setBackground(Color.GREEN);
		 //this makes the background color visible
		 lifeLabels[i].setOpaque(true);
		 add(lifeLabels[i]);
		 
		 
	 }
	 
 }
 public static boolean removeLife()
 {
//	 for(JLabel lifeLabel : lifeLabels)
//	 {
//		 if (lifeLabel.getBackground() == Color.GREEN)
//		 {
//	 lifeLabel.setBackground(Color.GREEN);
//	 
// }
//		 
//		 lifeLabel.setBackground(Color.RED);
//		 break;
//	 }
	 
	 incorrGuess++;
	 System.out.println(incorrGuess+" "+lifeLabels.length);
	 lifeLabels[lifeLabels.length-incorrGuess].setBackground(Color.red);
	 
	 if(incorrGuess<lifeLabels.length ) {
		 
		 return true;
		 
	 }else{
		 return false;
	 }
	 
 }
public void reset()
{
	for(JLabel lifeLabel : lifeLabels)
	{
		lifeLabel.setBackground(Color.GREEN);
	}
}
	
	}



