package org.example

sealed interface Semafaro{
    data object Verde: Semafaro
    data object Amarelo: Semafaro
    data object Vermelho: Semafaro
}