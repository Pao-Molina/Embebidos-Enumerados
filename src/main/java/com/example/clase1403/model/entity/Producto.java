package com.example.clase1403.model.entity;

import com.example.clase1403.model.embeddable.Dimensiones;
import com.example.clase1403.model.enums.Estado;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

@Table(name = "Producto")

public class Producto {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private long id;

private String nombre;

@Embedded  //Se utilizan los embebidos para reducir el codigo que aparece. Es optimizacion, no en funcionalidad porque la tabla queda igual. (En nuestro proyecto serian Rol de admin y Rol de Jugador)
private Dimensiones dimensiones;

@Enumerated(EnumType.STRING) // Sirve para enumerar es una clase y en nuestro proyecto seria si el ugador esta activo o inactivo 
private Estado estado;
}
