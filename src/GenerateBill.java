import java.io.*;
import javax.swing.*;

public class GenerateBill {

    JFrame frame;

    GenerateBill(
            String customerName,
            String seatNo,
            String foodName,
            int quantity,
            int price,
            int total
    ) {

        frame = new JFrame("Bill");

        JLabel title =
                new JLabel("STADIUM FOOD COURT BILL");

        title.setBounds(80, 20, 250, 30);

        JTextArea billArea =
                new JTextArea();

        billArea.setBounds(40, 70, 320, 230);

        billArea.setText(

                "=========== BILL ===========\n\n" +

                "Customer Name : " +
                        customerName +

                "\n\nSeat Number : " +
                        seatNo +

                "\n\nFood Item : " +
                        foodName +

                "\n\nPrice : Rs." +
                        price +

                "\n\nQuantity : " +
                        quantity +

                "\n\nTotal Bill : Rs." +
                        total +

                "\n\nTHANK YOU!"
        );

        frame.add(title);
        frame.add(billArea);

        frame.setSize(420, 400);

        frame.setLayout(null);

        frame.setVisible(true);

        frame.setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        // SAVE ORDER HERE
        saveOrder(
                customerName,
                seatNo,
                foodName,
                quantity,
                price,
                total
        );
    }

    void saveOrder(
            String customerName,
            String seatNo,
            String foodName,
            int quantity,
            int price,
            int total
    ) {

        try {

            FileWriter fw =
                    new FileWriter(
                            "data/orders.txt",
                            true
                    );

            fw.write(

                    "Customer Name: " +
                            customerName +

                    ", Seat No: " +
                            seatNo +

                    ", Food: " +
                            foodName +

                    ", Price: " +
                            price +

                    ", Quantity: " +
                            quantity +

                    ", Total Bill: " +
                            total +

                    "\n"
            );

            fw.close();

            System.out.println(
                    "Order Saved Successfully"
            );

        } catch(Exception e) {

            System.out.println(e);
        }
    }
}