package inventory;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ShopInventoryGUI {

    private static ArrayList<Item> inventory = new ArrayList<>();

    public static void main(String[] args) {
        JFrame frame = new JFrame("Shop Inventory System");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextArea area = new JTextArea();
        area.setEditable(false);

        JButton addBtn = new JButton("Add Item");
        JButton listBtn = new JButton("List Items");

        JPanel panel = new JPanel();
        panel.add(addBtn);
        panel.add(listBtn);

        frame.add(new JScrollPane(area), BorderLayout.CENTER);
        frame.add(panel, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> addItem());
        listBtn.addActionListener(e -> listItems(area));

        frame.setVisible(true);
    }

    private static void addItem() {
        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog("ID:"));
            String name = JOptionPane.showInputDialog("Name:");
            double price = Double.parseDouble(JOptionPane.showInputDialog("Price:"));
            int qty = Integer.parseInt(JOptionPane.showInputDialog("Quantity:"));

            inventory.add(new Item(id, name, price, qty));
            JOptionPane.showMessageDialog(null, "Item added!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Invalid input!");
        }
    }

    private static void listItems(JTextArea area) {
        area.setText("");
        for (Item i : inventory) {
            area.append(
                "ID: " + i.getId() +
                " | " + i.getName() +
                " | €" + i.getPrice() +
                " | Qty: " + i.getQuantity() + "\n"
            );
        }
    }
}
