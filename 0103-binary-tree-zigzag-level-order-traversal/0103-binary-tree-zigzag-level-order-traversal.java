class Solution {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {

        List<List<Integer>> arr = new ArrayList<>();

        if(root == null) return arr;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        int i = 1;

        while(!queue.isEmpty()) {

            int size = queue.size();
            List<Integer> res = new ArrayList<>();

            for(int j = 0; j < size; j++) {

                TreeNode temp = queue.poll();

                res.add(temp.val);

                if(temp.left != null) {
                    queue.offer(temp.left);
                }

                if(temp.right != null) {
                    queue.offer(temp.right);
                }
            }

            if(i % 2 == 0) {
                Collections.reverse(res);
            }

            arr.add(res);
            i++;
        }

        return arr;
    }
}