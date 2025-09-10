package org.kmontano.clientews;

import org.kmontano.webapp.jaxws.service.Curso;
import org.kmontano.webapp.jaxws.service.ServiceWs;
import org.kmontano.webapp.jaxws.service.ServiceWsImplService;

public class Main {
    public static void main(String[] args) {
        ServicioWs service = new ServicioWsImplService().getServicioWsImplPort();
        System.out.println("el saludo: " + service.saludar("Kevin"));

        Curso curso = new Curso("angular");
        Curso respuesta = service.crear(curso);
        System.out.println("nuevo curso: " + curso.getNombre());

        service.listar().forEach(c -> System.out.println(c.getNombre()));
    }
}
