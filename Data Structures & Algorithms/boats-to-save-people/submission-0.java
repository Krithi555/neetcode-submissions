class Solution {
    public int numRescueBoats(int[] people, int limit) {
          Arrays.sort(people);
          int left = 0;
          int right = people.length - 1;

          List<List<Integer>> boats = new ArrayList<>();

          while(left<=right){
               int sum = people[left] + people[right];

               if(sum<=limit){
                   boats.add(Arrays.asList(people[left],people[right]));
                   left++;
                   right--;
               }

               if(sum>limit){
                   boats.add(Arrays.asList(Math.max(people[left],people[right])));
                   right--;
               }
          }

          return boats.size();
    }
}