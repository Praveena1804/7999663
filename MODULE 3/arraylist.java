import java.util.*;

class ArrayListDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();

        System.out.println("Enter names (type 'end' to stop):");

        while(true) {
            String name = sc.nextLine();
            if(name.equals("end")) break;
            list.add(name);
        }

        System.out.println("\nNames entered:");
        for(String name : list) {
            System.out.println(name);
        }

        System.out.println("Total names: " + list.size());

        Collections.sort(list);
        System.out.println("Sorted list: " + list);
    }
}