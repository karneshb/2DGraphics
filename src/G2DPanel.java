import javax.swing.*;
import java.awt.*;
import java.awt.geom.CubicCurve2D;
import java.awt.geom.QuadCurve2D;
import java.util.Random;

public class G2DPanel extends JPanel {
    G2DPanel(){

    }

    public void paint(Graphics g){
        Random rand = new Random();
        QuadCurve2D quadCurve = new QuadCurve2D.Double();

            //background color
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, 1024, 1024);
            //bottom border
        g.setColor(Color.GREEN);
        g.fillRect(0, 935, 1024, 50);
            //top border
        g.setColor(Color.RED);
        g.fillRect(0, 0, 1024, 50);
            //left border
        g.setColor(Color.YELLOW);
        g.fillRect(0, 0, 50, 1024);
            //right border
        g.setColor(Color.BLUE);
        g.fillRect(960, 0, 50, 1024);

            //Left Eye
        g.setColor(new Color(rand.nextInt(256), rand.nextInt(256), rand.nextInt(256)));
        g.fillRect(300, 300, 50 ,50);
            //Right Eye
        g.setColor(new Color(rand.nextInt(256), rand.nextInt(256), rand.nextInt(256)));
        g.fillRect(650, 300, 50, 50);
            //Nose
        g.setColor(new Color(rand.nextInt(256), rand.nextInt(256), rand.nextInt(256)));
        g.fillArc(485, 475, 40, 40, 0 , 360);
            //Mouth
        g.setColor(new Color(rand.nextInt(256), rand.nextInt(256), rand.nextInt(256)));
        quadCurve.setCurve(150, 750, 512, 900, 900, 750);
        ((Graphics2D)g).draw(quadCurve);
        ((Graphics2D) g).fill(quadCurve);
            //Mustache
        g.setColor(new Color(rand.nextInt(256), rand.nextInt(256), rand.nextInt(256)));
        ((Graphics2D) g).fill(quatric.createQuarticPath(new Point(150, 700), new Point(375, 625), new Point(500, 775), new Point(675, 625), new Point(900, 700), 10));

            //Text
        g.setColor(Color.WHITE);
        g.setFont(new Font("Cosmic Sans", Font.BOLD, 40));
        g.drawString("I Mustache You A Question", 250, 150);
    }

}
