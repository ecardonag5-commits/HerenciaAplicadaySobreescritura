package CuentayCuentaCorriente;

public class CuentaCorriente extends Cuenta {
	private double limiteSobregiro;
	
	  public CuentaCorriente(double saldo, double limiteSobregiro) {
	        super(saldo); // Llama al constructor de Cuenta
	        this.limiteSobregiro = limiteSobregiro;
	    }
	  

	    public double getLimiteSobregiro() {
		return limiteSobregiro;
	}


	  public void setLimiteSobregiro(double limiteSobregiro) {
		  this.limiteSobregiro = limiteSobregiro;
	  }


		@Override
	    public void retirar(double monto) {
	        // Permite retirar incluso si el saldo queda negativo, respetando el límite
	        if (monto <= (saldo + limiteSobregiro)) {
	            saldo -= monto;
	            System.out.println("Retiro realizado (con posible sobregiro): " + monto);
	        } else {
	            System.out.println("Límite de sobregiro excedido.");
	        }
	    }

}
	
