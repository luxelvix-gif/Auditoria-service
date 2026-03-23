package com.PruebaAuditoria.Auditoria_Service.DAO;

import com.PruebaAuditoria.Auditoria_Service.JPA.EventoAuditoriaJPA;
import com.PruebaAuditoria.Auditoria_Service.JPA.Result;
import com.PruebaAuditoria.Auditoria_Service.JPA.RolJPA;
import com.PruebaAuditoria.Auditoria_Service.JPA.UsuarioJPA;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class UsuarioJPADAOImplementation implements IUsuario {

    @Autowired
    private EntityManager entityManager;

    @Override
    public Result GetAll() {
        Result result = new Result();
        try {
            TypedQuery<UsuarioJPA> queryUsuario
                    = entityManager.createQuery(
                            "FROM UsuarioJPA u ORDER BY u.IsActive DESC ",
                            UsuarioJPA.class
                    );

            List<UsuarioJPA> usuarios = queryUsuario.getResultList();
            result.objects = (List<Object>) (List<?>) usuarios;
            result.correct = true;

        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        return result;
    }

    @Override
    @Transactional
    public Result AddUsuario(UsuarioJPA usuarioJPA) {
        Result result = new Result();
        try {
            usuarioJPA.setIsActive(1);
            RolJPA rol = entityManager.getReference(RolJPA.class, 2);
            usuarioJPA.setRoljpa(rol);
            entityManager.persist(usuarioJPA);
            entityManager.flush();
            result.correct = true;
            result.object = usuarioJPA;
        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        return result;
    }

    @Override
    @Transactional
    public Result Update(UsuarioJPA usuarioJPA) {
        Result result = new Result();
        try {
            UsuarioJPA nuevoUsuario = entityManager.find(UsuarioJPA.class, usuarioJPA.getIdUsuario());
            if (nuevoUsuario == null) {
                result.correct = false;
                result.errorMessage = "Usuario no encontrado";
                return result;
            }
            nuevoUsuario.setNombre(usuarioJPA.getNombre());
            nuevoUsuario.setApellidoPaterno(usuarioJPA.getApellidoPaterno());
            nuevoUsuario.setApellidoMaterno(usuarioJPA.getApellidoMaterno());
            nuevoUsuario.setCorreo(usuarioJPA.getCorreo());
            entityManager.merge(nuevoUsuario);
            entityManager.flush();
            result.correct = true;
        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.Status = 500;
        }
        return result;
    }

    @Override
    @Transactional
    public Result SoftDeleteUsuario(int idUsuario) {
        Result result = new Result();
        try {
            UsuarioJPA usuarioJPA = entityManager.find(UsuarioJPA.class, idUsuario);
            if (usuarioJPA == null) {
                result.correct = false;
                result.errorMessage = "Usuario no encontrado";
                return result;
            }
            if (usuarioJPA.getIsActive() == 1) {
                usuarioJPA.setIsActive(0);
            } else {
                usuarioJPA.setIsActive(1);
            }
            entityManager.merge(usuarioJPA);
            entityManager.flush();

            result.correct = true;
            result.object = usuarioJPA;

        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        return result;
    }

    @Override
    public Result GetAuditoria() {
        Result result = new Result();
        try {
            TypedQuery<EventoAuditoriaJPA> eventoAuditoria = entityManager.createQuery("FROM EventoAuditoriaJPA ORDER BY IdAuditoria", EventoAuditoriaJPA.class);
            List<EventoAuditoriaJPA> auditoria = eventoAuditoria.getResultList();
            result.objects = (List<Object>) (List<?>) auditoria;
            result.correct = true;
        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        return result;
    }

}
