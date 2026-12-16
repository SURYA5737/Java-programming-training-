public class problem9 {
    public static void main(String[] args){
        StringBuilder sb = new StringBuilder("programming");
        sb.append(" language");
        System.out.println(sb);

        sb.insert(20,"s");
        System.out.println(sb);

        sb.replace(11,21," Java");
        System.out.println(sb);

        sb.delete(0,12);
        System.out.println(sb);

        sb.deleteCharAt(3);
        System.out.println(sb);

        sb.setCharAt(0,'j');
        System.out.println(sb);

        sb.reverse();
        System.out.println(sb);
    }
    
}
