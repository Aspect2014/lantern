import java.util.Arrays;
public class MAINJAVA{
    public static int[] sortandmerge(int[] arr1, int[] arr2) {
        int[] s1=Arrays.copyOf(arr1,arr1.length);
        int[] s2=Arrays.copyOf(arr2,arr2.length);
        Arrays.sort(s1);
        Arrays.sort(s2);
        int[] m=new int[s1.length+s2.length];
        int i=0,j=0,k=0;
        while(i<s1.length&& j<s2.length){
            if(s1[i]<=s2[j]){
                m[k++]=s1[i++];

            }
            else{
                m[k++]=s2[j++];
            }
        }
        while(i<s1.length){
            m[k++]=s1[i++];
        }
         while(j<s2.length){
            m[k++]=s2[j++];
        }
        return m;
    }
    public static void main(String[] args) {
        int[] arr1={357,916,908,333};
        int[] arr2={775,830,282,517};
        int[] result=sortandmerge(arr1, arr2);
        for(int i=0;i<result.length;i++){
            if(i>0)
                System.out.print(" ");
             System.out.print(result[i]);
            
        }
        System.out.println();
    }
}