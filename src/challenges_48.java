import java.util.ArrayList;

public class challenges_48 {
    public static void main(String[] args) {
//        subSequence("","abc");
        System.out.println(subSequenceReturn("","abc"));
    }

    public static void subSequence(String p,String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
        char ch = up.charAt(0);

        subSequence(p+ch ,up.substring(1));
        subSequence(p,up.substring(1));
    }

    static ArrayList<String> subSequenceReturn(String p, String up){
        if(up.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        char ch = up.charAt(0);

        ArrayList<String> left = subSequenceReturn(p+ch ,up.substring(1));
        ArrayList<String> right = subSequenceReturn(p,up.substring(1));

        left.addAll(right);
        return left;
    }

}
