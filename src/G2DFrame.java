import java.awt.GridLayout;
import javax.swing.JFrame;

public class G2DFrame extends JFrame{
    G2DPanel panel;

    public G2DFrame() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1024,1024);
        setResizable(false);
        setTitle("2D Java Graphics");

        start();
    }

    public void start(){
        setLocationRelativeTo(null);
        setLayout(new GridLayout(1,1,0,0));
        panel = new G2DPanel();
        add(panel);
        setVisible(true);
    }

    public static void main(String[] args) {
        new G2DFrame();
    }
}
