package com.example.Lista10;

public class FileNotFoundException extends IllegalArgumentException {
	public FileNotFoundException() {
		System.out.println("Arquivo nao encontrado");;
	}
	public FileNotFoundException(String g) {
		super(g);
	}
}
