/* Sameer Taticherla's Graphics assignment 2:
 * Q1: Line 25-27
 * Q2: Line 31-33
 */
import java.awt.*;
import javax.swing.JFrame;

public class GraphicsDemo2 extends Canvas
{
	public void paint( Graphics g )
	{
		g.setColor(Color.black);

		g.drawRect(50,20,100,200);  // draw a rectangle
		g.drawOval(160,20,100,200); // draw a filled-in oval

		//arcs
		g.drawArc(270,20,100,200,0,270); // draw an arc that starts at 0 degrees
										 //   and has an arclength of 270 degrees

		g.drawArc(50,250,150,150,90,180); // from 90 degrees to 270 (90+180)
		g.drawArc(210,250,150,150,45,90); // from 45 degrees to 135 (45+90)
		g.fillArc(210,280,150,150,45,90); // ditto, but filled in

		// Answer to Q1:
		Color gween = new Color(59, 153, 0);
		g.setColor(gween);
		g.fillArc(150,400,150,150,45,270); // chomp
		
		// Answer to Q2;
		Color pinkPong = new Color(236, 84, 219);
		g.setColor(pinkPong);
		g.fillArc(300,400,100,100,225,270);
		
		// custom colors
		Color myOrange = new Color(230,92,0); // the amount of red, green, blue in the color
											  // Each component has a value from 0-255.
		g.setColor(myOrange);
		g.fillOval(500,50,150,150);

		Color myGrey = new Color(238,238,238);
		g.setColor(myGrey);
		g.fillOval(550,100,50,50);

		g.setColor(Color.yellow);
		g.fillOval(500,210,150,150);

		g.setColor(Color.green);
		g.fillOval(500,370,150,150);
	}

	public static void main( String[] args )
	{
		JFrame win = new JFrame("GraphicsDemo2: Arcs and Colors");
		win.setSize(800,600);
		win.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		GraphicsDemo2 canvas = new GraphicsDemo2();
		win.add( canvas );
		win.setVisible(true);
	}
}
