class Solution {
    public int maxDepth(String s) {
            int depth=0;
       int maxdepth=0;
       for(char c:s.toCharArray()){
        if(c=='('){
            depth++;
            maxdepth=Math.max(depth,maxdepth);
        }
         if(c==')'){
        depth--;

       }
      
       }
       return maxdepth;
        
    }
}