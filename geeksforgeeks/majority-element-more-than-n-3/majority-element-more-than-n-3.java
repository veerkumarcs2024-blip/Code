class Solution {
    public ArrayList<Integer> findMajority(int[] arr) {
        // code here
        int n=arr.length;
        int threshold=n/3;
        int cand1=0, cand2=0;
        int count1=0, count2=0;
        for(int num:arr){
            if(num==cand1){
                count1++;
            }else if(num==cand2){
                count2++;;
            }else if(count1==0){
                cand1=num;
                count1=1;
            }else if(count2==0){
                cand2=num;
                count2=1;
            }else {
                count1--;
                count2--;
            }
        }
        count1=0;
        count2=0;
        for(int num:arr){
            if(num==cand1){
                count1++;
            }else if(num==cand2){
                count2++;
            }
        }
        ArrayList<Integer>result=new ArrayList<>();
        if(count1>threshold){
            result.add(cand1);
        }
        if(count2>threshold&&cand2!=cand1){
            result.add(cand2);
        }
        Collections.sort(result);
        return result;
    }
}