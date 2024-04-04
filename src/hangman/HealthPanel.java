package hangman;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.ArrayList;

import javax.swing.JLabel;
import javax.swing.JPanel;

public class HealthPanel extends JPanel{
 private static JLabel [] lifeLabels = new JLabel[8];
 
 public HealthPanel()
 {
	 setLayout(new GridLayout(1,7,4,2));
	 
	 for(int i = 1;i < 8; i++ )
	 {
		 lifeLabels[i] = new JLabel(i+"",JLabel.CENTER);
		 lifeLabels[i].setBackground(Color.GREEN);
		 lifeLabels[i].setOpaque(true);
		 add(lifeLabels[i]);
		 
		 
	 }
	 
 }
 public static void removeLife()
 {
	 for(JLabel lifeLabel : lifeLabels)
	 {
		 if (lifeLabel.getForeground() == Color.GREEN)
		 {
	 lifeLabel.setForeground(Color.GREEN);
	 
 }
		 
		 lifeLabel.setForeground(Color.RED);
		 break;
	 }
 }
public void reset()
{
	for(JLabel lifeLabel : lifeLabels)
	{
		lifeLabel.setForeground(Color.GREEN);
	}
}
	
	}


