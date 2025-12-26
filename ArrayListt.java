import java.util.ArrayList;
import java.util.Collections;
public class ArrayListt {
    public static int monotonic(ArrayList<Integer> list,int key){
        int result[] = new int[1000];

        for(int i=0;i<list.size()-1;i++){
            if(list.get(i) == key){
                result[(list.get(i+1))]++;
            }
        }

        int max = Integer.MIN_VALUE;
        int ans = -1;
        for(int i=0;i<1000;i++){
            if(result[i] > max){
                max = result[i];
                ans =  i;
            }
        }
        return ans;

    }
    public static ArrayList<Integer> findLonely(ArrayList<Integer> list) {
    Collections.sort(list);
    ArrayList<Integer> result = new ArrayList<>();
    
    for (int i = 0; i < list.size(); i++) {
        // check if same as next or next = current+1
        if (i < list.size() - 1 && (list.get(i) + 1 == list.get(i + 1) || list.get(i).equals(list.get(i + 1)))) {
            continue;
        }
        
        // check if same as prev or prev = current-1
        if (i > 0 && (list.get(i - 1) + 1 == list.get(i) || list.get(i - 1).equals(list.get(i)))) {
            continue;
        }
        
        // if passed both checks, it's lonely
        result.add(list.get(i));
    }
    return result;
}

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(6);
        list.add(5);
        list.add(8);
        System.out.println(findLonely(list));
    }
}
