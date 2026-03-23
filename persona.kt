class Persona (val nombre: String,val edad: Int){
    fun mostrarInformacion(){
        println("Nombre : $nombre")
        println("Edad : $edad")
    }
}
fun main(){
    val persona1 =Persona("Oliver",31)
    persona1.mostrarInformacion()
}