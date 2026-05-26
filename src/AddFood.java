import java.awt.event.*;
import javax.swing.*;

public class AddFood {

    JFrame frame;

    AddFood() {

        frame = new JFrame("Admin - Add Food");

        JLabel title = new JLabel("Add Food Item");
        title.setBounds(120, 20, 200, 30);

        JLabel nameLabel = new JLabel("Food Name:");
        nameLabel.setBounds(50, 70, 100, 30);

        JTextField nameField = new JTextField();
        nameField.setBounds(160, 70, 150, 30);

        JLabel priceLabel = new JLabel("Price:");
        priceLabel.setBounds(50, 120, 100, 30);

        JTextField priceField = new JTextField();
        priceField.setBounds(160, 120, 150, 30);

        JLabel qtyLabel = new JLabel("Quantity:");
        qtyLabel.setBounds(50, 170, 100, 30);

        JTextField qtyField = new JTextField();
        qtyField.setBounds(160, 170, 150, 30);

        JButton saveBtn = new JButton("Add Food");
        saveBtn.setBounds(120, 240, 120, 35);

        frame.add(title);
        frame.add(nameLabel);
        frame.add(nameField);
        frame.add(priceLabel);
        frame.add(priceField);
        frame.add(qtyLabel);
        frame.add(qtyField);
        frame.add(saveBtn);

        frame.setSize(400, 380);
        frame.setLayout(null);
        frame.setVisible(true);

        saveBtn.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                String food = nameField.getText();
                String price = priceField.getText();
                String qty = qtyField.getText();

                String data =
                        food + "," +
                        price + "," +
                        qty;

                FileUtil.saveFood(data + "\n");

                JOptionPane.showMessageDialog(
                        frame,
                        "Food Added Successfully"
                );

                nameField.setText("");
                priceField.setText("");
                qtyField.setText("");
            }
        });
    }
}