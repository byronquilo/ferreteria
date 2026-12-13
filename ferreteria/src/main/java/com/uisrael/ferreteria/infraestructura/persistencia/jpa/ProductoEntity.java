package com.uisrael.ferreteria.infraestructura.persistencia.jpa;



import java.io.Serializable;
import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name="producto")
public class ProductoEntity implements Serializable {
	private static final long serialVersionUID = 1L;
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id
	private int id_producto;
	private int id_categoria;
	private int id_proveedor;
	@Column(length = 30)
	private String codigo;
	@Column(length = 150)
	private String nombre;
	@Column(length = 30)
	private String marca;
	@Column(length = 20)
	private String unidad_medida;
	@Column(precision = 10, scale = 2)//crea como decimal 
	private BigDecimal precio_compra;
	@Column(precision = 10, scale = 2)//crea como decimal 
	private BigDecimal precioventa;
	@Column(name = "estado")// se le asigna al esto activo o inactivo 
	private boolean estado = true;// por defecto queda activo

}
