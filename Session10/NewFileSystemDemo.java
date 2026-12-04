//This java Program illustrates use of new methods of FileSystems class
//importing URI class from java.net packages
import java.net.URI;
//impoering required file classes from java.nio package
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.nio.file.Paths;
//teleporting Map and HashMap classes from java.util package 
import java.util.HashMap;
import java.util.Map;

//Main class 
public class NewFileSystemDemo {
public static void main(String[] args) {
	try {
		Map<String, String> env = new HashMap<>();
		//In the following Line, we are trying to get path of the zip file 
		Path zipPath = Paths.get("ASample.zip");
		//creating URI from zip path received 
		URI Uri = new URI ("jar:file", zipPath.toUri().getPath(), null );
		//create a new file system from uri
		FileSystem filesystem = FileSystems.newFileSystem(Uri, env);
		//Display Message to inform user 
		System.out.println("Hurray, you have create File System successfully.");
		// Here, we check if file system is open or not, using isOpen() 
		// method 
	if (filesystem.isOpen()) 
		System.out.println("It seems File system is open");  
	else 
		System.out.println("It seems File system is closed"); 
} 
 
catch (Exception e) { 
// Print the exception with line number  
e.printStackTrace();
}
}
}
