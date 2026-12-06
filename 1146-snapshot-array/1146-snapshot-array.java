class SnapshotArray {
List<Map<Integer,Integer>> res ;
Map<Integer,Integer> list ;
    public SnapshotArray(int length) {
        
        res = new ArrayList<>(length);
        list = new HashMap<>(length);
    }
    
    public void set(int index, int val) {
        
        list.put(index , val ) ;
    }
    
    public int snap() {
        res.add(list) ;
        list = new HashMap<>() ;
        return res.size() - 1 ; 
    }
    
    public int get(int index, int snap_id) {
        
        for(int i = snap_id ; i >= 0 ; i--)
            if(res.get(i).containsKey(index))
                return res.get(i).get(index) ;
                return 0 ;
    }
}

/**
 * Your SnapshotArray object will be instantiated and called as such:
 * SnapshotArray obj = new SnapshotArray(length);
 * obj.set(index,val);
 * int param_2 = obj.snap();
 * int param_3 = obj.get(index,snap_id);
 */