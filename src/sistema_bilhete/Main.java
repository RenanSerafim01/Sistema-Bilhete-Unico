package sistema_bilhete;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static List<BilheteUnico> bancoDeBilhetes = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;

        do {
            System.out.println("\n--- SISTEMA SPTRANS - BILHETE ÚNICO ---");
            System.out.println("[1] Cadastrar novo bilhete");
            System.out.println("[2] Carregar bilhete");
            System.out.println("[3] Consultar saldo");
            System.out.println("[4] Passar na catraca");
            System.out.println("[5] Listar todos os usuários");
            System.out.println("[6] Finalizar");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch(opcao) {
                case 1 -> cadastrar();
                case 2 -> carregar();
                case 3 -> consultarSaldo();
                case 4 -> passarNaCatraca();
                case 5 -> listarUsuarios();
                case 6 -> System.out.println("Sistema finalizado. Até breve!");
                default -> System.out.println("Opção inválida. Tente novamente.");
            }
        } while(opcao != 6);
    }

    private static void cadastrar() {
        System.out.print("Nome do usuário: ");
        String nome = sc.next();

        System.out.print("CPF (apenas números): ");
        long cpf = sc.nextLong();

        if (pesquisar(cpf) != null) {
            System.out.println("Erro: Já existe um bilhete atrelado a este CPF.");
            return;
        }

        System.out.println("Tipos de tarifa: 1-COMUM | 2-ESTUDANTE | 3-PROFESSOR");
        System.out.print("Escolha o tipo: ");
        int tipo = sc.nextInt();

        TipoTarifa tipoTarifa = switch (tipo) {
            case 2 -> TipoTarifa.ESTUDANTE;
            case 3 -> TipoTarifa.PROFESSOR;
            default -> TipoTarifa.COMUM;
        };

        Usuario novoUsuario = new Usuario(nome, cpf, tipoTarifa);
        BilheteUnico novoBilhete = new BilheteUnico(novoUsuario);
        bancoDeBilhetes.add(novoBilhete);

        System.out.println("Bilhete gerado com sucesso! Número: " + novoBilhete.getNumero());
    }

    private static void carregar() {
        System.out.print("Informe o CPF para recarga: ");
        long cpf = sc.nextLong();
        BilheteUnico bilhete = pesquisar(cpf);

        if (bilhete != null) {
            System.out.print("Valor da recarga: R$ ");
            double valor = sc.nextDouble();
            bilhete.carregar(valor);
        } else {
            System.out.println("Bilhete não encontrado.");
        }
    }

    private static void consultarSaldo() {
        System.out.print("Informe o CPF para consulta: ");
        long cpf = sc.nextLong();
        BilheteUnico bilhete = pesquisar(cpf);

        if(bilhete != null) {
            System.out.printf("Saldo atual: R$ %.2f\n", bilhete.getSaldo());
        } else {
            System.out.println("Bilhete não encontrado.");
        }
    }

    private static void passarNaCatraca() {
        System.out.print("Informe o CPF para passar na catraca: ");
        long cpf = sc.nextLong();
        BilheteUnico bilhete = pesquisar(cpf);

        if(bilhete != null) {
            if(bilhete.passarNaCatraca()) {
                System.out.println("Catraca liberada! Boa viagem, " + bilhete.getUsuario().getNome() + ".");

                System.out.printf("Saldo restante: R$ %.2f\n", bilhete.getSaldo());
            } else {
                System.out.println("Catraca bloqueada: Saldo insuficiente. Saldo atual: R$ " + String.format("%.2f", bilhete.getSaldo()));
            }
        } else {
            System.out.println("Bilhete não encontrado.");
        }
    }

    private static void listarUsuarios() {
        if (bancoDeBilhetes.isEmpty()) {
            System.out.println("Nenhum bilhete cadastrado ainda.");
            return;
        }
        System.out.println("\n--- USUÁRIOS CADASTRADOS ---");
        for (BilheteUnico b : bancoDeBilhetes) {
            System.out.println("CPF: " + b.getUsuario().getCpf() +
                    " | Nome: " + b.getUsuario().getNome() +
                    " | Saldo: R$ " + String.format("%.2f", b.getSaldo()));
        }
    }

    private static BilheteUnico pesquisar(long cpf) {
        for (BilheteUnico bilhete : bancoDeBilhetes) {
            if (bilhete.getUsuario().getCpf() == cpf) {
                return bilhete;
            }
        }
        return null;
    }
}
