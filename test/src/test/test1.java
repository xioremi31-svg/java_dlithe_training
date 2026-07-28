package test;

public class test1 {
    public static void main(String[] args) {
        StringBuffer s1 = new StringBuffer("batch ");
        System.out.println(s1);
        StringBuilder s2 = new StringBuilder(("batch3"));
        System.out.println(s2);


        s2.append("NSAM");
        System.out.println(s2);
        s2.insert(2, "");
        System.out.println(s2);

        s2.replace(3, 6, "");
        System.out.println(s2);




    }
}
