class Libro(
    private var titulo: String,
    private var autor: String,
    private var anioPublicacion: Int
){
    fun getTitulo(): String=titulo
    fun setTitulo(autor: String){this.titulo=titulo}

    fun getAutor(): String=autor
    fun setAutor(autor: String){this.autor=autor}

    fun getAnioPublicacion(): Int =anioPublicacion
    fun setAnioPublicacion(anioPublicacion: Int){this.anioPublicacion=anioPublicacion}



    fun mostrarInformacion() {
        println("Título: $titulo")
        println("Autor: $autor")
        println("Año de publicación: $anioPublicacion")
        println("-------------------------------")
    }
}

