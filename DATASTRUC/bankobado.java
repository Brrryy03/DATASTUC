import java.io.*;
import java.util.*;

class Employee {
    int id;
    String name;
    String department;
    String role;

    Employee(int id, String name, String department, String role) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.role = role;
    }
}

public class bankobado {

    static List<Employee> employees = new ArrayList<>();
    static Map<Integer, Employee> employeeMap = new HashMap<>();

    public static void main(String[] args) {

        loadCSV("C:\\Users\\Brian lloyd obado\\OneDrive\\Dokumen\\employees.csv");

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== BIG-O SEARCH MENU =====");
            System.out.println("1. Quadratic Time O(n^2)");
            System.out.println("2. Linear Time O(n)");
            System.out.println("3. Logarithmic Time O(log n)");
            System.out.println("4. Constant Time O(1)");
            System.out.println("5. Exit");

            System.out.print("Choose: ");
            int choice = sc.nextInt();

            if (choice == 5) {
                System.out.println("Exiting program...");
                break;
            }

            System.out.print("Enter ID Number to search: ");
            int id = sc.nextInt();

            long start = System.nanoTime();

            Employee result = null;

            switch (choice) {
                case 1:
                    result = quadraticSearch(id);
                    break;

                case 2:
                    result = linearSearch(id);
                    break;

                case 3:
                    result = binarySearch(id);
                    break;

                case 4:
                    result = constantSearch(id);
                    break;

                default:
                    System.out.println("Invalid option.");
                    continue;
            }

            long end = System.nanoTime();

            if (result != null) {
                System.out.println("\nRow Found:");
                System.out.println("ID Number : " + result.id);
                System.out.println("Name      : " + result.name);
                System.out.println("Department: " + result.department);
                System.out.println("Role      : " + result.role);
            } else {
                System.out.println("Record not found.");
            }

            long time = end - start;

            System.out.println("\nSearch Time:");
            System.out.println(time + " nano seconds");
        }

        sc.close();
    }

    // LOAD CSV
    static void loadCSV(String file) {

        try {
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                String dept = data[2];
                String role = data[3];

                Employee emp = new Employee(id, name, dept, role);

                employees.add(emp);
                employeeMap.put(id, emp);
            }

            br.close();

            Collections.sort(employees, Comparator.comparingInt(e -> e.id));

            System.out.println("CSV Loaded Successfully");
            System.out.println("Total Records: " + employees.size());

        } catch (Exception e) {
            System.out.println("Error loading CSV.");
        }
    }

    // O(n²)
    static Employee quadraticSearch(int id) {

        for (int i = 0; i < employees.size(); i++) {
            for (int j = 0; j < employees.size(); j++) {

                if (employees.get(j).id == id) {
                    return employees.get(j);
                }
            }
        }
        return null;
    }

    // O(n)
    static Employee linearSearch(int id) {

        for (Employee e : employees) {
            if (e.id == id)
                return e;
        }
        return null;
    }

    // O(log n)
    static Employee binarySearch(int id) {

        int low = 0;
        int high = employees.size() - 1;

        while (low <= high) {

            int mid = (low + high) / 2;

            if (employees.get(mid).id == id)
                return employees.get(mid);

            if (employees.get(mid).id < id)
                low = mid + 1;
            else
                high = mid - 1;
        }

        return null;
    }

    // O(1)
    static Employee constantSearch(int id) {

        return employeeMap.get(id);
    }
}