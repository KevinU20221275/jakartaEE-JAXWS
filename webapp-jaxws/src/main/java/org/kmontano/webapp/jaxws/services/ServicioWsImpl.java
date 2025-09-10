package org.kmontano.webapp.jaxws.services;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import org.kmontano.webapp.jaxws.models.Curso;

import java.util.Arrays;
import java.util.List;

@WebService(endpointInterface = "org.kmontano.webapp.jaxws.services.ServicioWs")
public class ServicioWsImpl implements ServicioWs {
    private int contador;

    @Override
    @WebMethod
    public String saludar(String persona) {
        System.out.println("imprimiendo dentro del servicio web con instancia: "  +this);
        contador++;
        System.out.println("contador = " + contador);
        return "Hola que tal "  +persona;
    }

    @Override
    @WebMethod
    public List<Curso> listar() {
        return Arrays.asList(new Curso("java"), new Curso("jakartaee"), new Curso("spring"));
    }

    @Override
    @WebMethod
    public Curso crear(Curso curso) {
        System.out.println("curso guardado con exito ..."  +curso.getNombre());
        Curso nuevoCurso = new Curso();
        nuevoCurso.setNombre(curso.getNombre());
        return nuevoCurso;
    }
}
