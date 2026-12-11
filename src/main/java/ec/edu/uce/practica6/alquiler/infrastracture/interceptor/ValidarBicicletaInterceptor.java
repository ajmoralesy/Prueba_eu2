package ec.edu.uce.practica6.alquiler.infrastracture.interceptor;

import ec.edu.uce.practica6.alquiler.domain.model.Bicicleta;
import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor
@ValidarBicicleta
@Priority(Interceptor.Priority.APPLICATION)
public class ValidarBicicletaInterceptor {

    @AroundInvoke
    public Object validar(InvocationContext context) throws Exception {

        Bicicleta bicicleta = (Bicicleta) context.getParameters()[0];

        if (bicicleta.getCodigo() == null || bicicleta.getCodigo().isBlank()) {
            throw new IllegalArgumentException("El codigo no puede estar vacio");
        }

        if (bicicleta.getModelo() == null || bicicleta.getModelo().isBlank()) {
            throw new IllegalArgumentException("El modelo no puede estar vacio");
        }

        if (bicicleta.getTarifa() == null || bicicleta.getTarifa() <= 0) {
            throw new IllegalArgumentException("La tarifa debe ser mayor a cero");
        }

        return context.proceed();
    }
}