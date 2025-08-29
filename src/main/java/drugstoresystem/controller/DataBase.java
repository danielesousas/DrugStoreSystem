package drugstoresystem.controller;

import drugstoresystem.model.Item;

import java.io.*;
import java.util.ArrayList;

public class DataBase {
    private Item item;

    public DataBase() {

    }

    public void register(Item item) {
        try {
            //a classe OutputScream localiza o arquivo(caso nao exista, cria um do zero)
            OutputStream os = new FileOutputStream("medicines.txt", true);
            //arquivo p/ escrita
            OutputStreamWriter osw = new OutputStreamWriter(os);
            BufferedWriter bw = new BufferedWriter(osw);


            String line = item.getName() + ", " + item.getCount() + ", " + item.getType();
            bw.write(line);// armazena a string no documento
            bw.newLine();

            bw.close();
            osw.close();
            os.close();

            System.out.println("The medicine " + item.getName() + " was register!");
        } catch (Exception e) {
            System.out.println("File not found!");
            System.out.println(e);
        }

    }

    public void edit(int code) {

    }

    public void search(int code) {

    }

    public void delete(int code) {

    }

    public ArrayList<Item> read() {
        ArrayList<Item> items = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(
                new FileInputStream("medicines.txt")))) {
            String line;
            while ((line = br.readLine()) != null) {
                //System.out.println(line);
                String[] elements = line.split(",");
                if (elements.length == 3) {
                    String name = elements[0].trim();
                    int count = Integer.parseInt(elements[1].trim());
                    String type = elements[2].trim();
                    items.add(new Item(name, count, type));
                }
            }
            System.out.println("File medicines.txt was read!");
            System.out.println("Lines converted into objects!");
        } catch (IOException | NumberFormatException e) {
            System.out.println("File not read!");
            e.printStackTrace();
        }
        return items;
    }

}
