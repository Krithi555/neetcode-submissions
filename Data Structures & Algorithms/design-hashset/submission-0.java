class MyHashSet {
    
    public static int size = 100;

    LinkedList<Integer>[] bucket = new LinkedList[size];
    public MyHashSet() {
        
    }

    public int getIndex(int key){
        return key%size;
    }
    
    public void add(int key) {
       int index = getIndex(key);
       if(bucket[index]==null){
        bucket[index] = new LinkedList<>();
       }

       if(!bucket[index].contains(key)){
            bucket[index].add(key);
       }

    }
    
    public void remove(int key) {
        int index = getIndex(key);
        if(bucket[index]!=null){
            bucket[index].remove((Integer)key);
        }
        
    }
    
    public boolean contains(int key) {

        int index = getIndex(key);

        return bucket[index]!=null && bucket[index].contains(key);
        
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */