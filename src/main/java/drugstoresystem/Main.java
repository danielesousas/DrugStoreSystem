package drugstoresystem;

import drugstoresystem.controller.DataBase;
import drugstoresystem.model.Item;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("DRUGSTORE SYSTEM");
        System.out.println("================");

        /*Item item1 = new Item("aspirin 100mg", 10, "bottle" );
        Item item2 = new Item("vitamin c", 5, "bottle" );*/

       // Item item3 = new Item("dipirone", 20, "bottle");

        DataBase db1 = new DataBase();
        //db1.register(item1);
        //db1.register(item2);
        // db1.register(item3);
        ArrayList<Item> itens = db1.read();

        for (int i = 0; i < itens.size(); i++) {
            System.out.println("Code: " + i + " Name: " + itens.get(i).getName() + " Count: " + itens.get(i).getCount() + " Type: " + itens.get(i).getType());
        }
    }
}
