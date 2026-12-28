import java.util.*;
public class Day3List {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
      /*   int arr[]={1,3,5,6,8};
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }*/
 ArrayList<Integer> list = new ArrayList<>();
       /*  list.add("ram");
        list.add("rashi");
        list.add("pri");
        list.add("radhe");
        list.add("pri");
        System.out.println(list);
        System.out.println(list.size());
        System.out.println(list.get(3));

        Iterator<String> iterator = list.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().startsWith("A")) {
                iterator.remove();
            }
        }
            */
           int n=sc.nextInt();
           for(int i=0; i<n; i++){
                list.add(sc.nextInt());
           }
           for (int i = list.size() - 1; i >= 0; i--) {
                if (list.get(i) % 2 == 0) {
                    list.remove(i);
                }
            }

            sc.close();
            System.out.println(list);
    }
}
