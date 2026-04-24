package co.unbosque.msproductos.DAO;

import org.springframework.data.mongodb.repository.MongoRepository;
import co.unbosque.msproductos.DTO.Producto;

public interface ProductoDAO extends MongoRepository<Producto, String> {

}