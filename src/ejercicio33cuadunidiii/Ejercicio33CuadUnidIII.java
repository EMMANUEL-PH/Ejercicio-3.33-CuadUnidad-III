package ejercicio33cuadunidiii;

/**
 * Ejercicio 3.33
 * Main de pruebas
 * Fecha de entrega 27/11/2025
 * @author Emmanuel Ponce Humildad
 */
public class Ejercicio33CuadUnidIII 
{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        System.out.println("--- PRUEBA CUENTA AHORRO ---");
        
        CCuentaAhorro ahorro = new CCuentaAhorro("Laura Martinez", "001A", 500.00, 5.0);
        
        System.out.println(ahorro);//mostramos la informacion de cuenta de ahorro 
        
        ahorro.retirar(75.00); //hacemos un retiro
        System.out.println("Despues de retiro: " + ahorro.consultarSaldo()); // consultmos el saldo
        
        System.out.println("\n--- PRUEBA CUENTA CORRIENTE ---");
        
        CCuentaCorriente corriente = new CCuentaCorriente("Carlos Ruiz", "002C", 15000.00, 2.0);
        System.out.println(corriente); //mostramos la informacion de cuenta corriente
        
        corriente.depositar(12000.00);  // depositamos
        System.out.println("Despues de deposito: " + corriente.consultarSaldo());// mostramos saldo despues del deposito
    }
    
}
