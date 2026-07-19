/*Sameer Taticherla Graphics assignment 1:
 * This program's function is to write my first name Writes my first name
 */
import java.awt.*;
import javax.swing.JFrame;

public class name {

	public static void main(String[] args) {
		// Creates frame and calls paint.
		JFrame eh = new JFrame("Is this the title?");
		eh.setSize(2000,500);
		canv a = new canv();
		eh.add(a);
		eh.setVisible(true);
		
	}

}
class canv extends Canvas{
	
	private void thick(Graphics g, boolean b, int x1, int y1, int x2, int y2) {
		//Displays lines very close together to make them appear thicker
		for (int i = 0; i<20; i++) {
			if (b) {
				g.drawLine(x1, y1+i, x2, y2+i);
			}
			else {
				g.drawLine(x1+i, y1, x2+i, y2);
			}
		}
	}
	public void paint(Graphics g) {
		//Instructions on how to draw my name
		g.setColor(Color.ORANGE);
		//S
		thick(g,true,50,30,200,30);
		thick(g,false,50,30,50,130);
		thick(g,true,50,130,200,130);
		thick(g,false,200,130,200,230);
		thick(g,true,50,210,200,210);
		//A
		thick(g,false, 280, 230, 330, 30);
		thick(g,true,330,30,400,30);
		thick(g,false,400,30, 450, 230);
		thick(g,true, 320, 115, 430, 115);
		//M
		thick(g,false, 520, 230, 580, 30);
		thick(g,true,580,30,650,30);
		thick(g,false,650,30, 700, 230);
		thick(g,false, 700, 230, 760, 30);
		thick(g,true,760,30,830,30);
		thick(g,false,830,30, 880, 230);
		//E
		thick(g,false, 970, 30, 970, 230);
		for (int i = 0; i<= 230; i+=90) {
			thick(g, true, 970, 30+i, 1070, 30+i);
		}
		//E
		thick(g,false, 1160, 30, 1160, 230);
		for (int i = 0; i<= 230; i+=90) {
			thick(g, true, 1160, 30+i, 1260, 30+i);
		}
		//R
		thick(g,false, 1350, 30, 1350, 230);
		thick(g,true, 1350,30,1450,30);
		thick(g,false, 1450, 30, 1450, 130);
		thick(g,true, 1350, 110, 1450, 110);
		thick(g,false, 1350,110, 1450,230);
	}
}

