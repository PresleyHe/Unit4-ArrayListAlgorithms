import java.util.*;
import java.io.*;
//                              UML
// FileOperator
// ___________________________
//  - myFile : File 
//  - fileReader : Scanner
// _______________________________________
//  + getStringData(filename : String)  : ArrayList<String> 

public class FileOperator
{
    private static File myFile;
    private static Scanner fileReader;
    public static ArrayList<String> getStringData(String fileName){
        ArrayList<String> list = new ArrayList<>();
        try{
            myFile = new File(fileName);
            fileReader = new Scanner(myFile);
            while(fileReader.hasNextLine()){
                list.add(fileReader.nextLine());
            }
    } catch(Exception e){
        System.out.println(e.getMessage());
        
    }
        return list;
    }
}