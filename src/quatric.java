import javax.swing.*;
import java.awt.geom.Path2D;
import java.awt.geom.Point2D;

public class quatric extends JPanel {
        public static Point2D.Double evalQuartic(Point2D p0, Point2D p1, Point2D p2, Point2D p3, Point2D p4, double t) {
            double u = 1.0 - t;
            double u2 = u * u;
            double u3 = u2 * u;
            double u4 = u3 * u;

            double t2 = t * t;
            double t3 = t2 * t;
            double t4 = t3 * t;

            double x = u4 * p0.getX()
                    + 4 * u3 * t * p1.getX()
                    + 6 * u2 * t2 * p2.getX()
                    + 4 * u * t3 * p3.getX()
                    + t4 * p4.getX();

            double y = u4 * p0.getY()
                    + 4 * u3 * t * p1.getY()
                    + 6 * u2 * t2 * p2.getY()
                    + 4 * u * t3 * p3.getY()
                    + t4 * p4.getY();

            return new Point2D.Double(x, y);
        }

        public static Path2D.Double createQuarticPath(Point2D p0, Point2D p1, Point2D p2, Point2D p3, Point2D p4, int segments) {
            Path2D.Double path = new Path2D.Double();
            path.moveTo(p0.getX(), p0.getY());
            for (int i = 1; i <= segments; i++) {
                double t = (double) i / segments;
                Point2D.Double pt = evalQuartic(p0, p1, p2, p3, p4, t);
                path.lineTo(pt.getX(), pt.getY());
            }
            return path;
        }
}
