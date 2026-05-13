package com.ucb.mapexplorer.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class NavRoute {

    @Serializable
    object Login : NavRoute()

    @Serializable
    object Register : NavRoute()

    // Contenedor principal con bottom nav
    @Serializable
    object Main : NavRoute()

    // Las 4 secciones del juego
    @Serializable
    object Map : NavRoute()        // Mapa principal

    @Serializable
    object Social : NavRoute()     // Espacio Social

    @Serializable
    object Rewards : NavRoute()    // Recompensas

    @Serializable
    object Community : NavRoute()  // Comunidad

    @Serializable
    object Profile : NavRoute()    // Perfil
}