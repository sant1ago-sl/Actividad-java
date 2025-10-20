package hospitalaria.excepciones;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;
import hospitalaria.errors.EspecialidadError;

@ControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(EspecialidadError.class)
    public ModelAndView handleEspecialidadError(EspecialidadError e){
        ModelAndView model = new ModelAndView("error");
        model.addObject("titulo", "Recurso no encontrado");
        model.addObject("mensaje", e.getMessage());
        model.addObject("codigo", 404);
        return model;
    }
    
    @ExceptionHandler(RuntimeException.class)
    public ModelAndView handleRuntimeException(RuntimeException e){
        ModelAndView model = new ModelAndView("error");
        model.addObject("titulo", "Error del Sistema");
        model.addObject("mensaje", e.getMessage());
        model.addObject("codigo", 500);
        return model;
    }
    
    @ExceptionHandler(Exception.class)
    public ModelAndView handleGenericException(Exception e){
        ModelAndView model = new ModelAndView("error");
        model.addObject("titulo", "Error Inesperado");
        model.addObject("mensaje", "Ha ocurrido un error inesperado. Por favor, inténtalo de nuevo.");
        model.addObject("codigo", 500);
        return model;
    }
}
