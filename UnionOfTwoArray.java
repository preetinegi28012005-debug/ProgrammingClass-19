import java.util.*;

class UnionOfTwoArray {
    
    public static void main(String[] args) {
        int a[]={1,1,2,2,6,8};
        int b[]={2,3,3,5,6};

        List<Integer> res = new ArrayList<>();

        int n1=a.length;
        int n2=b.length;
        int i=0;
        int j=0;
        int k=0;

        while(i<n1 && j<n2){
            if(a[i]<b[j]){
                if(res.isEmpty() || res.get(k-1)!=a[i]){
                    res.add(a[i]);
                    k++;
                } 
                i++; 
            }
            else{
                if(res.isEmpty() || res.get(k-1)!=b[j]){
                    res.add(b[j]);
                    k++;
                } 
                j++; 
            }
        }


        while(i<n1){
            if( res.get(k-1)!=a[i]){
                res.add(a[i]);
                k++;
            }
            i++;
        }

        while(j<n2){
            if(res.get(k-1)!=b[j]){
                res.add(b[j]);
                k++;
            }
            j++;
        }

        System.out.println(res);


    }   
    
}
