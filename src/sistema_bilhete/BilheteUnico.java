package sistema_bilhete;

import java.util.Random;

public class BilheteUnico {
    private int numero;
    private double saldo;
    private final static double TARIFA_BASE = 5.40;
    private Usuario usuario;

    public BilheteUnico(Usuario usuario) {
        this.numero = gerarNumero();
        this.saldo = 0.0;
        this.usuario = usuario;
    }

    private int gerarNumero() {
        Random random = new Random();
        return random.nextInt(1000, 9999);
    }

    public void carregar(double valor) {
        if (valor <= 0) {
            System.out.println("Erro: O valor da recarga deve ser maior que zero!");
            return;
        }
        this.saldo += valor;
        System.out.println("Recarga de R$ " + String.format("%.2f", valor) + " realizada com sucesso.");
    }

    public double calcularTarifa() {
        return TARIFA_BASE * usuario.getTipoTarifa().getMultiplicador();
    }

    public boolean passarNaCatraca() {
        double valorDescontado = calcularTarifa();

        if (this.saldo < valorDescontado) {
            return false;
        }

        this.saldo -= valorDescontado;
        return true;
    }

    public double getSaldo() {
        return saldo;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public int getNumero() {
        return numero;
    }
}
