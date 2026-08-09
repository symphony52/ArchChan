public class CommandHandler {
  private class handle (String command) { 
    switch (command) {
     case "1 - Search":
          searchPackage();
         break;
     case "2 - CheckUpdate":
         checkUpdate();
         break;
     case "3 - ShowInstalledPackages":
         showInstalledPackages();
         break; 
     case "4 - FindUnusedPackages":
         findUnusedPackages();
         break; 
    case "5 - CleanCache":
         cleanCache();
         break;  
    case "6 - PackageInfo":
         showPackageInfo();
         break;  
        
     default:
         System.out.println("Invalid command");
 } 
   
  }
}
