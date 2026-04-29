package unlar.edu.ar.tp2.model;

import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;

public class CuentaBancaria {

    private final String numeroCuenta;
    private BigDecimal saldo;
    private String titular;
    private boolean activa;
    private List<String> historial;

   public CuentaBancaria(String numeroCuenta, String titular, BigDecimal saldoInicial) {
    this.numeroCuenta = numeroCuenta;
    this.titular = titular;
    this.saldo = saldoInicial;
    this.activa = true;
    this.historial = new ArrayList<>();
}
    

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public boolean isActiva() {
        return activa;
    }

    public void desactivar() {
        this.activa = false;
    }

    public void agregarHistorial(String registro) {
        if (historial.size() >= 10) {
            historial.remove(0);
        }
        historial.add(registro);
    }

    public List<String> getHistorial() {
        return historial;
    }

    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }
}