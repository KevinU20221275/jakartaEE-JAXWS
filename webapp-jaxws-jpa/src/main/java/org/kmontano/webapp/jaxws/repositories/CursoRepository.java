package org.kmontano.webapp.jaxws.repositories;

import org.kmontano.webapp.jaxws.models.Curso;

import java.util.List;

public interface CursoRepository {
    List<Curso> listar();
    Curso guardar(Curso curso);
}
