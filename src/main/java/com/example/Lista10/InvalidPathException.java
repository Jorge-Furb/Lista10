package com.example.Lista10;

public class InvalidPathException extends RuntimeException {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public InvalidPathException() {
		super("Erro, diretorio nao existe");
	}
}
