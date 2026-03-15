public class Refactorizacion {
    public static void main(String[] args) {
        CarritoDeCompras carrito = new CarritoDeCompras();
        Item item1 = new Item("sku-001", "Camiseta", 20.99);
        Item item2 = new Item("sku-002", "Pantalones", 34.99);
        carrito.agregarItem(item1, 2);
        carrito.agregarItem(item2, 3);
        // remove one unit of item2
        carrito.removerItem(item2, 1);
        carrito.imprimirDetalle();
    }
}