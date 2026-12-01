
public class MainPagamento {
	public static void main(String[] args) {
        // 1. Cria e preenche o objeto do sistema antigo (MPay)
        MPay pagamentoAntigo = new MpayImpl();
        pagamentoAntigo.setCustomerName("Ana Souza");
        pagamentoAntigo.setCreditCardNo("5412751234123456");
        pagamentoAntigo.setCardExpMonth("08");
        pagamentoAntigo.setCardExpYear("2028");
        pagamentoAntigo.setCardCVVNo((short) 789);
        pagamentoAntigo.setAmount(499.90);

        // 2. Envolve o objeto MPay dentro do Adapter para que ele atenda à interface PPay
        PPay pagamentoAdaptado = new MPayToPPayAdapter(pagamentoAntigo);

        // 3. Executa o método de teste que espera um PPay
        testPPay(pagamentoAdaptado);
    }

    // Método obrigatório conforme o enunciado da questão
    public static void testPPay(PPay pp) {
        System.out.println(pp.getCardOwnerName());
        System.out.println(pp.getCustCardNo());
        System.out.println(pp.getCardExpMonthDate());
        System.out.println(pp.getCVVNo());
        System.out.println(pp.getTotalAmount());
    }
}
