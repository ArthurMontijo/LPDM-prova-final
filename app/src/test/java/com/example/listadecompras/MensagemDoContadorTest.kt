
package com.example.listadecompras

import org.junit.Assert.assertEquals
import org.junit.Test

class MensagemDoContadorTest {

    @Test
    fun listaVazia() {
        assertEquals(
            "Sua lista está vazia",
            mensagemDoContador(0)
        )
    }

    @Test
    fun listaComTresItens() {
        assertEquals(
            "3 itens na lista",
            mensagemDoContador(3)
        )
    }
}
