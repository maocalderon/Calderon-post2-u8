package com.example.inventariocqrs.domain;
public class StockInsuficienteException extends RuntimeException {
    public StockInsuficienteException(ProductoId id, int disponible, int pedido) {
        super("Stock insuficiente para producto " + id + ". Disponible: " + disponible + ", solicitado: " + pedido);
    }
}
