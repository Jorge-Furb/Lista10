package com.example.Lista10;

import java.io.File;
import java.io.IOException;

/**
 * Hello world!
 *
 */
public class App  
{
    public static void main( String[] args )
    {	//Q1
        String diretorio = ".\\";
        File n = new File(diretorio);
        System.out.println(n.getAbsolutePath());
        System.out.println(computeDirectory.totalSize(diretorio));
        //Q2
        ArquivoMp3 teste = new ArquivoMp3(diretorio);
        System.out.println(teste.getTag().toString());
    }
}
