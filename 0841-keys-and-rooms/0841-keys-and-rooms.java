class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n=rooms.size();
        boolean visited[] =new boolean[n];
        dfs(rooms,visited,0);
        for(int i=0;i<n;i++){
            if(!visited[i]) return false;
        }
        return true;
    }
    public void dfs(List<List<Integer>> rooms,boolean[] visited,int node){
        visited[node]=true;
        for(int room : rooms.get(node)){
            if(!visited[room]){
                dfs(rooms,visited,room);
            }
        }
    }
}