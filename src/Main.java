import sortable.binary.DiscountSearch;
import sortable.binary.GradeSearch;
import sortable.external.ClientSearch;
import sortable.linear.ProductSearch;
import sortable.linear.StudentSearch;

void main() {

    // -----------------------------
    // PARTE I - BÚSQUEDA SECUENCIAL
    // -----------------------------
    String[] estudiantes = {"Ana", "Luis", "Carlos", "María", "Sofía"};
    String[] agotados = {"Laptop", "Mouse", "Teclado", "Monitor"};

    StudentSearch studentSearch = new StudentSearch();
    ProductSearch productSearch = new ProductSearch();

    int estudiantePos = studentSearch.search(estudiantes, "Carlos");
    int productoPos = productSearch.search(agotados, "Mouse");

    if (estudiantePos != -1) {
        IO.println("El estudiante sí está en la lista. Posición: " + estudiantePos);
    } else {
        IO.println("El estudiante no está en la lista.");
    }

    if (productoPos != -1) {
        IO.println("El producto está agotado. Posición: " + productoPos);
    } else {
        IO.println("El producto no está en la lista de agotados.");
    }


    // ---------------------------
    // PARTE II - BÚSQUEDA BINARIA
    // ---------------------------
    Integer[] notas = {50, 60, 70, 80, 90, 100};
    Integer[] codigosDescuento = {101, 203, 305, 407, 509, 601};

    GradeSearch gradeSearch = new GradeSearch();
    DiscountSearch discountCodeSearch = new DiscountSearch();

    int notaPos = gradeSearch.search(notas, 80);
    int codigoPos = discountCodeSearch.search(codigosDescuento, 407);

    if (notaPos != -1) {
        IO.println("La nota fue encontrada en la posición: " + notaPos);
    } else {
        IO.println("La nota no existe en el arreglo.");
    }

    if (codigoPos != -1) {
        IO.println("El código de descuento es válido. Posición: " + codigoPos);
    } else {
        IO.println("El código de descuento no existe.");
    }


    // -----------------------------------------
    // PARTE III - BÚSQUEDA EXTERNA (SIMULADA)
    // -----------------------------------------
    long[] cedulas = new long[1000];

    for (int i = 0; i < cedulas.length; i++) {
        cedulas[i] = 1000000000L + i;
    }

    ClientSearch clientSearch = new ClientSearch();

    int clientePos = clientSearch.search(cedulas, 1000000500L);

    if (clientePos != -1) {
        IO.println("Cliente encontrado en la posición: " + clientePos);
    } else {
        IO.println("Cliente no encontrado.");
    }
}