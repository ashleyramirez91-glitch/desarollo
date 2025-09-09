package mx.desarrollo.delegate;

import mx.desarrollo.entity.Alumno;
import mx.avanti.desarollo.integration.ServiceLocator;

public class DelegateAlumno {
    public void saveAlumno(Alumno alumno){
        ServiceLocator.getInstanceAlumnoDAO().save(alumno);
    }

}