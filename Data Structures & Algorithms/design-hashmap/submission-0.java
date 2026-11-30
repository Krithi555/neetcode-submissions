class MyHashMap {

     public final static int size = 100;

     LinkedList<Node>[] bucket = new LinkedList[size];

     public static class Node{
        public int key;
        public int value;

        public Node(int key,int value){
            this.key = key;
            this.value = value;
        }
     }

    public MyHashMap() {
        
    }

    public int getIndex(int key){
        return key%size;
    }
    
    public void put(int key, int value) {
        int index = getIndex(key);
        
        if(bucket[index]==null){
           bucket[index] = new LinkedList<>();
        }

        for(Node node: bucket[index]){
            if(node.key == key){
                node.value = value;
                return;
            }
        }

        bucket[index].add(new Node(key,value));
        
    }
    
    public int get(int key) {
        int index = getIndex(key);

        if(bucket[index]==null){
            return -1;
        }
        
        
           for(Node node : bucket[index]){
            if(node.key == key){
                return node.value;
            }
        }
        
        return -1;
        
        
    }
    
    public void remove(int key) {

        int index = getIndex(key);

        if(bucket[index]!=null){
            for(Node node:bucket[index]){
                if(node.key == key){
                    bucket[index].remove(node);
                    return;
                }
            }
        }
        
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */