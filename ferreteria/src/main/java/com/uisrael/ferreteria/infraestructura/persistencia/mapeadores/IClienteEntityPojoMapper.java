package com.uisrael.ferreteria.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.ferreteria.dominio.entidades.Cliente;
import com.uisrael.ferreteria.infraestructura.persistencia.jpa.ClienteEntity;

@Mapper (componentModel = "spring")
public interface IClienteEntityPojoMapper {
	Cliente toDominio (ClienteEntity entity);// mapeando entity a pojo
	ClienteEntity toEntity(Cliente clientepojo);//mapeo de nuestro pojo a entity bd

}
