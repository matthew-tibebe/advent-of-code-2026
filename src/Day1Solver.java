import java.util.ArrayList;
import java.util.HashMap;

public class Day1Solver {
    String inputFile;
    boolean debug;
    public Day1Solver (String filename){
        inputFile = filename;
        debug = filename.contains("test");
    }

    public String solve(){
        ArrayList<Long> idList = (ArrayList<Long>) myUtils.loadFileToLongList(inputFile);
        HashMap<Long, Integer> idCounter = new HashMap<>();
        ArrayList<Long> sortedIds = new ArrayList<>();
        for (long id : idList) { //load each id into a hashmap that counts the number of times each id shows up
            if (idCounter.containsKey(id)) {
                idCounter.put(id, idCounter.get(id) + 1);
            } else {
                idCounter.put(id, 1);
            }
        }
        myUtils.printHashmap(idCounter, debug);
        for(long id: idCounter.keySet()){
            if(sortedIds.size() < 1){
                sortedIds.add(id);
            } else {
                int index = sortedIds.size();
                for(long sortedId: sortedIds){
                    if(idCounter.get(id) >= idCounter.get(sortedId)){
                        index = sortedIds.indexOf(sortedId);
                        break;
                    }
                }
                sortedIds.add(index,id);
                myUtils.printList(sortedIds, debug);
            }
        }
        myUtils.printList(sortedIds, debug);
        long res = 1;
        long res2 = 1;
        for(int i = 0; i < 3; i++){
            res *= sortedIds.get(i);
            res2*= sortedIds.get(sortedIds.size()-i-1);
        }
        return String.valueOf(res) + " and " + String.valueOf(res2);
    }
}
