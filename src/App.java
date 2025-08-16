


import java.io.File;
import java.io.FilenameFilter;



public class App {
    public static void main(String[] args) throws Exception {
        String directoryPath = "/Users/tianyuxu/Desktop";
        File directory = new File(directoryPath);
        File[] files = directory.listFiles();

        if (files != null) {
            for (File file : files) {
                if (file.isFile()) {
                    System.out.println("File: " + file.getName());
                } else if (file.isDirectory()) {
                    System.out.println("Directory: " + file.getName());
                }
            }
        }
    


        FilenameFilter filter = new FilenameFilter() {
            @Override
            public boolean accept(File dir, String name) {
                return name.contains("r");
            }
        };


        String[] files_names = directory.list(filter);
        if (files_names != null) {
            for (String fileName : files_names) {
                System.out.println("Found .txt file: " + fileName);
            }


        }


        System.out.println("Hello, World!");
    }
}

