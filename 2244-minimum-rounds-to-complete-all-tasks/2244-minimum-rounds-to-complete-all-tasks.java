
class Solution {
    public int minimumRounds(int[] tasks) {

        Arrays.sort(tasks);

        int count = 0;

        int i = 0;

        while(i < tasks.length) {

            int curr = tasks[i];
            int idx = i;

            // Count consecutive occurrences
            while(idx < tasks.length && tasks[idx] == curr) {
                idx++;
            }

            int groupSize = idx - i;

            // Cannot complete a single task
            if(groupSize == 1) {
                return -1;
            }

            // Minimum rounds
            count += (groupSize + 2) / 3;

            // Move to next group
            i = idx;
        }

        return count;
    }
}
