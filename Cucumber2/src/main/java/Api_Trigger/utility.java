package Api_Trigger;
import java.io.FileWriter;
import java.io.File;
import java.io.IOException;
public class utility {
	public static File createFolder(String foldername) {
		String project_dir= System.getProperty("user_dir");
		System.out.println(project_dir);
		
		File folder= new File(project_dir+"//Api_logs//"+foldername);
		if(folder.exists()) {
		System.out.println(foldername+" exist in current project"+project_dir);
		}else {
			System.out.println(foldername+" does not exist in current project"+project_dir);
			folder.mkdirs();
			System.out.println(foldername+" exist in current project"+project_dir);	
		}
		return folder;
		}
	
	public static void createLogFile (String foldername,File filelocation,int statuscode,
			String endpoint,String responseheader,String responsebody) throws IOException {
	File newtextFile=new File(filelocation+"//"+foldername+".txt");	
		System.out.println("file created with name "+newtextFile);
		
		FileWriter datawriter= new FileWriter(newtextFile);
		datawriter.write("endpoint is :/n " + endpoint + "/n/n");
		datawriter.write("statuscode is :/n " + statuscode + "/n/n");
		datawriter.write("responsebody is :/n " + responsebody + "/n/n");
		datawriter.write("responseheader is :/n " + responseheader + "/n/n");
		
		datawriter.close();
	}
}
