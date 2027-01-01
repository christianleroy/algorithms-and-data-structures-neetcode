class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        for(int num : nums) {
            count.merge(num, 1, Integer::sum);
        }
        Queue<Integer> heap = new PriorityQueue<>(Comparator.comparingInt(count::get));
        count.entrySet().stream().forEach(entry -> {
            heap.offer(entry.getKey());
            if(heap.size() > k) {
                heap.poll();
            }
        });
        return heap.stream().mapToInt(Integer::intValue).toArray();
    }
}
