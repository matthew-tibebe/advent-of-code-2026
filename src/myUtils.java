import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class myUtils {
    public static List<String> loadFileToStringList(String filename){
        List<String> list = new ArrayList<String>();
        try{
            BufferedReader reader = new BufferedReader(new FileReader(filename));
            String line = reader.readLine();
            while(line!= null){
                list.add(line);
                line = reader.readLine();
            }
        } catch (FileNotFoundException e){
            System.out.printf("%s does not exist", filename);
            throw new RuntimeException(e);
        } catch (IOException e) {
            System.out.printf("%s has an IO error", filename);
            throw new RuntimeException(e);
        }
        return list;
    }

    public static List<Long> loadFileToLongList(String filename){
        List<Long> list = new ArrayList<Long>();
        try{
            BufferedReader reader = new BufferedReader(new FileReader(filename));
            String line = reader.readLine();
            while(line!= null){
                list.add(Long.valueOf(line));
                line = reader.readLine();
            }
        } catch (FileNotFoundException e){
            System.out.printf("%s does not exist\n", filename);
            throw new RuntimeException(e);
        } catch (IOException e) {
            System.out.printf("%s has an IO error\n", filename);
            throw new RuntimeException(e);
        }
        return list;
    }

    public static <T> void printList(List<T> list, boolean dbg){
        if(dbg) {
            for (int i = 0; i < list.size(); i++) {
                System.out.print(list.get(i).toString() + " ");
            }
            System.out.println();
        }
    }

    public static <T,U> void printHashmap(HashMap<T,U> map, boolean dbg){
        if(dbg) {
            for (T key : map.keySet()) {
                System.out.println(key.toString() + ": " + map.get(key).toString());
            }
        }
    }
}
