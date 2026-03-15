import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;

public class CarritoDeCompras {
    public static final String CURRENCY_SYMBOL = "€";
    public static final String HEADER = "Detalles del carrito de compras:";
    private Map<String, CartEntry> items;

    public CarritoDeCompras() {
        this.items = new LinkedHashMap<>();
    }

    public void agregarItem(Item item) {
        String id = item.getId();
        CartEntry entry = items.get(id);
        if (entry == null) {
            items.put(id, new CartEntry(item, 1));
        } else {
            entry.increment(1);
        }
    }

    public void agregarItem(Item item, int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be positive");
        String id = item.getId();
        CartEntry entry = items.get(id);
        if (entry == null) {
            items.put(id, new CartEntry(item, quantity));
        } else {
            entry.increment(quantity);
        }
    }

    public void removerItem(Item item) {
        String id = item.getId();
        CartEntry entry = items.get(id);
        if (entry == null) {
            throw new NoSuchElementException("Item no encontrado en el carrito: " + item);
        }
        entry.decrement(1);
        if (entry.getQuantity() <= 0) {
            items.remove(id);
        }
    }

    public void removerItem(Item item, int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be positive");
        String id = item.getId();
        CartEntry entry = items.get(id);
        if (entry == null) {
            throw new NoSuchElementException("Item no encontrado en el carrito: " + item);
        }
        entry.decrement(quantity);
        if (entry.getQuantity() <= 0) {
            items.remove(id);
        }
    }

    public void removerItemById(String id, int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be positive");
        CartEntry entry = items.get(id);
        if (entry == null) {
            throw new NoSuchElementException("Item no encontrado en el carrito: id=" + id);
        }
        entry.decrement(quantity);
        if (entry.getQuantity() <= 0) {
            items.remove(id);
        }
    }

    public void actualizarCantidad(String id, int quantity) {
        if (quantity < 0) throw new IllegalArgumentException("Quantity cannot be negative");
        CartEntry entry = items.get(id);
        if (entry == null) {
            throw new NoSuchElementException("Item no encontrado en el carrito: id=" + id);
        }
        if (quantity == 0) {
            items.remove(id);
        } else {
            entry.setQuantity(quantity);
        }
    }

    public int obtenerCantidad(String id) {
        CartEntry entry = items.get(id);
        return entry == null ? 0 : entry.getQuantity();
    }

    public void imprimirDetalle() {
        System.out.println(HEADER);
        for (CartEntry entry : listarEntradas()) {
            Item item = entry.getItem();
            int qty = entry.getQuantity();
            double subtotal = item.getPrecio() * qty;
            System.out.println(item + " x " + qty + " = " + CURRENCY_SYMBOL + subtotal);
        }
        System.out.println("Total: " + CURRENCY_SYMBOL + calcularTotal());
    }

    public List<CartEntry> listarEntradas() {
        return new ArrayList<>(items.values());
    }

    public List<Item> listarItems() {
        List<Item> list = new ArrayList<>();
        for (CartEntry e : items.values()) {
            list.add(e.getItem());
        }
        return list;
    }

    public double calcularTotal() {
        double total = 0;
        for (CartEntry e : items.values()) {
            total += e.getItem().getPrecio() * e.getQuantity();
        }
        return total;
    }
}
