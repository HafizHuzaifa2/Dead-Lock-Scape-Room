import java.util.Scanner;

public class DeadlockEscapeRoom {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ResourceAllocationGraph rag =
                new ResourceAllocationGraph();

        while(true) {

            System.out.println("\n DEADLOCK ESCAPE ROOM ");
            System.out.println("1. Add Process");
            System.out.println("2. Add Resource");
            System.out.println("3. Allocate Resource");
            System.out.println("4. Request Resource");
            System.out.println("5. Show Graph");
            System.out.println("6. Check Deadlock");
            System.out.println("7. Exit");

            System.out.print("Choice: ");

            int choice = sc.nextInt();

            switch(choice) {

                case 1:

                    System.out.print("Process ID: ");
                    String p = sc.next();

                    rag.addNode(p);

                    break;

                case 2:

                    System.out.print("Resource ID: ");
                    String r = sc.next();

                    rag.addNode(r);

                    break;

                case 3:

                    System.out.print("Resource: ");
                    String res = sc.next();

                    System.out.print("Allocated To Process: ");
                    String proc = sc.next();

                    rag.addEdge(res, proc);

                    System.out.println(
                        "Resource allocated successfully."
                    );

                    break;

                case 4:

                    System.out.print("Process: ");
                    String proc2 = sc.next();

                    System.out.print("Requested Resource: ");
                    String res2 = sc.next();

                    rag.addEdge(proc2, res2);

                    System.out.println(
                        "Request added."
                    );

                    break;

                case 5:

                    rag.printGraph();

                    break;

                case 6:

                    if(rag.hasDeadlock()) {

                        System.out.println(
                          "\n DEADLOCK DETECTED!"
                        );

                    } else {

                        System.out.println(
                          "\n SAFE STATE"
                        );
                    }

                    break;

                case 7:

                    System.exit(0);
            }
        }
    }
}