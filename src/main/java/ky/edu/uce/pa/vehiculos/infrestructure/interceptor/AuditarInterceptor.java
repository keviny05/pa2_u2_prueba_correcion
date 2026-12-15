package ky.edu.uce.pa.vehiculos.infrestructure.interceptor;

import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;
import ky.edu.uce.pa.vehiculos.domain.model.Auditoria;
import ky.edu.uce.pa.vehiculos.domain.repository.AuditoriaRepository;

@Interceptor
@Auditar
public class AuditarInterceptor {

    @Inject
    private AuditoriaRepository auditoriaRepository;

    @AroundInvoke
    public Object auditar(InvocationContext context) throws Exception {

        String nombreMetodo = context.getMethod().getName();
        Long tiempoInicio = System.currentTimeMillis();

        Object result = context.proceed();

        Long tiempoFin = System.currentTimeMillis();
        Long tiempoEjecucion = tiempoFin - tiempoInicio;

        Auditoria auditoria = new Auditoria();
        auditoria.setNombreMetodo(nombreMetodo);
        auditoria.setDuracionEjecucion(tiempoEjecucion);
        auditoria.setFechaEjecucion(java.time.LocalDate.now());

        auditoriaRepository.crear(auditoria);

        return result;
    }

}
