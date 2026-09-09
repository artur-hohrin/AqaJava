package org.course.lesson6;
import java.io.FileWriter;

public class CsvManager {

    public static void save(AppData appData, String fileName) throws Exception {
        FileWriter writer = new FileWriter(fileName);

        for (int i = 0; i < appData.header.length; i++) {
            writer.write(appData.header[i]);
            if (i < appData.header.length - 1) {
                writer.write(";");
            }
        }
        writer.write("\n");

        for (int i = 0; i < appData.data.length; i++) {
            for (int j = 0; j < appData.data[i].length; j++) {
                writer.write(appData.data[i][j] + "");

                if (j < appData.data[i].length - 1) {
                    writer.write(";");
                }
            }
            writer.write("\n");
        }
        writer.close();
        System.out.println("Файл успешно сохранен!");
    }
}


