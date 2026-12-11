package model

data class Persona(
    var nom: String,
    var cognom: String,
    //TODO: Afegir més atributs
    var fillis: MutableList<Persona> = mutableListOf()
)
