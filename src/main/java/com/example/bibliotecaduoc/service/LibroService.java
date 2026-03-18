package com.example.bibliotecaduoc.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.bibliotecaduoc.model.Libro;
import com.example.bibliotecaduoc.repository.LibroRespository;

@Service
public class LibroService {
    
    @Autowired
    private LibroRespository libroRespository;

    public List<Libro> getLibros(){
        return libroRespository.obteneLibros();
    }

    public Libro saveLibro(Libro libro){
        return libroRespository.guardar(libro);
    }

    public Libro getLibroiD(int id){
        return libroRespository.buscarPorId(id);
    }

    public Libro updateLibro(Libro libro){
        return libroRespository.actualizar(libro);
    }

    public String deleteLibro(int id){
        libroRespository.eliminar(id);
        return "libro eliminado";
    }
}
