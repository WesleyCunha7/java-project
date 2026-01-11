package inventory;

public class Item {

    private int id;
    private String name;
    private double price;
    private int quantity;

    public Item(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }

    @Override
    public String toString() {
        return id + "," + name + "," + price + "," + quantity;
    }

    public static Item fromString(String line) {
        String[] p = line.split(",");
        return new Item(
            Integer.parseInt(p[0]),
            p[1],
            Double.parseDouble(p[2]),
            Integer.parseInt(p[3])
        );
    }
}

