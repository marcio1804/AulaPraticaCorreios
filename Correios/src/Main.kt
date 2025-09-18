// Representa um pacote com ID e log de fiscalização
data class Pacote(val id: Int, val log: List<String> = emptyList()) {

    fun receber(): Pacote {
        val mensagem = "Pacote $id recebido no centro de distribuição"
        println(mensagem)
        return this.adicionarLog(mensagem)
    }

    fun entregar(): Pacote {
        val mensagem = "Pacote $id enviado para entrega"
        println(mensagem)
        return this.adicionarLog(mensagem)
    }

    fun rastrear(): Pacote {
        val mensagem = "Pacote $id rastreado com sucesso"
        println(mensagem)
        return this.adicionarLog(mensagem)
    }

    fun monitorar(): Pacote {
        val mensagem = "Monitoramento do pacote $id concluído"
        println(mensagem)
        return this.adicionarLog(mensagem)
    }

    fun finalizar(): Pacote {
        val mensagem = "Fiscalização do pacote $id finalizada\n"
        println(mensagem)
        return this.adicionarLog(mensagem)
    }

    private fun adicionarLog(mensagem: String): Pacote {
        return this.copy(log = log + mensagem)
    }
}

// Classe que fiscaliza uma lista de pacotes aplicando etapas
class FiscalizadorDePacotes(private val pacotes: List<Pacote>) {

    // Lista das etapas a serem fiscalizadas
    private val etapas: List<(Pacote) -> Pacote> = listOf(
        { it.receber() },
        { it.entregar() },
        { it.rastrear() },
        { it.monitorar() },
        { it.finalizar() }
    )

    fun iniciarFiscalizacao() {
        fiscalizarProximo(pacotes)
    }

    // Recursividade para aplicar as etapas a cada pacote
    private fun fiscalizarProximo(restantes: List<Pacote>) {
        restantes
            .takeIf { it.isNotEmpty() }
            ?.let { lista ->
                val pacote = lista.first()
                val fiscalizado = etapas.fold(pacote) { acc, etapa -> etapa(acc) }
                fiscalizarProximo(lista.drop(1))
            }
    }
}

// Função principal
fun main() {
    val pacotes = listOf(
        Pacote(1),
        Pacote(2),
        Pacote(3) ,
        Pacote(4)
    )

    val fiscalizador = FiscalizadorDePacotes(pacotes)
    fiscalizador.iniciarFiscalizacao()
}
