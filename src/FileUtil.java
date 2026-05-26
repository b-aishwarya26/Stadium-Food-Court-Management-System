import java.io.*;

public class FileUtil {

    public static void saveFood(String data) {

        try {

            FileWriter fw =
                    new FileWriter(
                            "data/food.txt",
                            true
                    );

            fw.write(data + "\n");

            fw.close();

        } catch(Exception e) {

            System.out.println(e);
        }
    }
}