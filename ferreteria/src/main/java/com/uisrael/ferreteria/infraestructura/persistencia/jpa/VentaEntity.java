package com.uisrael.ferreteria.infraestructura.persistencia.jpa;



import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name="venta")
public class VentaEntity implements Serializable {
	private static final long serialVersionUID = 1L;
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id
	private int id_venta;
	private int id_cliente;
	private int id_empleado;
	@Column(length = 30)
	private String numero_factura;
	private Date fecha_venta;
	@Column(precision = 10, scale = 2)//crea como decimal 
	private BigDecimal sub_total;
	@Column(precision = 10, scale = 2)//crea como decimal 
	private BigDecimal total;
	private boolean estado;

}
