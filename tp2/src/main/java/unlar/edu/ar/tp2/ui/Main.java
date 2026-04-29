package unlar.edu.ar.tp2.ui;

import unlar.edu.ar.tp2.model.CuentaBancaria;
import unlar.edu.ar.tp2.service.CajeroService;
import java.math.BigDecimal;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CajeroService service = new CajeroService();

        CuentaBancaria cuenta = new CuentaBancaria("001", "Paula", new BigDecimal("5000"));

        int opcion;

        do {
            System.out.println("\n--- CAJERO ---");
            System.out.println("1. Depositar");
            System.out.println("2. Extraer");
            System.out.println("3. Ver saldo");
            System.out.println("4. Salir");

            opcion = sc.nextInt();

            try {
                switch (opcion) {
                    case 1 -> {
                        System.out.print("Monto: ");
                        BigDecimal monto = sc.nextBigDecimal();
                        service.depositar(cuenta, monto);
                    }
                    case 2 -> {
                        System.out.print("Monto: ");
                        BigDecimal monto = sc.nextBigDecimal();
                        service.extraer(cuenta, monto);
                    }
                    case 3 -> {
                        System.out.println("Saldo: $" + service.consultarSaldo(cuenta));
                    }
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (opcion != 4);

        sc.close();
    }
}