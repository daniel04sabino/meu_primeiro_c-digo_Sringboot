package br.com.daniel.primeiro_projeto.Exceptions;

public class EmailJaExisteException extends RuntimeException {
	private static final long serialVersionUID = 1L;
	public EmailJaExisteException(String msg) {
		super(msg);
	}

}
