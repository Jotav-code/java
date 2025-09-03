import java.awt.*;
import javax.swing.*;

public class BancoGUI extends JFrame {
    private Banco banco = new Banco();

    private JTextField nomeField, cpfField, saldoField, valorField, cpfBuscaField;
    private JTextArea areaTexto;

    public BancoGUI() {
        setTitle("Poxim Bank");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // Campos de entrada
        nomeField = new JTextField(10);
        cpfField = new JTextField(10);
        saldoField = new JTextField(5);
        valorField = new JTextField(5);
        cpfBuscaField = new JTextField(10);

        JButton criarClienteBtn = new JButton("Criar Cliente");
        JButton depositarBtn = new JButton("Depositar");
        JButton sacarBtn = new JButton("Sacar");
        JButton saldoBtn = new JButton("Ver Saldo");

        areaTexto = new JTextArea(10, 40);
        areaTexto.setEditable(false);

        // Adicionando na tela
        add(new JLabel("Nome:"));
        add(nomeField);
        add(new JLabel("CPF:"));
        add(cpfField);
        add(new JLabel("Saldo Inicial:"));
        add(saldoField);
        add(criarClienteBtn);

        add(new JLabel("CPF (operar):"));
        add(cpfBuscaField);
        add(new JLabel("Valor:"));
        add(valorField);
        add(depositarBtn);
        add(sacarBtn);
        add(saldoBtn);

        add(new JScrollPane(areaTexto));

        // Ações
        criarClienteBtn.addActionListener(e -> criarCliente());
        depositarBtn.addActionListener(e -> depositar());
        sacarBtn.addActionListener(e -> sacar());
        saldoBtn.addActionListener(e -> verSaldo());
    }

    private void criarCliente() {
        String nome = nomeField.getText();
        String cpf = cpfField.getText();
        double saldo = Double.parseDouble(saldoField.getText());

        Cliente cliente = new Cliente(nome, cpf, new ContaCorrente(saldo, 200));
        banco.adicionarCliente(cliente);

        areaTexto.append("Cliente criado: " + nome + " (CPF: " + cpf + ")\n");

        nomeField.setText("");
        cpfField.setText("");
        saldoField.setText("");
    }

    private void depositar() {
        String cpf = cpfBuscaField.getText();
        double valor = Double.parseDouble(valorField.getText());

        Cliente cliente = banco.buscarCliente(cpf);
        if (cliente != null) {
            cliente.getConta().depositar(valor);
            areaTexto.append("Depósito de R$" + valor + " realizado.\n");
        } else {
            areaTexto.append("Cliente não encontrado.\n");
        }
    }

    private void sacar() {
        String cpf = cpfBuscaField.getText();
        double valor = Double.parseDouble(valorField.getText());

        Cliente cliente = banco.buscarCliente(cpf);
        if (cliente != null) {
            if (cliente.getConta().sacar(valor)) {
                areaTexto.append("Saque de R$" + valor + " realizado.\n");
            } else {
                areaTexto.append("Saldo insuficiente.\n");
            }
        } else {
            areaTexto.append("Cliente não encontrado.\n");
        }
    }

    private void verSaldo() {
        String cpf = cpfBuscaField.getText();
        Cliente cliente = banco.buscarCliente(cpf);
        if (cliente != null) {
            areaTexto.append("Saldo atual: R$" + cliente.getConta().getSaldo() + "\n");
        } else {
            areaTexto.append("Cliente não encontrado.\n");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new BancoGUI().setVisible(true);
        });
    }
}
