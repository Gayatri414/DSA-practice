

import java.util.*;
//in stringbuilder
/*
public class String{
    public static void main(String[] args) {
        Scanner sc=new  Scanner(System.in);
        StringBuilder str=new StringBuilder(sc.nextLine());
        System.out.println(str);
        for(int i=0;i<str.length();i++){
            //small letter=65,capital letter=97
            boolean flag=true;//--capital
            char ch=str.charAt(i);
            int asci=(int)ch; //integer to string
            if(asci>=97){
                flag=false;//--small
            }
            if(flag==true){//--capital
                asci=+32;//--97-65
                char dh=(char)asci;
                str.setCharAt(i,dh);
            }else{
                asci-=32;
                char dh=(char)asci;
                str.setCharAt(i,dh);

            }
        }
        System.out.println(str);
    }
}
//in string
 */
/*
public class String {
    public static void main(String[] args) {
        String str="PhisicS";
        for(int i=0;i<str.length();i++){
            boolean flag=true;//--capital
            char ch=str.charAt(i);
            int asci=(int)ch; //integer to string
            if(asci>=97){
                flag=false;//--small
            }
            if(flag==true){//--capital
                asci=+32;//--97-65
                char dh=(char)asci;
                str=str.substring(0,i)+dh+str.substring(i+1);
            }else{
                asci-=32;
                char dh=(char)asci;
                str=str.substring(0,i)+dh+str.substring(i+1);

            }
        }
        System.out.println(str);
        }
    }
}

 */
// given a string s return the number of palindrome substring in it
//input="abc"  output=3;
//public class String {
//    public static void main(String[] args) {
//        String str = "abc";
//        int i=0;
//        int j=str.length()-1;
//        boolean flag=true;
//        if(str.charAt(i)!=str.charAt(j)){
//            flag=false;
//          //  System.out.println("not palindrome");
//            break;
//        }
//    }
//}