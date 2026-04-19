package com.example.inventariocqrs.adapter.web;
import com.example.inventariocqrs.command.*;
import com.example.inventariocqrs.command.handler.*;
import com.example.inventariocqrs.domain.ProductoId;
import com.example.inventariocqrs.query.*;
import com.example.inventariocqrs.query.handler.*;
import com.example.inventariocqrs.query.model.ProductoView;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@RequestMapping("/api/inventario")
public class ProductoController {
    private final AgregarProductoHandler agregarHandler;
    private final ActualizarStockHandler stockHandler;
    private final EliminarProductoHandler eliminarHandler;
    private final BuscarProductoQueryHandler buscarHandler;
    private final ListarProductosQueryHandler listarHandler;
    public ProductoController(AgregarProductoHandler a, ActualizarStockHandler s, EliminarProductoHandler e, BuscarProductoQueryHandler b, ListarProductosQueryHandler l) {
        agregarHandler=a; stockHandler=s; eliminarHandler=e; buscarHandler=b; listarHandler=l;
    }
    @PostMapping("/productos") @ResponseStatus(HttpStatus.CREATED)
    public Map<String,String> agregar(@RequestBody AgregarProductoCommand cmd) {
        ProductoId id = agregarHandler.handle(cmd);
        return Map.of("productoId", id.toString());
    }
    @PatchMapping("/productos/{id}/stock")
    public Map<String,String> actualizarStock(@PathVariable String id, @RequestBody ActualizarStockCommand cmd) {
        return Map.of("mensaje", stockHandler.handle(new ActualizarStockCommand(id, cmd.delta(), cmd.motivo())));
    }
    @DeleteMapping("/productos/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable String id) { eliminarHandler.handle(new EliminarProductoCommand(id)); }
    @GetMapping("/productos")
    public List<ProductoView> listar(@RequestParam(defaultValue = "false") boolean soloDisponibles) {
        return listarHandler.handle(new ListarProductosQuery(soloDisponibles));
    }
    @GetMapping("/productos/{id}")
    public ProductoView buscar(@PathVariable String id) { return buscarHandler.handle(new BuscarProductoQuery(id)); }
}
