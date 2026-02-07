package Projects;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

class InvalidOTPException extends Exception{
	InvalidOTPException(String msg){
		super(msg);
	}
}
class Features{
	Scanner sc=new Scanner(System.in);
	int weight;
	int dc;
	public void setWeight(int weight){
		this.weight = weight;
	}
	public void Display(){
		if(this.weight <= 500){
			System.out.println("Delivery charges on your parcel is 150"); 
		}
		else if(this.weight <= 1000){
			System.out.println("Delivery charges on your parcel is 100");
		}
		else if(this.weight <= 5000){
			 System.out.println("Delivery charges on your parcel is 50");
		}
		else {
			System.out.println("Delivery charges on your parcel is 0");
			System.out.println("You Acquired Free Delivery 😁😁");
		}
	}
	public static void History() {
		FileReader fr=null;
		int ch;
		try {
			fr=new FileReader("d:\\sample_J\\Status2.txt");
			System.out.println("-------FILE CONTENTS-------");
			while((ch=fr.read())!=-1)
				System.out.print((char)ch);
			System.out.println(" ");
		}
		catch(IOException e) {
			System.out.println("Error: ");
			e.printStackTrace();
		}
		finally {
			System.out.println("File contents read successfully!!!!");
		}
	}
	public static void DeliveryCharges() {
		Scanner sc=new Scanner(System.in);
		System.out.println("\n\n-------DELIVERY CHARGES-------");
		System.out.print("Enter weight of the parcel in grams: ");
		int weight = sc.nextInt();
		Features c1 = new Features();
		c1.setWeight(weight);
		c1.Display();
	}
	public static void Review() {
		Scanner sc=new Scanner(System.in);
		System.out.println("\n\n-------CUSTOMER REVIEW-------");
		System.out.print("Enter your rating out of 5 stars: ");
		double rating = sc.nextDouble();
		System.out.println("Rating : "+rating);
		System.out.println("Enter feedback: ");
		String s=sc.nextLine();
		sc.nextLine();
		System.out.println("Your Review is Uploaded!! \nThanks for the FeedBack😊");
	}
}
class Parcel extends Features{
	private String Parceltype;
	private int quantity;
	Parcel(String type, int quantity){
		this.Parceltype = type;
		this.quantity = quantity;
	}
	public void Display(){
		System.out.println("Description of the parcel: "+this.Parceltype);
		System.out.println("Quantity of the parcel: "+this.quantity);
	}
}
class Tracking extends Features{
	public static void trackingID(){
		Scanner sc=new Scanner(System.in);
		FileWriter fw = null;
		try{
			fw = new FileWriter("d:\\sample_J\\Status2.txt", true);
			System.out.println("Number of parcels you want to order: ");
			int total = sc.nextInt();
			double mrp;		
			for(int i=0; i < total; i++){
				System.out.println("Enter parcel "+(i+1)+" information");
				System.out.println("Enter parcel description");
				String S = sc.nextLine();
				sc.nextLine();
				System.out.println("Enter quantity: ");
				int quantity = sc.nextInt();
				System.out.println("Enter parcel MRP");
				mrp = sc.nextDouble();
				Parcel p = new Parcel(S, quantity);
				Random r = new Random();
				String trackId = "TRACKId_"+(r.nextInt(9000)+1000);
				System.out.println("Tracking ID is: "+trackId);
				System.out.println(" ");
				fw.write("\n\nDescription: "+S+" \n");
				fw.write("Quantity: "+quantity+" \n");
				fw.write("MRP: "+mrp+" \n");
				fw.write("Tracking ID: "+trackId+" \n");				
			}
		}
		catch(IOException e){
			e.printStackTrace();
		}
		finally{
			try{
				if(fw != null){
					fw.close();
				}
			}
			catch(IOException e){
				System.out.println("Error "+e.getMessage());
			}
		}
	}
}
class Delivery extends Features {
	public static void Status(int otp)throws InvalidOTPException{
		boolean delivery=false;
		if(otp >= 1000 && otp <= 9999) {
			if(delivery = true) {
				
				System.out.println("📱Status: ");
				System.out.println("Transit  ✅");
				System.out.println("Reached destination ✅");
				System.out.println("Out for delivery ✅");
				System.out.println("Shipping ✅");
				System.out.println("Delivering ✅");
				System.out.println("Congrats!!!!!🥳 Your parcel has been delivered to your doorstep 🏠");
			}
		}
		else {
			throw new InvalidOTPException("Invalid OTP \nEnter only 4-Digit OTP \nDelivery not possible!!!😟");
		}
	}
	public static void Delivery_Status() {
		Scanner sc=new Scanner(System.in);
		FileReader fr=null;
		int ch;
		try {
			fr=new FileReader("d:\\sample_J\\Status.txt");
			System.out.println("-------FILE CONTENTS-------");
			while((ch=fr.read())!=-1)
				System.out.print((char)ch);
			System.out.println(" ");
			try {
				System.out.println("Enter OTP for delivery verification : ");
				int otp=sc.nextInt();
				Status(otp);
			}
			catch(InvalidOTPException e) {
				System.out.println("Error: "+e.getMessage());
			}
		}
		catch(IOException e) {
			System.out.println("Error: ");
			e.printStackTrace();
		}
}
}
public class HackathonStatus {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);	
		Features c1 = new Features();
		Delivery c2=new Delivery();
		Tracking c3=new Tracking();
		int choice;
		System.out.println("========================================================");
	     System.out.println("         WELCOME TO COURIER & PARCEL TRACKING SYSTEM          ");
	     System.out.println("========================================================");
	     do {
	         System.out.println();
	         System.out.println("====================================================");
	         System.out.println("                     MAIN MENU                      ");
	         System.out.println("====================================================");
	         System.out.println("   (1) Book Parcels");
	         System.out.println("   (2) Delivery Status");
	         System.out.println("   (3) Parcel History");
	         System.out.println("   (4) Delivery Charges");
	         System.out.println("   (5) Review ");
	         System.out.println("   (6) Exit Program");
	         System.out.println("----------------------------------------------------");
	         System.out.print("Enter your choice ➤  ");
	         choice = sc.nextInt();
	         switch (choice) {
	         case 1 :
	        	 c3.trackingID();
	        	 break;
             case 2 :
            	 c2.Delivery_Status();
            	 break;
             case 3 :
            	 c1.History();
            	 break;
             case 4 :
            	 c1.DeliveryCharges();
            	 break;
             case 5 :
            	 c1.Review();
            	 break;
             case 6 :
            	 System.out.println("Exiting... Goodbye!!!👋");
            	 break;
             default :
            	 System.out.println("Invalid choice!");
	         }
	     }
	     while(choice != 6);
	     sc.close();
	}
}

