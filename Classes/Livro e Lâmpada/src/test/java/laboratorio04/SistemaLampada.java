package laboratorio04;

import Lab01.Lampada;

public class SistemaLampada {

    private Lampada lampada;

    /**
     * Construtor do sistema.
     * Cria uma lâmpada padrão (LED, BRANCA, desligada).
     */
    public SistemaLampada() {
        this.lampada = new Lampada();
    }

    /**
     * Construtor que recebe uma lâmpada já criada.
     *
     * @param lampada Lâmpada a ser gerenciada
     */
    public SistemaLampada(Lampada lampada) {
        this.lampada = lampada;
    }

    /**
     * Retorna a lâmpada atual.
     *
     * @return Lâmpada atual
     */
    public Lampada getLampada() {
        return lampada;
    }

    /**
     * Define uma nova lâmpada.
     *
     * @param lampada Nova lâmpada
     */
    public void setLampada(Lampada lampada) {
        this.lampada = lampada;
    }

    /**
     * Liga a lâmpada.
     */
    public void ligarLampada() {
        if (lampada != null) {
            lampada.ligar();
        }
    }

    /**
     * Desliga a lâmpada.
     */
    public void desligarLampada() {
        if (lampada != null) {
            lampada.desligar();
        }
    }

    /**
     * Alterna o estado da lâmpada.
     */
    public void alternarEstado() {
        if (lampada != null) {
            lampada.alternarEstado();
        }
    }

    /**
     * Retorna o estado da lâmpada como texto.
     *
     * @return "Ligada" ou "Desligada"
     */
    public String getEstadoAtual() {
        if (lampada != null) {
            return lampada.getEstadoTexto();
        }
        return "Nenhuma lâmpada";
    }

    /**
     * Altera o tipo da lâmpada.
     *
     * @param tipo Novo tipo ("LED" ou "FLUORESCENTE")
     */
    public void setTipoLampada(String tipo) {
        if (lampada != null) {
            lampada.tipo = tipo;
        }
    }

    /**
     * Altera a cor da lâmpada.
     *
     * @param cor Nova cor ("BRANCA", "AMARELA" ou "RGB")
     */
    public void setCorLampada(String cor) {
        if (lampada != null) {
            lampada.cor = cor;
        }
    }

    /**
     * Retorna informações da lâmpada.
     *
     * @return Informações da lâmpada
     */
    public String getInfoLampada() {
        if (lampada != null) {
            return lampada.exibirInfo();
        }
        return "Nenhuma lâmpada";
    }
}