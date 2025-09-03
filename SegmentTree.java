public class SegmentTree {

    SegmentTreeNode root;

    SegmentTree(int[] nums){
        root=tree(nums,0,nums.length-1);
    }

    public SegmentTreeNode tree(int[] arr,int l,int r){

        SegmentTreeNode node=new SegmentTreeNode(l,r);

        if(l==r){
            node.sum=arr[l];
        }
        else{
            int mid=(l+r)/2;

            node.left=tree(arr,l,mid);

            node.right=tree(arr,mid+1,r);

            node.sum=node.left.sum+node.right.sum;
        }
        return node;
    }
}
