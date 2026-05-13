class Producto {

    // Atributos
    String nombre;
    double precio;
    int stock;

    // Constructor
    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }
    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Stock: " + stock);
    }

    public double calcularValorInventario() {
        return precio * stock;
    }

    public void aplicarDescuento(double porcentaje) {
        precio = precio - (precio * porcentaje / 100);
    }

    public boolean hayDisponibilidad() {
        return stock > 0;
    }

    public static void main(String[] args) {

        // Crear objetos
        Producto p1 = new Producto("Laptop", 15000, 5);
        Producto p2 = new Producto("Mouse", 300, 0);
        Producto p3 = new Producto("Teclado", 800, 10);

        // Mostrar información antes del descuento
        System.out.println(" ANTES DEL DESCUENTO ");
        p1.mostrarInfo();

        // Aplicar descuento
        p1.aplicarDescuento(10);

        // Mostrar información después del descuento
        System.out.println(" DESPUÉS DEL DESCUENTO ");
        p1.mostrarInfo();

        // Mostrar valor de inventario
        System.out.println("Valor inventario: $" + p1.calcularValorInventario());

        // Verificar disponibilidad
        if (p1.hayDisponibilidad()) {
            System.out.println("Hay disponibilidad");
        } else {
            System.out.println("No hay disponibilidad");
        }
        System.out.println("------------------");

        p2.mostrarInfo();

        if (p2.hayDisponibilidad()) {
            System.out.println("Hay disponibilidad");
        } else {
            System.out.println("No hay disponibilidad");
        }
        System.out.println("------------------");

        p3.mostrarInfo();

        if (p3.hayDisponibilidad()) {
            System.out.println("Hay disponibilidad");
        } else {
            System.out.println("No hay disponibilidad");
        }
    }
}