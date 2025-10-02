import java.util.*;

public class Main {

    static Set<Employee> setEmployee = new LinkedHashSet<>();

    public static void addEmploy(){
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập id: ");
        String id = sc.nextLine();
        System.out.println();
        System.out.print("Nhập tên: ");
        String name = sc.nextLine();
        System.out.println();
        System.out.print("Nhập tuổi: ");
        int age = sc.nextInt();

        if(setEmployee.add(new Employee(id,name,age))){
            System.out.println("Thêm mới thành công");
        }
        else{
            System.out.println("Thêm thất bại");
        }
    }

    public static void print(){
        for (Employee e : setEmployee){
            System.out.println(e);
        }
    }

    public static void searchE(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập tên nhân viên cần tìm: ");
        String searchName = sc.nextLine();

        List<Employee> listResults = setEmployee.stream()
                .filter(emp -> emp.getName().toLowerCase().contains(searchName))
                .toList();
        if(listResults.isEmpty()){
            System.out.println("Không tìm thấy");
        }else{
            System.out.println("Danh sách :");
            listResults.forEach(System.out::println);
        }
    }

    public static void removeById(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập id nhân viên muốn xóa: ");
        String id = sc.nextLine();

        boolean removed = setEmployee.removeIf(emp -> emp.getId().equals(id));
        if (removed) {
            System.out.println("Đã xóa thành công.");
        } else {
            System.out.println("Không tìm thấy nhân viên với ID này.");
        }
    }

    public static void main(String[] args) {

        setEmployee.add(new Employee("E01", "nguyen van a",25));
        setEmployee.add(new Employee("E01", "tran van b",30));
        setEmployee.add(new Employee("E02", "le thi c",20));

        for (Employee e : setEmployee){
            System.out.println(e);
        }

        Scanner sc = new Scanner(System.in);

        while (true){
            System.out.println("\n===== MENU =====");
            System.out.println("1. Thêm nhân viên");
            System.out.println("2. Hiển thị danh sách");
            System.out.println("3. Tìm nhân viên");
            System.out.println("4. Xóa nhân viên theo ID");
            System.out.println("5. Thoát");
            System.out.print("Chọn: ");

            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice){
                case 1:
                    addEmploy();
                    break;
                case 2:
                    print();
                    break;
                case 3:
                    searchE();
                    break;
                case 4:
                    removeById();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Không hợp lệ");
            }
        }
    }
}