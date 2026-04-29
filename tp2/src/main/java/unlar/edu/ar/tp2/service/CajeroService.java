package unlar.edu.ar.tp2.service;

import unlar.edu.ar.tp2.model.CuentaBancaria;
import unlar.edu.ar.tp2.model.Transaccion;
import unlar.edu.ar.tp2.model.TipoTransaccion;

import unlar.edu.ar.tp2.exception.CuentaInactivaException;
import unlar.edu.ar.tp2.exception.SaldoInsuficienteException;
import unlar.edu.ar.tp2.exception.LimiteExtraccionExcedidoException;

import java.math.BigDecimal;

public class CajeroService {

    public void depositar(CuentaBancaria cuenta, BigDecimal monto) throws CuentaInactivaException {
        validarActiva(cuenta);

        if (monto.compareTo(BigDecimal.ZERO) <= 0) return;

        cuenta.setSaldo(cuenta.getSaldo().add(monto));

        Transaccion t = new Transaccion(TipoTransaccion.DEPOSITO, monto, "Depósito");
        cuenta.agregarHistorial(t.generarLog(cuenta.getSaldo()));
    }

    public void extraer(CuentaBancaria cuenta, BigDecimal monto)
            throws CuentaInactivaException, SaldoInsuficienteException, LimiteExtraccionExcedidoException {

        validarActiva(cuenta);

        if (monto.compareTo(new BigDecimal("10000")) > 0)
            throw new LimiteExtraccionExcedidoException("Máximo $10.000");

        if (cuenta.getSaldo().compareTo(monto) < 0)
            throw new SaldoInsuficienteException("Saldo insuficiente");

        cuenta.setSaldo(cuenta.getSaldo().subtract(monto));

        Transaccion t = new Transaccion(TipoTransaccion.EXTRACCION, monto, "Extracción");
        cuenta.agregarHistorial(t.generarLog(cuenta.getSaldo()));
    }

    public void transferir(CuentaBancaria origen, CuentaBancaria destino, BigDecimal monto)
            throws Exception {

        extraer(origen, monto);
        depositar(destino, monto);
    }

    public BigDecimal consultarSaldo(CuentaBancaria cuenta) {
        return cuenta.getSaldo();
    }

    private void validarActiva(CuentaBancaria cuenta) throws CuentaInactivaException {
        if (!cuenta.isActiva())
            throw new CuentaInactivaException("Cuenta inactiva");
    }
}