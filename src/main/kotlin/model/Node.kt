package model

/**
 * Definició de la classe model.Node per representar cada node de l'arbre
 */
data class Node(
    val valor: Int,
    val fills: List<Node> = listOf()
)