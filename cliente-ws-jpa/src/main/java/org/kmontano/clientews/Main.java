package org.kmontano.clientews;

import org.kmontano.webapp.jaxws.service.Curso;
import org.kmontano.webapp.jaxws.service.CursoServiceWs;
import org.kmontano.webapp.jaxws.service.CursoServiceWsImplService;

public class Main {
    public static void main(String[] args) {
        CursoServicioWs service = new CursoServicioWsImplService().getCursoServicioWsImplPort();

        Curso curso = new Curso("");
        curso.setNombre("react");
        curso.setDescripcion("curso de react");
        curso.setDuracion(500);
        curso.setInstructor("Kevin");

        Curso respuesta = service.guardar(curso);
        System.out.println("nuevo curso: " + curso.getId() + ", " + curso.getNombre());

        service.listar().forEach(c -> System.out.println(c.getNombre()));
    }
}
