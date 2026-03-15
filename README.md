# CarritoDeCompras

Resumen breve
- Implementación simple de un carrito de compras para ejemplos y refactorizaciones.
- Diseño actual: `Item` con `id`, `nombre`, `precio`; `CartEntry` mantiene `Item` + `quantity`; `CarritoDeCompras` usa un `LinkedHashMap<String, CartEntry>` para almacenamiento por `id`.

Estructura de archivos relevantes
- `entornos/Item.java` — clase `Item` (id, nombre, precio) con validaciones y `toString()`.
- `entornos/CartEntry.java` — entrada del carrito: `Item` + `quantity` y métodos para incrementar/decrementar.
- `entornos/CarritoDeCompras.java` — API del carrito: agregar, remover, listar, calcular total e imprimir detalle.
- `entornos/refactorizacion.java` — programa de ejemplo con `main`.

Cómo compilar y ejecutar (Windows PowerShell)
```powershell
javac entornos/*.java
java -cp entornos Refactorización
```

Comportamiento y API actual
- `CarritoDeCompras()` — constructor; usa `LinkedHashMap` para mantener orden de inserción.
- `agregarItem(Item item)` — añade 1 unidad del `Item` indicado; si ya existe, incrementa su `quantity`.
- `removerItem(Item item)` — reduce la cantidad en 1; si no existe, lanza `NoSuchElementException`; si la cantidad llega a 0, elimina la entrada.
- `calcularTotal()` — suma `item.getPrecio() * quantity` para todas las entradas.
- `imprimirDetalle()` — muestra cada entrada con `Item.toString()`, la cantidad y el subtotal, y el total final.
- `listarEntradas()` — devuelve `List<CartEntry>` de las entradas actuales.

Validaciones y excepciones
- `Item` valida `id` y `nombre` no vacíos; `precio` dentro de `[MIN_PRICE, MAX_PRICE]`. Lanza `IllegalArgumentException` en caso contrario.
- `CartEntry` valida cantidades positivas al crear e incrementar/decrementar y lanza `IllegalArgumentException` para deltas inválidos.
- `CarritoDeCompras.removerItem` lanza `NoSuchElementException` si el `Item` no está en el carrito.

Notas de diseño y próximos pasos sugeridos
- Soporte para añadir cantidades al agregar: actualmente `agregarItem(Item)` suma 1. Se recomienda añadir una sobrecarga `agregarItem(Item item, int cantidad)` para evitar llamadas repetidas desde el cliente.
- API por id: añadir `agregarPorId(String id, int cantidad)` y `removerPorId(String id, int cantidad)` puede ser útil.
- Persistencia/serialización: implementar `toJson()`/`fromJson()` para `CartEntry`/`CarritoDeCompras` si se requiere almacenamiento.
- Concurrencia: si habrá accesos desde múltiples hilos, reemplazar `LinkedHashMap` por `ConcurrentHashMap` y sincronizar operaciones compuestas.
- Rendimiento: `Map` permite O(1) en promedio para búsquedas/actualizaciones, escalable a grandes catálogos.

Ejemplo de uso en código
```java
CarritoDeCompras carrito = new CarritoDeCompras();
Item camiseta = new Item("sku-001", "Camiseta", 20.99);
Item pantalones = new Item("sku-002", "Pantalones", 34.99);
carrito.agregarItem(camiseta);             // suma 1
carrito.agregarItem(camiseta);             // ahora qty = 2
carrito.removerItem(camiseta);             // qty = 1
carrito.imprimirDetalle();
```

Decisiones de diseño justificadas
- Se eligió `LinkedHashMap` para mantener orden de inserción y O(1) en operaciones por `id`.
- `CartEntry` separa la noción de `Item` de su cantidad en el carrito; así se facilita añadir atributos como `discount`, `tax` o `metadata` por entrada.

Contacto y próximos pasos
- Si quieres, implemento ahora la sobrecarga `agregarItem(Item,int)` y `removerItem(Item,int)` o una API por `id`.
# CarritoDeCompras
