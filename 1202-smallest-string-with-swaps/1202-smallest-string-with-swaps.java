class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n=s.length();
        int [] parent=new int[n];
        for(int i=0;i<n;i++){
            parent[i]=i;
        }
        for(List<Integer> pair:pairs){
            int a=pair.get(0);
             int b=pair.get(1);
             union(a,b,parent);
        }

        Map<Integer,List<Integer>> groups=new HashMap<>();
        for(int i=0;i<n;i++){
            int root=find(parent,i);
            groups.computeIfAbsent(root,k->new ArrayList<>()).add(i);
        
        }
         char[] result = s.toCharArray();

        for (List<Integer> indices : groups.values()) {
            List<Character> chars = new ArrayList<>();

            for (int index : indices) {
                chars.add(s.charAt(index));
            }

            Collections.sort(chars);
            Collections.sort(indices);

            for (int i = 0; i < indices.size(); i++) {
                result[indices.get(i)] = chars.get(i);
            }
        }

        return new String(result);

    }
    

      int find(int parent[],int x){
        if(parent[x]==x){
            return x;
        }
       parent[x] = find(parent, parent[x]);

    return parent[x];
      }
    void union(int a ,int b,int [] parent){
        int roota=find(parent,a);
         int rootb=find(parent,b);
         if(roota==rootb){
            return;
         }
         parent[roota]=rootb;
    }
}

/**

so here connect the componets each having a common one 
 i mean 0 3 - connect 
 1 2 find thier parents => diff connect 



0,3 
1,2,
0,2 



 */
/**

dcab 

bcad

0 3 2 

d a b

a - b d

c b 

a b c d 

0,3 
1,2,
0,2 


2 0 

3 0 




 */