package ss6;

import java.util.Arrays;
import java.util.Scanner;

public class ss6_lt3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] numberPlate = null;
        do {
            System.out.println("**********QUẢN LÝ BIỂN SỐ XE*********");
            System.out.println("1. Thêm các biển số xe");
            System.out.println("2. Hiển thị danh sách biển số xe");
            System.out.println("3. Tìm kiếm biển số xe");
            System.out.println("4. Tìm biển số theo mã tỉnh");
            System.out.println("5. Sắp xếp biển số xe tăng dần");
            System.out.println("6. Thoát");
            System.out.println("Nhập lựa chọn: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    System.out.println("Nhập số lượng biển: ");
                    int n = Integer.parseInt(sc.nextLine());
                    numberPlate = new String[n];
                    for (int i = 0; i < n; i++) {
                        System.out.printf("Biển số thứ %d: \n", i + 1);
                        numberPlate[i] = sc.nextLine();
                    }
                    break;
                case 2:
                    System.out.println("Danh sách biên số: ");
                    for (int i = 0; i < numberPlate.length; i++) {
                        System.out.printf("Biển số thứ %d là: %s\n", i + 1, numberPlate[i]);
                    }
                    break;
                case 3:
                    System.out.println("Nhập biển số cần tìm: ");
                    String searchNum = sc.nextLine();
                    int index = elemSearch(numberPlate, searchNum);
                    if (index != -1) {
                        System.out.println("Vị trí biển cần tìm là: " + (index + 1) + " (Chỉ mục: " + index + ")");
                    } else {
                        System.out.println("Không tìm thấy biển số: " + searchNum);
                    }
                    break;
                case 4:
                    System.out.print("Nhập mã tỉnh cần tìm: ");
                    String numCode = sc.nextLine();
                    boolean found = false;
                    System.out.println("--- Danh sách biển số có mã tỉnh " + numCode + " ---");

                    for (String num : numberPlate) {
                        if (num.contains(numCode)) {
                            System.out.println("-> Biển số: " + num);
                            found = true;
                        }
                    }
                    // Sửa lỗi: Chỉ in thông báo "Không tìm thấy" một lần
                    if (!found) {
                        System.out.println("Không tìm thấy biển số nào chứa mã tỉnh: " + numCode);
                    }
                    break;
                case 5:
                    bubbleSort(numberPlate);
                    System.out.println("Danh sách biển sau khi sắp xếp là: " + Arrays.toString(numberPlate));
                    break;
                case 6:
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }
        } while (true);
    }

    public static int elemSearch(String[] arr, String n) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].equals(n)) {
                return i;
            }
        }
        return -1;
    }

    public static void bubbleSort(String[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].compareTo(arr[j + 1]) > 0) {
                    String temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
}
