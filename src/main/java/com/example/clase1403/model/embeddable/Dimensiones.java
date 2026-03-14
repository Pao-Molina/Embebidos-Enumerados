package com.example.clase1403.model.embeddable;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class Dimensiones {

private double ancho;
private double alto;

}
