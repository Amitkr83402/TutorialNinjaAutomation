package Experiment;

import java.util.Date;

public class NewEmailGenerate {

	public static void main(String[] args) {
		System.out.println(generateBrandNewEmail());
	}
 public static String generateBrandNewEmail(){
	 Date date = new Date();
	 String dateString = date.toString();
	 String dateWithoutSpace = dateString.replaceAll(" ","");
	 String dateWithoutSpaceandColons = dateWithoutSpace.replaceAll(":","");
	 String brandNewEmail= dateWithoutSpaceandColons+"@gmail.com";
	 return brandNewEmail;
 }
}
