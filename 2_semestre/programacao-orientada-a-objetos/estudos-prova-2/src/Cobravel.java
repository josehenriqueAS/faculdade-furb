public interface Cobravel {
    double calcularValorCobrar();
    
    default String gerarComprovante() {
        return String.format(java.util.Locale.forLanguageTag("pt-BR"), "Valor a cobrar: R$ %.2f", calcularValorCobrar());
    }
}
