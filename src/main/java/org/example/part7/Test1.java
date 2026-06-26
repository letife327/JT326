package org.example.part7;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Test1 {
    public static void main(String[] args) {
        String path = "word1.txt";
        String message = "Hello world";

        try (FileOutputStream fos = new FileOutputStream(path)) {
            for (int i = 0; i < message.length(); i++) {
                fos.write(message.charAt(i));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        StringBuffer sb = new StringBuffer();
        try (FileInputStream fis = new FileInputStream(path)) {
            int byteData;
            while ((byteData = fis.read()) != -1) {
                sb.append((char) byteData);
            }
            System.out.println(sb);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }
}
