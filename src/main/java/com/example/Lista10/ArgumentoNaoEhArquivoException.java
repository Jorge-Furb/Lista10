package com.example.Lista10;

public class ArgumentoNaoEhArquivoException extends IllegalArgumentException {
	
	public ArgumentoNaoEhArquivoException() {
		super("Não é arquivo");
	}
	public ArgumentoNaoEhArquivoException(String g) {
		super(g);
	}
}
