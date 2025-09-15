public  class Cliente {
    private String Nome;
    private String CPF;

    public Cliente(String CPF, String nome) {
        Nome = nome;
        this.CPF = CPF;
    }

    public String getNome() {
        return Nome;
    }
    public String getCPF() {
        return CPF;
    }

    @Override
    public String toString() {
        return "Cliente{" + "Nome='" + Nome + '\'' + ", CPF='" + CPF + '\'' + '}';
    }
}
