/**
 * Padrão Adapter (Object Adapter):
 * Permite que um objeto do tipo MPay seja utilizado onde um PPay é esperado,
 * traduzindo chamadas de métodos e adaptando formatos/tipos de dados.
 */
public class MPayToPPayAdapter implements PPay {
	// Referência ao objeto adaptado (Adaptee)
    private final MPay mpay;

    public MPayToPPayAdapter(MPay mpay) {
        this.mpay = mpay;
    }

    // --- Target interface (PPay) -> Adaptee (MPay) ---

    @Override
    public String getCustCardNo() {
        return mpay.getCreditCardNo();
    }

    @Override
    public void setCustCardNo(String custCardNo) {
        mpay.setCreditCardNo(custCardNo);
    }

    @Override
    public String getCardOwnerName() {
        return mpay.getCustomerName();
    }

    @Override
    public void setCardOwnerName(String cardOwnerName) {
        mpay.setCustomerName(cardOwnerName);
    }

    @Override
    public String getCardExpMonthDate() {
        // Adapta dois campos separados (mês e ano) para o formato MM/AAAA esperado em PPay
        return mpay.getCardExpMonth() + "/" + mpay.getCardExpYear();
    }

    @Override
    public void setCardExpMonthDate(String cardExpMonthDate) {
        // Caso o valor venha no formato "MM/AAAA", separa para preencher o MPay
        if (cardExpMonthDate != null && cardExpMonthDate.contains("/")) {
            String[] partes = cardExpMonthDate.split("/", 2);
            mpay.setCardExpMonth(partes[0]);
            mpay.setCardExpYear(partes[1]);
        } else {
            mpay.setCardExpMonth(cardExpMonthDate);
        }
    }

    @Override
    public Integer getCVVNo() {
        // Converte de Short (MPay) para Integer (PPay) com segurança contra null
        Short cvv = mpay.getCardCVVNo();
        return cvv != null ? cvv.intValue() : null;
    }

    @Override
    public void setCVVNo(Integer cVVNo) {
        mpay.setCardCVVNo(cVVNo != null ? cVVNo.shortValue() : null);
    }

    @Override
    public Double getTotalAmount() {
        return mpay.getAmount();
    }

    @Override
    public void setTotalAmount(Double totalAmount) {
        mpay.setAmount(totalAmount);
    }
}
