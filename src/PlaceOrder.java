import javax.swing.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

public class PlaceOrder {

    JFrame frame;

    PlaceOrder() {

        frame = new JFrame("User Purchase");

        JLabel title =
                new JLabel("Purchase Food");

        title.setBounds(120, 20, 200, 30);

        JLabel customerLabel =
                new JLabel("Customer Name:");

        customerLabel.setBounds(40, 70, 120, 30);

        JTextField customerField =
                new JTextField();

        customerField.setBounds(170, 70, 150, 30);

        JLabel seatLabel =
                new JLabel("Seat Number:");

        seatLabel.setBounds(40, 120, 120, 30);

        JTextField seatField =
                new JTextField();

        seatField.setBounds(170, 120, 150, 30);

        JLabel foodLabel =
                new JLabel("Food Name:");

        foodLabel.setBounds(40, 170, 120, 30);

        JTextField foodField =
                new JTextField();

        foodField.setBounds(170, 170, 150, 30);

        JLabel qtyLabel =
                new JLabel("Quantity:");

        qtyLabel.setBounds(40, 220, 120, 30);

        JTextField qtyField =
                new JTextField();

        qtyField.setBounds(170, 220, 150, 30);

        JButton orderBtn =
                new JButton("Generate Bill");

        orderBtn.setBounds(120, 290, 150, 35);

        frame.add(title);
        frame.add(customerLabel);
        frame.add(customerField);
        frame.add(seatLabel);
        frame.add(seatField);
        frame.add(foodLabel);
        frame.add(foodField);
        frame.add(qtyLabel);
        frame.add(qtyField);
        frame.add(orderBtn);

        frame.setSize(420, 420);
        frame.setLayout(null);
        frame.setVisible(true);

        orderBtn.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                String customer =
                        customerField.getText();

                String seat =
                        seatField.getText();

                String food =
                        foodField.getText();

                int buyQty =
                        Integer.parseInt(
                                qtyField.getText());

                processOrder(
                        customer,
                        seat,
                        food,
                        buyQty
                );
            }
        });
    }

    void processOrder(
            String customer,
            String seat,
            String foodName,
            int buyQty
    ) {

        ArrayList<String> updatedData =
                new ArrayList<>();

        boolean found = false;

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(
                                    "data/food.txt"
                            )
                    );

            String line;

            while((line = br.readLine()) != null) {

                String arr[] =
                        line.split(",");

                if(arr.length < 3) {

                    continue;
                }

                String itemName =
                        arr[0];

                int price =
                        Integer.parseInt(arr[1]);

                int availableQty =
                        Integer.parseInt(arr[2]);

                if(itemName.equalsIgnoreCase(foodName)) {

                    found = true;

                    if(buyQty > availableQty) {

                        JOptionPane.showMessageDialog(
                                frame,
                                "Only " +
                                        availableQty +
                                        " items left!"
                        );

                        br.close();
                        return;
                    }

                    int total =
                            price * buyQty;

                    int remainingQty =
                            availableQty - buyQty;

                    updatedData.add(

                            itemName + "," +
                            price + "," +
                            remainingQty
                    );

                    new GenerateBill(
                            customer,
                            seat,
                            itemName,
                            buyQty,
                            price,
                            total
                    );

                } else {

                    updatedData.add(line);
                }
            }

            br.close();

            if(!found) {

                JOptionPane.showMessageDialog(
                        frame,
                        "Food Item Not Found"
                );

                return;
            }

            FileWriter fw =
                    new FileWriter(
                            "data/food.txt"
                    );

            for(String item : updatedData) {

                fw.write(item + "\n");
            }

            fw.close();

        } catch(Exception e) {

            System.out.println(e);
        }
    }
}