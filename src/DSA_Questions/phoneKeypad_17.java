package DSA_Questions;

import java.util.ArrayList;

public class phoneKeypad_17 {
    public static void main(String[] args) {
//        pad("","12");
        System.out.println(padRet("","12"));
    }

    public static void pad(String p,String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
        int digits = up.charAt(0) -'0';
        for (int i = (digits-1)*3; i < digits * 3; i++) {
            char ch = (char) ('a'+i);
            pad(p+ch,up.substring(1));
        }
    }


    public static ArrayList<String> padRet(String p,String up){
        if(up.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        int digits = up.charAt(0) -'0';
        ArrayList<String> list = new ArrayList<>();
        for (int i = (digits-1)*3; i < digits * 3; i++) {
            char ch = (char) ('a'+i);
           list.addAll( padRet(p+ch,up.substring(1)));
        }
        return list;
    }
}
