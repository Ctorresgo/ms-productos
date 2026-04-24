package co.unbosque.msproductos.BO;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import co.unbosque.msproductos.DAO.ProductoDAO;
import co.unbosque.msproductos.DTO.Producto;

@RestController
@CrossOrigin(origins = "*")
public class ProductoBO {

    @Autowired
    ProductoDAO productoDAO;

    @GetMapping("/productos/listar")
    public List<Producto> listar() {
        return productoDAO.findAll();
    }

    @PostMapping("/productos/guardar")
    public void guardar(@RequestBody Producto producto) {
        productoDAO.save(producto);
    }

    @PutMapping("/productos/actualizar")
    public void actualizar(@RequestBody Producto producto) {
        productoDAO.save(producto);
    }

    @DeleteMapping("/productos/eliminar/{id}")
    public void eliminar(@PathVariable String id) {
        productoDAO.deleteById(id);
    }
}