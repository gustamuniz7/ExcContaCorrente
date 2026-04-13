public class ContaCorrente extends Cliente {
    String numero;
    String tipo;
    Cliente primeiroTitular;
    Cliente segundoTitular;
    double saldo;
    double limiteTotal;

    void credito(double valor){
        double novoSaldo = this.saldo + valor;
        this.saldo = novoSaldo;
    }

    void debito(double valor){
        double novoSaldo = this.saldo - valor;
        this.saldo = novoSaldo;
    }

    boolean estaDevedor(){
        if (saldo < 0){
            return true;
        }else {
            return false;
        }
    }
    void resumo(){
        System.out.println("Número da Conta corrente: " + numero +
                "\nNome do primeiro titular: " + primeiroTitular.nome +
                "\nNome do segundo titular: " + segundoTitular +
                "\nSaldo Atual: " + saldo + "\nLimite Atual " + (limiteTotal + saldo) +
                "\nLimite total: " + limiteTotal);

        if (estaDevedor()){
            System.out.println("Procure o seu gerente!");
        }
    }


}
