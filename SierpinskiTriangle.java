/*****************
 ****Joshua**K****
 *****************/
import java.awt.*;
import javax.swing.*;
public class SierpinskiTriangle extends Canvas {

	public static void main(String[] args) {
		JFrame frame = new JFrame("Sierpinski's Triangle"); //Create frame titled "Sierpinski's Triangle"
		frame.setSize(900,900);
		
		SierpinskiTriangle st = new SierpinskiTriangle();
		
		frame.add(st);
		frame.setVisible(true);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	
	public void paint(Graphics g) {
		Dimension size = this.getSize(); //save initial size of frame
		drawCentralTriangle(0,0, size.height, size.width, g);
		drawTriangles(0,0, size.height, size.width, g);
	}
	
	public void drawCentralTriangle(int x, int y, int height, int length, Graphics g) {
		 //draw initial black triangle in center
		int[] xPoints = new int[3];
		int[] yPoints = new int [3];
		
		xPoints[0] = x;
		xPoints[1] = x + length/2;
		xPoints[2] = x + length;
		
		yPoints[0] = y + height;
		yPoints[1] = y;
		yPoints[2] = y + height;
		
		g.fillPolygon(xPoints, yPoints, 3);
	}
	
	public void drawTriangles(int x, int y, int height, int length, Graphics g) {
		 //draw white upside-down triangles inside central triangle
		g.setColor(getBackground());
		int[] xPoints = new int[3];
		int[] yPoints = new int [3];
		
		xPoints[0] = x + length/4;
		xPoints[1] = x + length/2;
		xPoints[2] = x + (length/4)*3; //may not always be lined up due to integer conversion
		
		yPoints[0] = y + height/2;
		yPoints[1] = y + height;
		yPoints[2] = y + height/2;
		
		g.fillPolygon(xPoints, yPoints, 3);
		
		if (height >= 4 && length >= 4) { //stops when either height or length are below 4 pixels
			//(4 pixel limit)
			drawTriangles(x + length/4,y, height/2, length/2, g); //Top
			drawTriangles(x,y + height/2, height/2, length/2, g); //Left
			drawTriangles(x + length/2,y + height/2, height/2, length/2, g); //Right
		}
	}

}
