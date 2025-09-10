package src.introducao;

public class Banco {

    private String codeId;
    private String customer;
    private String numberAccount;
    private String agency;
    private String codeBank;

    public String getCodeId() {
        return codeId;
    }

    public String getCustomer() {
        return customer;
    }

    public String getNumberAccount() {
        return numberAccount;
    }

    public String getAgency() {
        return agency;
    }

    public String getCodeBank() {
        return codeBank;
    }

    public void setCodeId(String codeId) {
        this.codeId = codeId;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public void setNumberAccount(String numberAccount) {
        this.numberAccount = numberAccount;
    }

    public void setAgency(String agency) {
        this.agency = agency;
    }

    public void setCodeBank(String codeBank) {
        this.codeBank = codeBank;
    }

    public Banco(String codeId, String customer, String numberAccount, String agency, String codeBank) {
        this.codeId = codeId;
        this.customer = customer;
        this.numberAccount = numberAccount;
        this.agency = agency;
        this.codeBank = codeBank;
    }
}
