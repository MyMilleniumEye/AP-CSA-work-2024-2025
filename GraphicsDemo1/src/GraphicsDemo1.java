/*Sameer Taticherla Graphics assignment 1:
 * Q1: The screen that pops is 600*800. It is 800 pixels wide and 600 tall
 * Q2: The four numbers that are the parameters of the drawRect method are the coordinates of 
 * vertices of the rectangle.
 * Q3: The first two numbers of the fillOval method are it's coordinates, and the next two are 
 * how stretched the oval will be (both vertically and horizontally).
 * Q4: The two integers are the coordinates to the leftmost character in the string.
 * Q5: The one made most recently goes on top of the other.
 * Q6: Line 35
 */

import java.awt.*;
import javax.swing.JFrame;

public class GraphicsDemo1 extends Canvas
{
	public void paint( Graphics g )
	{
		g.setColor(Color.green);
		g.drawRect(50,20,100,200);  // draw a rectangle
		g.fillOval(160,20,100,200); // draw a filled-in oval
		g.setColor(Color.blue);
		g.fillRect(200,400,200,20); // a filled-in rectangle
		g.drawOval(200,430,200,100);
		g.drawLine(0, 0, 100, 100);
		g.setColor(Color.yellow);//resets the color
		g.drawLine(0, 300, 800, 300); // a line
		g.setColor(Color.black);
		g.drawString("Graphics are pretty neat.", 500, 100);
		int x = getWidth() / 2;
		int y = getHeight() / 2;
		g.drawString("The first letter of this string is at (" + x + "," + y + ")", x, y);
		
		//Answer to Q6:
		g.setColor(Color.red);
		g.fillRect(500,500,200, 50);
	}

	public static void main( String[] args )
	{
		// You can change the title or size here if you want.
		JFrame win = new JFrame("GraphicsDemo1");
		win.setSize(800,600);
		win.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		GraphicsDemo1 canvas = new GraphicsDemo1();
		win.add( canvas );
		win.setVisible(true);
	}
}