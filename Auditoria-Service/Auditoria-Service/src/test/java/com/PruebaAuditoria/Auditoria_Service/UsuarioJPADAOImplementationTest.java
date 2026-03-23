//package com.PruebaAuditoria.Auditoria_Service;
//
//import com.PruebaAuditoria.Auditoria_Service.DAO.UsuarioJPADAOImplementation;
//import com.PruebaAuditoria.Auditoria_Service.JPA.EventoAuditoriaJPA;
//import com.PruebaAuditoria.Auditoria_Service.JPA.Result;
//import com.PruebaAuditoria.Auditoria_Service.JPA.RolJPA;
//import com.PruebaAuditoria.Auditoria_Service.JPA.UsuarioJPA;
//import jakarta.persistence.EntityManager;
//import jakarta.persistence.TypedQuery;
//import java.util.List;
//import org.junit.jupiter.api.Assertions;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import static org.mockito.Mockito.mock;
//import static org.mockito.Mockito.verify;
//import static org.mockito.Mockito.when;
//import org.mockito.junit.jupiter.MockitoExtension;
//
//@ExtendWith(MockitoExtension.class)
//public class UsuarioJPADAOImplementationTest {
//
//    @InjectMocks
//    private UsuarioJPADAOImplementation usuarioJPADAOImplementation;
//
//    @Mock
//    private EntityManager entityManager;
//
//    @Test
//    public void getall() {
//        TypedQuery<UsuarioJPA> querymock = mock(TypedQuery.class);
//        List<UsuarioJPA> usuarios = List.of(new UsuarioJPA(), new UsuarioJPA());
//        when(entityManager.createQuery("FROM UsuarioJPA WHERE IsActive = 1", UsuarioJPA.class))
//                .thenReturn(querymock);
//        when(querymock.getResultList()).thenReturn(usuarios);
//
//        Result result = usuarioJPADAOImplementation.GetAll();
//        Assertions.assertTrue(result.correct);
//        Assertions.assertNotNull(result.objects);
//        Assertions.assertEquals(2, result.objects.size());
//    }
//
//    @Test
//    public void addUsuario() {
//
//        UsuarioJPA usuario = new UsuarioJPA();
//        usuario.setIdUsuario(1);
//        usuario.setNombre("Erick");
//        usuario.setApellidoPaterno("Perez");
//        usuario.setApellidoMaterno("Lopez");
//        usuario.setCorreo("lopezperez@gmail.com");
//        usuario.setPassword("Pandicornio10:v/");
//        RolJPA rol = new RolJPA();
//
//        when(entityManager.getReference(RolJPA.class, 2)).thenReturn(rol);
//
//        Result result = usuarioJPADAOImplementation.AddUsuario(usuario);
//
//        verify(entityManager).persist(usuario);
//        verify(entityManager).flush();
//
//        Assertions.assertTrue(result.correct);
//        Assertions.assertNotNull(result.object);
//        Assertions.assertEquals(1, usuario.getIsActive());
//    }
//
//    @Test
//    public void update() {
//
//        UsuarioJPA existente = new UsuarioJPA();
//        existente.setIdUsuario(1);
//
//        UsuarioJPA nuevo = new UsuarioJPA();
//        nuevo.setIdUsuario(1);
//        nuevo.setNombre("Juan");
//
//        when(entityManager.find(UsuarioJPA.class, 1)).thenReturn(existente);
//
//        Result result = usuarioJPADAOImplementation.Update(nuevo);
//
//        verify(entityManager).merge(existente);
//        verify(entityManager).flush();
//
//        Assertions.assertTrue(result.correct);
//    }
//
//    @Test
//    public void softDeleteUsuario() {
//
//        UsuarioJPA usuario = new UsuarioJPA();
//        usuario.setIsActive(1);
//
//        when(entityManager.find(UsuarioJPA.class, 1)).thenReturn(usuario);
//
//        Result result = usuarioJPADAOImplementation.SoftDeleteUsuario(1);
//
//        verify(entityManager).merge(usuario);
//        verify(entityManager).flush();
//
//        Assertions.assertTrue(result.correct);
//        Assertions.assertEquals(0, usuario.getIsActive());
//    }
//
//    @Test
//    public void getAuditoria() {
//
//        TypedQuery<EventoAuditoriaJPA> queryMock = mock(TypedQuery.class);
//        List<EventoAuditoriaJPA> eventos = List.of(new EventoAuditoriaJPA());
//
//        when(entityManager.createQuery(
//                "FROM EventoAuditoriaJPA", EventoAuditoriaJPA.class))
//                .thenReturn(queryMock);
//
//        when(queryMock.getResultList()).thenReturn(eventos);
//
//        Result result = usuarioJPADAOImplementation.GetAuditoria();
//
//        Assertions.assertTrue(result.correct);
//        Assertions.assertEquals(1, result.objects.size());
//    }
//
//}
