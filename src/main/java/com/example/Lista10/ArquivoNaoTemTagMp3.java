package com.example.Lista10;

public class ArquivoNaoTemTagMp3 extends IllegalArgumentException{
	
	public ArquivoNaoTemTagMp3() {
		super("Arquivo não tem tag mp3");
	}
	public ArquivoNaoTemTagMp3(String g) {
		super(g);
	}
	
}
