package com.example.inventariocqrs.adapter.persistence;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity @Table(name = "productos")
public class ProductoJpaEntity {
    @Id private String id;
    @Column(nullable = false) private String nombre;
    private String categoria;
    @Column(nullable = false) private BigDecimal precioUnitario;
    @Column(nullable = false) private int stockDisponible;
    public ProductoJpaEntity() {}
    public ProductoJpaEntity(String id, String nombre, String categoria, BigDecimal precioUnitario, int stock) {
        this.id=id; this.nombre=nombre; this.categoria=categoria; this.precioUnitario=precioUnitario; this.stockDisponible=stock;
    }
    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getCategoria() { return categoria; }
    public BigDecimal getPrecioUnitario() { return precioUnitario; }
    public int getStockDisponible() { return stockDisponible; }
}
