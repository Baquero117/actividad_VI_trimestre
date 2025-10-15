import java.util.Scanner
fun main(){
    val scanner= Scanner (System.`in`)
    val libros= Array<Libro?>(5){null}

    println("resgistro libros")


   for (i in libros.indices){
       println("\n libro ${i+1}: ")
       println("titulo: ")
       val titulo= scanner.nextLine()

       print("Autor: ")
       val autor = scanner.nextLine()

       print("Año de publicación: ")
       val anioPublicacion = scanner.nextInt()
       scanner.nextLine()

       libros[i] = Libro(titulo, autor, anioPublicacion)
   }


    println("\n=== LISTA DE LIBROS REGISTRADOS ===")
    for (libro in libros) {
        libro?.mostrarInformacion()
    }

    print("\nEscribe el título del libro a buscar: ")
    val tituloBuscar = scanner.nextLine()
    var encontrado = false

    for (libro in libros) {
        if (libro?.getTitulo()?.equals(tituloBuscar, ignoreCase = true) == true) {
            println("\n Libro encontrado:")
            libro.mostrarInformacion()
            encontrado = true
            break
        }
    }


    if (!encontrado) {
        println(" No se encontró libro con ese título.")
    }

    var libroMasAntiguo = libros[0]

    for (libro in libros) {
        if (libro != null && libroMasAntiguo != null) {
            if (libro.getAnioPublicacion() < libroMasAntiguo.getAnioPublicacion()) {
                libroMasAntiguo = libro
            }
        }
    }

    println("\n El libro más antiguo es:")
    libroMasAntiguo?.mostrarInformacion()

}