import java.io.*;
import javax.swing.*;

public class ViewMenu {

    JFrame frame;

    ViewMenu() {

        frame = new JFrame("Food Menu");

        JTextArea area = new JTextArea();

        area.setBounds(20,20,340,300);

        try {

            BufferedReader br = new BufferedReader(
                    new FileReader("data/food.txt"));

            String line;

            while((line = br.readLine()) != null) {

                area.append(line + "\n");
            }

            br.close();

        } catch(Exception e) {

            System.out.println(e);
        }

        frame.add(area);

        frame.setSize(400,400);
        frame.setLayout(null);
        frame.setVisible(true);
    }
}