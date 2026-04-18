package stringBuilder;

public class basicOperationsOnStringBuilder {
    public static void main(String[] args){
        StringBuilder sb = new StringBuilder("Tony");

//         char At 0 index
        System.out.println(sb.charAt(0));

        // setChar
        sb.setCharAt(0,'P');
        System.out.println(sb);

        //insert
        sb.insert(2,'n');
        System.out.println(sb);

        //Delete
        sb.delete(2,3);
        System.out.println(sb);
    }
}
