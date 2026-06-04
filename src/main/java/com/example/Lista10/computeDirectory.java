package com.example.Lista10;

import java.io.File;


public abstract class  computeDirectory{
	

	
	
	public static long totalSize(String path) {
		try {
			long total = 0;
			File directory = new File(path);
			
			if(!directory.exists()) {
				throw new InvalidPathException();
			}
			if(directory.isFile()) {
				System.out.println(directory.getAbsolutePath()+ " is a file of size ");
				return directory.length();
			}
			
			
			else if(directory.isDirectory()) {
				
				String dir[]=directory.list();
				
				for(String d :dir) {
					File aux = new File(path+"\\"+d);
					if(!aux.exists()) {
						throw new InvalidPathException();
					}
					if(aux.isDirectory()) {
						total+=totalSize(aux.getAbsolutePath());
					}
					else if(aux.isFile()) {
						total+=aux.length();
					}
				}
			}
			
			return total;
		}catch(SecurityException e) {
			e.printStackTrace();
			return 0;
			
		}catch(InvalidPathException e) {
			System.out.println(e.getMessage());
			return 1;
		}
		
		
	}
	
	

}
