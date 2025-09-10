public class Cuentabancaria {
    private String numeroCuenta;
    private int tipoCuenta;
    private int dni;
    private int saldo;

    public Cuentabancaria() {
    }

    public Cuentabancaria(String numeroCuenta, int tipoCuenta, int dni, int saldo) {
        this.numeroCuenta = numeroCuenta;
        this.tipoCuenta = tipoCuenta;
        this.dni = dni;
        this.saldo = saldo;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public int getTipoCuenta() {
        return tipoCuenta;
    }

    public void setTipoCuenta(int tipoCuenta) {
        this.tipoCuenta = tipoCuenta;
    }

    public int getDni() {
        return dni;
    }

    public void setDni(int dni) {
        this.dni = dni;
    }

    public int getSaldo() {
        return saldo;
    }

    public void setSaldo(int saldo) {
        this.saldo = saldo;
    }

    @Override
    public String toString() {
        return "Cuentabancaria{" +
                "numeroCuenta='" + numeroCuenta + '\'' +
                ", tipoCuenta=" + tipoCuenta +
                ", dni=" + dni +
                ", saldo=" + saldo +
                '}';
    }

    public double Ingresar(int n){
        double suma= n + saldo;
        saldo+=n;
        return suma;
    }

    public double Retiro(int r){
        double resta=0;
        if (r>saldo){
            System.out.println("Saldo insuficiente");
        }else{
            resta= saldo-r;
            saldo-=r;
        }
        return resta;
    }
    public  void Extraccion(){
        System.out.println("Saldo actual: "+ saldo);
        double porcentje= saldo* 0.2;
        System.out.println("20% de su saldo: " + porcentje);
        double ext = saldo-porcentje;
        saldo-=porcentje;
        System.out.println("Saldo despues de retiro: "+ saldo);
    }


}
