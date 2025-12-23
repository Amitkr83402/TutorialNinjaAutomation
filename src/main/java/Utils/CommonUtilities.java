package Utils;

import java.util.Date;

public class CommonUtilities {
	public static String generateBrandNewEmail(){
		 Date date = new Date();
		 String dateString = date.toString();
		 String dateWithoutSpace = dateString.replaceAll(" ","");
		 String dateWithoutSpaceandColons = dateWithoutSpace.replaceAll(":","");
		 String brandNewEmail= dateWithoutSpaceandColons+"@gmail.com";
		 return brandNewEmail;
	}
}
