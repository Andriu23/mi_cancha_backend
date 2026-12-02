package com.micancha.config;
import com.micancha.entity.CanchaEntity;
import com.micancha.repository.CanchaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
@Component
public class CanchasIniciales implements CommandLineRunner {
    private final CanchaRepository repo;
    public CanchasIniciales(CanchaRepository repo){this.repo=repo;}
    @Transactional public void run(String... args){
        registrar("Cancha El Paraiso", "Medellín", "Colombia", "60000", "Cancha-Baloncesto", "Baloncesto");
        registrar("Cancha Marbella", "Bogotá", "Colombia", "90000", "Cancha-Futbol", "Fútbol");
        registrar("Cancha El Remate", "Medellín", "Colombia", "70000", "Cancha-Volley", "Volleyball");
        registrar("Cancha El Salitre", "Bogotá", "Colombia", "150000", "Cancha-Tenis", "Tennis");
        registrar("Cancha Arena 7", "Bogotá", "Colombia", "80000", "futsal", "Futsal");
        registrar("Cancha SanCristobal", "Medellín", "Colombia", "180000", "Cancha-Americano", "Futbol Americano");
        registrar("Cancha Jardines", "Bogotá", "Colombia", "180000", "Cancha-Beisbol", "Beisbol");
        registrar("Coliseo Arequipa", "Arequipa", "Perú", "80.00", "Cancha-Volley", "Voley");
        registrar("Cancha Elbows", "Lima", "Perú", "180000", "Baloncesto", "Baloncesto");
        registrar("Cancha DeporGol", "Arequipa", "Perú", "90.00", "Futbol", "Fútbol");
        registrar("Cancha Campo de Marte", "Lima", "Perú", "100.00", "Cancha-Balon-mano", "Balón mano");
        registrar("Cancha TenniSport", "Lima", "Perú", "200.00", "Tenis", "Tennis");
        registrar("Cancha RedDiamond", "Arequipa", "Perú", "180.00", "Beisbol", "Beisbol");
        registrar("El Centinela", "Lima", "Perú", "190.00", "NFL", "Futbol Americano");
    }
    private void registrar(String nombre,String ciudad,String pais,String precio,String imagen,String categoria){
        if(repo.findByNombreContainingIgnoreCase(nombre).stream().anyMatch(c -> c.getNombre().equalsIgnoreCase(nombre) && c.getCiudad().equalsIgnoreCase(ciudad))) return;
        String direccion=ciudad+", "+pais;
        repo.save(new CanchaEntity(nombre,"https://res.cloudinary.com/hg1j7l69/image/upload/f_auto,q_auto,w_600/"+imagen,"Cancha deportiva para practicar "+categoria,direccion,direccion,pais,ciudad,categoria,new BigDecimal(precio),"ACTIVA"));
    }
}
