package ec.edu.uce.practica6.alquiler.infrastracture.interceptor;

import ec.edu.uce.practica6.alquiler.domain.model.Auditoria;
import ec.edu.uce.practica6.alquiler.domain.repository.AuditoriaRepository;
import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor
@MedirTiempo
@Priority(Interceptor.Priority.APPLICATION)
public class MedirTiempoInterceptor {
    @Inject
    private AuditoriaRepository auditoriaRepository;

    @AroundInvoke
    public Object interceptor(InvocationContext context) throws Exception{
        Long inicio = System.currentTimeMillis();
        Object resultado = context.proceed();
        Long fin = System.currentTimeMillis();
        System.out.println("Tiempo de Ejecucion del metodo "+ context.getMethod().getName()+(fin - inicio)+" ms");
        Auditoria auditoria = new Auditoria();
        auditoria.setNombreMetodo(context.getMethod().getName());
        auditoria.setTiempoEjecucion(fin-inicio);
        this.auditoriaRepository.create(auditoria);
        return resultado;

    }
}
