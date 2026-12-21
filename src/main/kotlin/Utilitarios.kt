package org.example

import java.util.Scanner

object Utilitarios{


    fun corpo(){
        val sc = Scanner(System.`in`)
        while (true) {

            print("Digite o número 1,2 ou 3. Caso queira finalizar, digite 0:")
            val numero = sc.nextInt()
            try {
                val corSemafaro = gerarCorSemafaro(numero) ?: break
                println(atividadePorCor(corSemafaro))
            }catch ( e: RuntimeException){
                println("Erro! ${e.message} Tente novamente.")
            }
        }
        println("Desligando...")
    }

    private fun gerarCorSemafaro(numero:Int): Semafaro? = when (numero){
        1 -> Semafaro.Verde
        2 -> Semafaro.Amarelo
        3 -> Semafaro.Vermelho
        0 -> null
        else -> throw RuntimeException("Valor inválido!")
    }

    private fun atividadePorCor(cor: Semafaro) = when(cor){
        Semafaro.Verde -> "Quando o semáfaro seja ${cor}, siga em frente!"
        Semafaro.Amarelo -> "Quando o semáfaro seja ${cor}, se aproxime devagar..."
        Semafaro.Vermelho -> "Quando o semáfaro seja ${cor}, pare!"
    }


}