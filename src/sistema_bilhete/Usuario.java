package sistema_bilhete;

public class Usuario {
    private String nome;
    private long cpf;
    private TipoTarifa tipoTarifa;

    public Usuario(String nome, long cpf, TipoTarifa tipoTarifa) {
        this.nome = nome;
        this.cpf = cpf;
        this.tipoTarifa = tipoTarifa;
    }

    public String getNome() {
        return nome; }

    public long getCpf() {
        return cpf; }

    public TipoTarifa getTipoTarifa() {
        return tipoTarifa; }

}
