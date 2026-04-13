public class ProgramaBanco extends ContaCorrente {
    public static void main(String[] args) {
        Cliente cli1 = new Cliente();
        cli1.cpf = "123.456.789-01";
        cli1.nome = "Gustavo";
        cli1.endereco = "Avenida paulista 1200";
        cli1.anoNascimento = "01/01/2000";

       ContaCorrente c1 = new ContaCorrente();
       c1.numero = "1";
       c1.tipo = "PJ";
       c1.primeiroTitular = cli1;
       c1.saldo = 2200;
       c1.limiteTotal = 3000;


       c1.credito(700);
       c1.debito(250);
       c1.estaDevedor();
       c1.resumo();
    }
}
