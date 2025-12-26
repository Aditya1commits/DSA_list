public class Subset {
    public static void findSubSets(String str,String ans,int i){
        if(i== str.length()){
            if(ans.length() == 0){
                System.out.println("null");
            }
            else{
                System.out.println(ans);
            }
            return;
        }

        findSubSets(str, ans+str.charAt(i), i+1);
        findSubSets(str, ans, i+1);
    }

    public static void findPermutation(String str,String ans){
        if(str.length() == 0){
            System.out.println(ans);
            return;
        }

        for(int i=0;i<str.length();i++){
            char curr = str.charAt(i);
            String Newstr = str.substring(0, i) + str.substring(i+1);
            findPermutation(Newstr, ans+curr);
        }
    }

    public static int gridWays(int i,int j,int n,int m){
        if(i == n-1 && j == m-1){
            return 1;
        }else if(i == n || j == m){
            return 0;
        }

        int w1 = gridWays(i+1, j, n, m);
        int w2 = gridWays(i, j+1, n, m);
        return w1+w2;
    }
    public static void main(String[] args) {
        // String str = "abc";
        // findPermutation(str, "");
        int n = 3,m = 3;
        System.out.println(gridWays(0, 0, n, m));
    }
}
