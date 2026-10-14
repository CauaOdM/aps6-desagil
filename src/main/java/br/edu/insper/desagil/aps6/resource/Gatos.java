package br.edu.insper.desagil.aps6.resource;

import br.edu.insper.desagil.aps6.core.Gato;
import br.pro.hashi.sdx.dao.Dao;
import br.pro.hashi.sdx.rest.server.RestResource;
import br.pro.hashi.sdx.rest.server.annotation.Body;

import java.util.List;

public class Gatos extends RestResource {

    private final Dao<Gato> dao;

    public Gatos() {
        super("/gatos");
        dao = Dao.of(Gato.class);
    }

    public Gato get(String key) {
        Gato gato = dao.retrieve(key);

        if (gato == null) {
            throw error(404, "Gato não encontrado");
        }

        return gato;
    }

    public void post(@Body Gato gato) {
        dao.create(gato);
    }

    public void put(@Body Gato gato){
        dao.update(gato);
    }

    public void delete(String id) {
        Gato gato = dao.retrieve(id);

        if (gato == null) {
            throw error(404, "Gato não encontrado!");
        }

        dao.delete(id);
    }

    public List<Gato> get() {
        return dao.collect().retrieve();
    }
}