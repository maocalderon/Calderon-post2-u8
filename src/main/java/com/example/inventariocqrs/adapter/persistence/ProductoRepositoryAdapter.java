package com.example.inventariocqrs.adapter.persistence;
import com.example.inventariocqrs.command.repository.ProductoWriteRepository;
import com.example.inventariocqrs.domain.Producto;
import com.example.inventariocqrs.domain.ProductoId;
import com.example.inventariocqrs.query.model.ProductoView;
import com.example.inventariocqrs.query.repository.ProductoReadRepository;
import org.springframework.stereotype.Component;
import java.util.*;
import java.util.stream.Collectors;
@Component
public class ProductoRepositoryAdapter implements ProductoWriteRepository, ProductoReadRepository {
    private final ProductoJpaRepository jpa;
    public ProductoRepositoryAdapter(ProductoJpaRepository jpa) { this.jpa = jpa; }
    @Override public void guardar(Producto p) { jpa.save(new ProductoJpaEntity(p.getId().toString(), p.getNombre(), p.getCategoria(), p.getPrecioUnitario(), p.getStockDisponible())); }
    @Override public Optional<Producto> buscarPorId(ProductoId id) { return jpa.findById(id.toString()).map(e -> new Producto(new ProductoId(e.getId()), e.getNombre(), e.getCategoria(), e.getPrecioUnitario(), e.getStockDisponible())); }
    @Override public void eliminar(ProductoId id) { jpa.deleteById(id.toString()); }
    @Override public List<ProductoView> buscarTodos() { return jpa.findAll().stream().map(e -> new ProductoView(e.getId(), e.getNombre(), e.getCategoria(), e.getPrecioUnitario(), e.getStockDisponible(), ProductoView.calcularEstado(e.getStockDisponible()))).collect(Collectors.toList()); }
    @Override public Optional<ProductoView> buscarPorId(String id) { return jpa.findById(id).map(e -> new ProductoView(e.getId(), e.getNombre(), e.getCategoria(), e.getPrecioUnitario(), e.getStockDisponible(), ProductoView.calcularEstado(e.getStockDisponible()))); }
}
