package br.com.daniel.primeiro_projeto.Handler;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import br.com.daniel.primeiro_projeto.Exceptions.EmailJaExisteException;
import br.com.daniel.primeiro_projeto.Exceptions.NaoEncontradoException;

@ControllerAdvice
public class ExceptionHandlers {
	   @ResponseStatus(HttpStatus.NOT_FOUND)
	   @ResponseBody
	   @ExceptionHandler(NaoEncontradoException.class)
	   public String usuarioNaoEncontrado(Exception ex) {
	       return ex.getMessage();

}
	   @ResponseStatus(HttpStatus.CONFLICT)
	   @ResponseBody
	   @ExceptionHandler(EmailJaExisteException.class)
	   public String emailJaExiste(EmailJaExisteException ex) {
		   return ex.getMessage();
	   }
	   
	   @ResponseStatus(HttpStatus.NOT_FOUND)
	   @ResponseBody
	   @ExceptionHandler(Exception.class)
	   public String excecaoGeral(Exception ex) {
		   return ex.getMessage();
	   }
}
