import javax.swing.*;
import java.awt.event.*;

public class Dashboard {

    JFrame frame;

    Dashboard() {

        frame = new JFrame("Dashboard");

        JLabel title = new JLabel("Dashboard");
        title.setBounds(140, 20, 200, 30);

        JButton addFoodBtn = new JButton("Add Food");
        addFoodBtn.setBounds(100, 70, 180, 30);

        JButton viewMenuBtn = new JButton("View Menu");
        viewMenuBtn.setBounds(100, 120, 180, 30);

        JButton placeOrderBtn = new JButton("Place Order");
        placeOrderBtn.setBounds(100, 170, 180, 30);

        frame.add(title);
        frame.add(addFoodBtn);
        frame.add(viewMenuBtn);
        frame.add(placeOrderBtn);

        frame.setSize(400, 350);
        frame.setLayout(null);
        frame.setVisible(true);

        addFoodBtn.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                new AddFood();
            }
        });

        viewMenuBtn.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                new ViewMenu();
            }
        });

        placeOrderBtn.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                new PlaceOrder();
            }
        });
    }
}