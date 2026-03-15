public class CartEntry {
    private final Item item;
    private int quantity;

    public CartEntry(Item item, int quantity) {
        if (item == null) throw new IllegalArgumentException("Item no puede ser null");
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be positive");
        this.item = item;
        this.quantity = quantity;
    }

    public Item getItem() {
        return item;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity < 0) throw new IllegalArgumentException("Quantity cannot be negative");
        this.quantity = quantity;
    }

    public void increment(int delta) {
        if (delta <= 0) throw new IllegalArgumentException("Delta must be positive");
        this.quantity += delta;
    }

    public void decrement(int delta) {
        if (delta <= 0) throw new IllegalArgumentException("Delta must be positive");
        if (delta >= this.quantity) {
            this.quantity = 0;
        } else {
            this.quantity -= delta;
        }
    }
}
