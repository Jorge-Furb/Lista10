package com.example.Lista10;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;


public class ArquivoMp3 {
	
	private TagMp3 tag = new TagMp3();
	
	
	
	public TagMp3 getTag() {
		return tag;
	}



	public ArquivoMp3(String filePath) {
		File mp3 = new File(filePath);
		try {
			if(!mp3.exists()) {
				throw new FileNotFoundException();
			}
			if(mp3.isDirectory()) {
				throw new ArgumentoNaoEhArquivoException();
			}
			byte[] mp3DataStream;
			try(FileInputStream fis = new FileInputStream(mp3)){
				 mp3DataStream=fis.readAllBytes();
			}
			if(mp3DataStream.length<=128) {
				throw new ArquivoNaoTemTagMp3("Arquivo invalido, tamanho menor que os 128 bytes esperados da tag");
			}
			byte[] mp3DataStreamTag = new byte[128];
			for(int i=0;i<128;i++) {
				mp3DataStreamTag[i] = mp3DataStream[mp3DataStream.length+i-128];
			}
			String tag = new String(mp3DataStreamTag);
			//System.out.println(tag);
	
			if(!(tag.substring(0,3).equals("TAG"))) {
				throw new ArquivoNaoTemTagMp3();
			}
			
			this.tag.setTitulo(tag.substring(3, 3+30).trim());
			this.tag.setArtista(tag.substring(33, 33+30).trim());
			this.tag.setAlbum(tag.substring(63,63+30).trim());
			try{
				this.tag.setAno(Integer.parseInt(tag.substring(93, 93+4).trim()));
			}catch(NumberFormatException e) {
				this.tag.setAno(0);
			}
			
			this.tag.setComentario(tag.substring(97,97+28).trim());
			this.tag.setNumeroFaixa(mp3DataStreamTag[126] & 0xff); 
			this.tag.setGenero(mp3DataStreamTag[127] & 0xff); //Fui testar numa musica do Megadeth e deu negativo, ai fui me tocar que byte é signed pra int(dã...)  
			                                                  //ai pra ficar bonitinho ta ai, unsigned byte *_*
			
		}catch(FileNotFoundException e) {
			System.out.println(e.getMessage());
		}catch(ArgumentoNaoEhArquivoException e) {
			System.out.println(e.getMessage());
		}catch(ArquivoNaoTemTagMp3 e) {
			System.out.println(e.getMessage());
		}
		catch(SecurityException e){
			System.out.println(e.getMessage());
		}catch(IOException e) {
			e.printStackTrace();
		}catch(NullPointerException e) {
			e.printStackTrace();
		}
		
	}
}
