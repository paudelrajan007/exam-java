import java.applet.Applet;
import java.awt.Graphics;

/*
<applet code="ThreadApplet.class" width="300" height="200">
</applet>
*/

public class ThreadApplet extends Applet implements Runnable {

    Thread t;
    int count = 0;

    // Called when applet starts
    public void init() {
        t = new Thread(this);
        t.start();
    }

    // Thread execution
    public void run() {
        while (true) {
            count++;
            repaint();   // refresh display
            try {
                Thread.sleep(1000); // 1 second delay
            } catch (InterruptedException e) {
                // handle exception
            }
        }
    }

    // Draw on applet window
    public void paint(Graphics g) {
        g.drawString("Counter Value: " + count, 50, 100);
    }
}
