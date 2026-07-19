import java.awt.*;
import javax.swing.JFrame;

public class Ghost {

	public static void main(String[] args) {
		JFrame oh = new JFrame("Yeah this is definitely the title");
		oh.setSize(1000, 700);
		toil t = new toil();
		oh.add(t);
		oh.setVisible(true);
	}

}
class toil extends Canvas{
	public void paint (Graphics g) {
		
		g.setColor(new Color(241, 68, 68));
		g.fillOval(225, 0, 500, 850);
		g.setColor(Color.black);
		g.fillRect(350, 125, 200, 150);
		g.setColor(new Color(238, 238, 238));
		g.fillOval(300,100,100,200);
		g.fillOval(500,100,100,200);
		g.fillRect(150, 500, 800, 500);
		g.setColor(Color.black);
		g.fillOval(325, 150, 40, 100);
		g.fillOval(525, 150, 40, 100);
		g.setColor(new Color(241, 68, 68));
		g.fillArc(225,450,100,100,180,180);
		g.fillArc(325,450,100,100,180,180);
		g.fillArc(425,450,100,100,180,180);
		g.fillArc(525,450,100,100,180,180);
		g.fillArc(625,450,100,100,180,180);
	}
}
