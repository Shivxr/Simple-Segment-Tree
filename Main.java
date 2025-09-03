import java.util.*;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        SegmentTree ob1=new SegmentTree(arr);

        System.out.println(ob1.root.left.sum);

        System.out.println(ob1.root.end);

    }
}