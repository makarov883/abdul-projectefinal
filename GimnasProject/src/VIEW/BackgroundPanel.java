package VIEW;

import java.awt.Graphics;
import java.awt.Image;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class BackgroundPanel extends JPanel {

    private Image imagen;

    public BackgroundPanel(String imageName) {

        URL url = getClass().getResource("/VIEW/" + imageName);
        System.out.println("URL CLIENT = " + getClass().getResource("/VIEW/client.jpg"));
        System.out.println("URL = " + getClass().getResource("/VIEW/activity.jpg"));

        if (url == null) {
            System.out.println("❌ ERROR: no troba " + imageName);
        } else {
            System.out.println("✔ IMATGE OK: " + url);
            imagen = new ImageIcon(url).getImage();
        }

        setLayout(null);
    }


    @Override
    protected void paintComponent(java.awt.Graphics g) {
    super.paintComponent(g);

    if (imagen != null) {
        g.drawImage(imagen, 0, 0, getWidth(), getHeight(), this);
    }

    setOpaque(false);
    } 
  }