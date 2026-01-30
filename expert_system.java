import java.util.*;
public class expert_system
{
	String name;
	String sno[]={"1","2","3", "4","5"};
	String symp[]={"Headache","Dizziness","Stomach Ache","Cough","Rashes"};
	int age, sy;
	void details()
	{
	   Scanner sc = new Scanner (System.in);
	   System.out.println("Enter your name:");
	   name=sc.nextLine();
	   System.out.println("Enter your age:");
	   age=sc.nextInt();
	   System.out.println("---------------------------------------------------------------");
	   System.out.println("Select the symptoms you are facing:");
	   System.out.println("S.no"+'\t'+'\t'+"Symptoms");
	   for(int i = 0; i < symp.length; i++)
       {
            System.out.println(sno[i]+'\t'+'\t'+symp[i]);
       }
       System.out.println("Enter the S.no from above:");
       sy = sc.nextInt();
       System.out.println("---------------------------------------------------------------");
       System.out.println("Possible maybe the reason:");
	   if(sy==1)
	   {
	      System.out.println("Reasons:"+'\n'+"-Stress or lack of sleep"+'\n'+"-Dehydration"+'\n'+"-Eye strain"+'\n'+'\n'+
	      "Treatment:"+'\n'+"-Rest in a quiet, dark room"+'\n'+"-Paracetamol or ibuprofen"+'\n'+"-Adequate sleep and hydration"+'\n'+"-Stress reduction");
	   }
	   else if(sy==2)
	   {
	       System.out.println("Reasons:"+'\n'+"-Low blood pressure"+'\n'+"-Dehydration"+'\n'+"-Sudden movement"+'\n'+'\n'+
	       "Treatment:"+'\n'+"-Sit or lie down immediately"+'\n'+"-Drink water (dehydration)"+'\n'+"-Avoid sudden movements"+'\n'+"-Doctor consultation if frequent");
	   }
	   else if(sy==3)
	   {
	       System.out.println("Reasons:"+'\n'+"-Indigestion"+'\n'+"-Gas or food infection"+'\n'+"-Spicy or oily food"+'\n'+'\n'+
	       "Treatments:"+'\n'+"-Light and warm food"+'\n'+"-Antacids or digestive medicines"+'\n'+"-Hot water bag on abdomen"+'\n'+"-Avoid spicy or oily food");
	   }
	   else if(sy==4)
	   {
	       System.out.println("Reasons:"+'\n'+"-Cold or Flu"+'\n'+"-Allergy"+'\n'+"-Throat infection"+'\n'+'\n'+
	       "Treatments:"+'\n'+"-Cough syrup (dry or wet as required)"+'\n'+"-Warm fluids and steam inhalation"+'\n'+"-Avoid cold air and dust"+'\n'+"-Doctor visit if cough lasts long");
	   }
	   else if(sy==5)
	   {
	       System.out.println("Reasons:"+'\n'+"-Allergy"+'\n'+"-Skib infection"+'\n'+"-Excess sweating"+'\n'+'\n'+
	       "Treatments:"+'\n'+"-Keep skin clean and dry"+'\n'+"-Apply soothing creams (calamine)"+'\n'+"-Avoid allergens"+'\n'+"-Antihistamines if allergic");
	   }
	   else 
	   {
	       System.out.println("Invaild");
	   }
       System.out.println("*-------------------------------------------------------------------------*");
	   System.out.println("Hope you feel better soon! If symptoms don’t improve, please see a doctor. ");
	   System.out.println("*-------------------------------------------------------------------------*");
	}
    public static void main (String[] args) 
	{
	    expert_system obj= new expert_system();
	    obj.details();
	}
}