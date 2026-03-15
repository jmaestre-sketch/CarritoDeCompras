public class Item {

    public static final double MIN_PRICE = 0.0;
    public static final double MAX_PRICE = 10000.0;

    public static final String CURRENCY_SYMBOL = "€";

    private String id;
    private String nombre;
    private double precio;

    public Item(String id, String nombre, double precio) {
        setId(id);
        setNombre(nombre);
        setPrecio(precio);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("El id del item no puede estar vacío");
        }
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del item no puede estar vacío");
        }
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio < MIN_PRICE) {
            throw new IllegalArgumentException("El precio no puede ser negativo: " + precio);
        }
        if (precio > MAX_PRICE) {
            throw new IllegalArgumentException("El precio excede el máximo permitido (" + MAX_PRICE + "): " + precio);
        }
        this.precio = precio;
    }

    @Override
    public String toString() {
        return nombre + " - " + CURRENCY_SYMBOL + precio;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Item item = (Item) o;
        return id.equals(item.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
