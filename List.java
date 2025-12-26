import java.util.ArrayList;

public class List {
    // public static int storeWater(ArrayList<Integer> height){
    //     int maxWater = 0;
    //     for(int i=0;i<height.size();i++){
    //         for(int j=0;j<height.size();j++){
    //             int ht = Math.min(height.get(i),height.get(j));
    //             int width = j-i;
    //             int currWater = ht * width;
    //             maxWater = Math.max(maxWater,currWater);
    //         }
    //     }
    //     return maxWater;
    // }

    // Two pointer approach
    public static int storeWater(ArrayList<Integer> height){
        int maxWater = 0;
        int lp = 0;
        int rp = height.size()-1;
        while(lp < rp){
            int ht = Math.min(height.get(lp),height.get(rp));
            int width = rp - lp;
            int currWater = ht * width;
            maxWater = Math.max(maxWater,currWater);

            if(height.get(lp) < height.get(rp)){
                lp++;
            }
            else{
                rp--;
            }
        }
        return maxWater;
    }
    // public static boolean Pair(ArrayList<Integer>list,int target){
    //     for(int i=0;i<list.size();i++){
    //         for(int j=0;i<list.size();j++){
    //             if(list.get(i) + list.get(j) == target){
    //                 return true;
    //             }
    //         }
    //     }
    //     return false;
    // }

    public static boolean Pair(ArrayList<Integer>list,int target){
        int lp = 0;
        int rp = list.size()-1;
        while(lp != rp){
            if(list.get(lp) + list.get(rp) == target){
                return true;
            }
            if(list.get(lp) + list.get(rp) < target){
                lp++;
            }else{
                rp--;
            }
        }
        return false;
    }

    public static boolean Pair2Sum(ArrayList<Integer>list,int target){
        int bp = -1;
        int n = list.size();
        for(int i=0 ;i<list.size();i++){
            if(list.get(i) > list.get(i+1)){
                bp = i;
                break;
            }
        }

        int lp = bp+1;
        int rp = bp;
        while (lp != rp){
            if(list.get(lp)+list.get(rp) == target){
                return true;
            }
            if(list.get(lp)+list.get(rp) < target){
                lp = (lp + 1) % n;
            }else{
                rp = (n + rp -1) % n;
            }
        }
        return false;
    }
    public static void main(String args[]){
        ArrayList<Integer> list = new ArrayList<>();

        list.add(11);
        list.add(15);
        list.add(6);
        list.add(8);
        list.add(9);
        list.add(10);
        int target = 160;
        System.out.println(Pair2Sum(list,target));
    }
}
