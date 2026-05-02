import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
public class CoverLetterTemplate {

	public static void main(String[] args) throws IOException {
		
		String currentDate = makeDate();
		Scanner scanner = new Scanner(System.in);
		
		//while(!successMain) {
			String filePathFormat = "";
			Boolean success1 = false;
			while(!success1) {
		        System.out.print("Enter file for format: ");
		        filePathFormat = scanner.nextLine();
		        
		        Path pathFormat = Paths.get(filePathFormat);
		        if (Files.exists(pathFormat)) {
		            System.out.println("File exists!");
		            success1 = true;
		        } else {
		            System.out.println("File not found.");
		        }
			}
			Boolean success2 = false;
			String filePathParams = "";
			while(!success2) {
		        System.out.print("Enter file for params: ");
		        filePathParams = scanner.nextLine();
		        Path pathParams = Paths.get(filePathParams);
		        
		        if (Files.exists(pathParams)) {
		            System.out.println("File exists!");
		            success2 = true;
		        } else {
		            System.out.println("File not found.");
		        }
			}
	        System.out.println("Attempting cover letter creation...");
	
	        String[][] params = new String[50][2];
	        int count = 0;
	        
	        //Review this stuff below
	        BufferedReader pathReader = new BufferedReader(new FileReader(filePathParams));
	        String line;

	        while ((line = pathReader.readLine()) != null && count < 50) {
	        	String[] parts = line.split(",", 2);
	            //System.out.println(Arrays.toString(parts));
	            if (parts.length == 2) {
	                params[count][0] = parts[0].trim();
	                params[count][1] = parts[1].trim();
	                count++;
	            }
	    
	        }
	        
	        //System.out.println(Arrays.deepToString(params));
	        pathReader.close();
	        
	        pathReader = new BufferedReader(new FileReader(filePathFormat));
	        System.out.println();
	        System.out.println();
	        System.out.println();
	        
	        boolean firstNull = false;
	        while (!firstNull) {
	        	for (String item[] : params) {
	        		if(item[0] == null && firstNull == false) {
	        			item[0] = "Date";
	        			item[1] = currentDate;
	        			firstNull = true;
	        		}
	        	}
	        }
	        while ((line = pathReader.readLine()) != null) {
	        	String fullLine = line;
	        	for (String item[] : params) {
	        		//System.out.println(item[0]);
	        		if(item[0] != null)
	        		{
	        		String brackItem = "{" + item[0] + "}";
	        		//System.out.println("fullLine is " + fullLine);
	        		//System.out.println("brackItem is " + brackItem);
	        		//System.out.println("item[1] is " + item[1]);
	        		//if(fullLine.contains(brackItem)) {
	        		//	System.out.println(brackItem + " found.");
	        		//}
	        		fullLine = fullLine.replace(brackItem, item[1]);
	        		
	        		}
	        	}
	            System.out.println(fullLine);
	        }
	        pathReader.close();
		//}
		scanner.close();
	}

	public static String makeDate() {
		String month = "";
		String ending = "";
		LocalDate today = LocalDate.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		String formattedString = today.format(formatter); // Result: "22-04-2024"
		List<String> dateList = Arrays.asList(formattedString.split("-"));
		List<Integer> integerList = new ArrayList<>();
		
		
		
		for (String s : dateList) {
		    integerList.add(Integer.parseInt(s));
		}
		
		
		if(integerList.get(1) == 1) {
			month = "January";
		}
		else if(integerList.get(1) == 2) {
			month = "February";
		}
		else if(integerList.get(1) == 3) {
			month = "March";
		}
		else if(integerList.get(1) == 4) {
			month = "April";
		}
		else if(integerList.get(1) == 5) {
			month = "May";
		}
		else if(integerList.get(1) == 6) {
			month = "June";
		}
		else if(integerList.get(1) == 7) {
			month = "July";
		}
		else if(integerList.get(1) == 8) {
			month = "August";
		}
		else if(integerList.get(1) == 9) {
			month = "September";
		}
		else if(integerList.get(1) == 10) {
			month = "October";
		}
		else if(integerList.get(1) == 11) {
			month = "November";
		}
		else if(integerList.get(1) == 12) {
			month = "December";
		}
		
		//integerList.set(0, 3);
		int numTrunc = integerList.get(0)%10;
		if(numTrunc == 1 && (integerList.get(0) > 20 || integerList.get(0) < 10)) {
			ending = "st";
		}
		else if(numTrunc == 2 && (integerList.get(0) > 20 || integerList.get(0) < 10)) {
			ending = "nd";
		}
		else if(numTrunc == 3 && (integerList.get(0) > 20 || integerList.get(0) < 10)) {
			ending = "rd";
		}
		else {
			ending = "th";
		}
		
		String finalDate = month + " " + integerList.get(0) + ending + ", " + integerList.get(2);
		//System.out.println(finalDate);
		return finalDate;
	
	}
	
}
