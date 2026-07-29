package application;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Program {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter with Path: ");
		String path = sc.nextLine();
		
		Map<String , Integer>votos = new LinkedHashMap<>();
		
		try(BufferedReader br = new BufferedReader(new FileReader(path))){
			
			String line = br.readLine();
			
			while(line != null) {
				String[] fields = line.split(",");
				String candidateName = fields[0];
				int number = Integer.parseInt(fields[1]);
				
				if (votos.containsKey(candidateName)) {
				    int votesSoFar = votos.get(candidateName);
				    votos.put(candidateName, votesSoFar + number);
				}
				else {
				    votos.put(candidateName, number);
				}
				
				line = br.readLine();
			}
			for (Map.Entry<String, Integer> entry : votos.entrySet()) {
			    System.out.println(entry.getKey() + ": " + entry.getValue());
			}
			
			
		}
		catch(IOException e){
			System.out.println("Error: "+e.getMessage());
		}
		sc.close();
	}
}
