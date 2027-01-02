class Solution {
    public int secondHighest(String s) {
        int f=-1;
        int se=-1;
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                int num=s.charAt(i)-'0';
                if(num>f){
                    se=f;
                    f=num;
                }
                else if(num>se && num!=f){
                    se=num;
                }
            }
           
        }
        return se;
    }
}