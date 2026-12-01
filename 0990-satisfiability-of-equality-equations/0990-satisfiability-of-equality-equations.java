class Solution {
    int[] parent = new int[26];


  
    public boolean equationsPossible(String[] equations) {
  for (int i = 0; i < 26; i++) {
    parent[i] = i;
}
    for(String eq:equations){
        int x=eq.charAt(0)-'a';
         int y=eq.charAt(3)-'a';
       if(eq.charAt(1)=='='){
       union(x,y);
    }
   for(String eq1:equations){
    if(eq1.charAt(1)=='!'){
        int x1=eq1.charAt(0)-'a';
         int y1=eq1.charAt(3)-'a';
         int r1=find(x1);
         int r2=find(y1);
         if(r1==r2){
            return false;
         }
    }
   }
        
    }
    return true;
   
    }
    int find(int a){
        if(parent[a]==a){
            return a;
        }
        parent[a]=find(parent[a]);
        return parent[a];
    }
     void union(int a ,int b){
        int r1=find(a);
        int r2=find(b);
        if(r1!=r2){
            parent[r1]=r2;
        }
     }
}
/**




 */