package unlar.edu.ar.tp2.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transaccion {

    private TipoTransaccion tipo;
    private BigDecimal monto;
    private LocalDateTime fecha;
    private String descripcion;

    public Transaccion(TipoTransaccion tipo, BigDecimal monto, String descripcion) {
        this.tipo = tipo;
        this.monto = monto;
        this.fecha = LocalDateTime.now();
        this.descripcion = descripcion;
    }

    public String generarLog(BigDecimal saldo) {
        return "[" + fecha + "] " + tipo + ": $" + monto + " | Saldo: $" + saldo;
    }
}

