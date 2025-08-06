public class ContaBancaria {
     private Cliente cliente;
     private int numero;;
     private double limite;
     private double saldo;

    public  ContaBancaria (Cliente cliente, int numero, double limite, double saldo) {
        this.numero = numero;
        this.cliente = cliente;
        this.saldo = saldo;
        this. limite = limite;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getLimite() {
        return limite;
    }

    public void setLimite(double limite) {
        this.limite = limite;
    }

    public void depositar(double valor) {
        saldo += valor;

    }
    public boolean sacar(double valor){
        if (valor <= saldo + limite) {
            saldo -=valor;
            return true;
        }
        return false;

    }
    public void mostrarSaldo(){
        System.out.println("Nome:" + cliente.nome);
        System.out.println("CPF:" + cliente.cnpj);
        System.out.println("Número da conta: " + numero);
        System.out.println("Saldo atual: R$" + saldo);



    }
    public  void exibirSaldo() {
        System.out.println("Saldo atual: R$" + saldo);
    }





}
