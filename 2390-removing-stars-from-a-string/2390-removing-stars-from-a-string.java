class Solution {
    public String removeStars(String s) {
        Stack<Character> a=new Stack<>();
        for(char ch :s.toCharArray()){
            if(ch=='*'){
                if(!a.isEmpty()){
                    a.pop();
                }
            }
            else{
                
            
            a.push(ch);
        }
        }
        String ans="";
        for(char ch:a){
         ans+=ch;
    }
    return ans;
}
}