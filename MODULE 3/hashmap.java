import java.util.*;

class HashMapDemo {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();

        map.put(1, "cherry");
        map.put(2, "apple");

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        if(map.containsKey(id)) {
            System.out.println("Name: " + map.get(id));
        } else {
            System.out.println("ID not found");
        }
    }
}