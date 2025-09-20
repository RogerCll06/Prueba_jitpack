package cibertec.sprinlib.DTOs;

import org.springframework.stereotype.Service;

@Service
public class MiServicio {
    public String saludar(String nombre) {
        return "Hola " + nombre;
    }
}
