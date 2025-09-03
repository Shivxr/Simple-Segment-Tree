public class SegmentTreeNode {

    int start;
    int end;

    SegmentTreeNode left,right;
    int sum;
    SegmentTreeNode(int start,int end){
        this.start=start;
        this.end=end;
        this.left=null;
        this.right=null;
        this.sum=0;
    }

}
