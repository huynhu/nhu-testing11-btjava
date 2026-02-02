
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
        public static void BT1_RemoveVowels() {
/*  Xóa Nguyên Âm Trong Chuỗi
    Mô tả:
        Viết một hàm để xóa tất cả các nguyên âm (a, e, i, o, u) trong một chuỗi ký tự. Hàm sẽ nhận
        vào một chuỗi và trả về chuỗi đó sau khi đã xóa tất cả các nguyên âm.
    Yêu cầu:
        - Hàm sẽ nhận vào một chuỗi và trả về chuỗi đó sau khi đã xóa tất cả các nguyên âm.
        - Không sử dụng các hàm có sẵn để xóa ký tự.

         */
            Scanner scanner = new Scanner(System.in);
            System.out.println("Nhap chuoi cua ban: ");
            String input = scanner.nextLine();
            StringBuilder newString = new StringBuilder();
            input = input.toLowerCase();
            char[] vowels = {'a', 'e', 'i', 'o', 'u'};
            for (int i =0; i<input.length();i++){
                boolean isVowel = false;
                for (char vowel : vowels) {
                    if (input.charAt(i) == vowel) {
                        isVowel = true;
                        break;
                    }

                }
                if (!isVowel){
                    newString.append(input.charAt(i));}
            }
            System.out.println("Chuoi sau khi xoa nguyen am: " +  newString);
        }

        public static void BT3_TotalEvenNumbers(){
/*  Tính Tổng Các Số Chẵn
    Mô tả: Viết một hàm tính tổng các số chẵn từ 0 đến một số nguyên dương n cho trước.
    Yêu cầu:
        Hàm nhận vào một số nguyên dương n.
        Trả về tổng của tất cả các số chẵn từ 0 đến n

 */
            Scanner scanner = new Scanner(System.in);
            System.out.println("Nhap so nguyen duong n: ");
            int n = scanner.nextInt();
            int sum = 0;
            if (n<0) {
                System.out.println("Vui long nhap so nguyen duong");
            }
            else{
                for(int i =0; i<=n; i++){
                    if (i%2 == 0){
                        sum +=i;
                    }
                }
            }
            System.out.println("Tong cac so chan tu 0 den " + n + "là :" + sum);

        }
// Dem so tu trong chuoi
        public static void BT_DemSoTuTrongChuoi(){
            Scanner scanner = new Scanner(System.in);
            System.out.println("Vui lòng nhập chuỗi: ");
            String str = scanner.nextLine().trim();

            if (str.isEmpty()){
                System.out.println("Số từ trong chuỗi là: 0");
                return;
            }


            int numOfWords = 0;
            boolean isWord = false;
            for (int i = 0; i <str.length(); i++){

                if (Character.isWhitespace(str.charAt(i))) {
                    isWord = false;
                } else if (!isWord) {
                    numOfWords++;
                    isWord = true;
                }
            }
            System.out.println("Số từ trong chuỗi là: " + (numOfWords));


        }
        public static void TinhThueThuNhap(){
            Scanner scanner = new Scanner(System.in);
            System.out.println("Nhập thu nhập hàng năm (triệu đồng): ");
            double income = scanner.nextDouble();
            double tax;

            if (income <= 5) {
                tax = income * 0.05;
            } else if (income <= 10) {
                tax = income * 0.10;
            } else if (income <= 18) {
                tax = income * 0.15;
            } else if (income <= 32) {
                tax = income * 0.20;
            } else if (income <= 52) {
                tax = income * 0.25;
            } else if (income <= 80) {
                tax = income * 0.30;
            } else {
                tax = income * 0.35;
            }

            System.out.println("So thue thu nhap phai tra la: " + tax + " triệu đồng");
        }
        public static void InChuCaiDau(){
            Scanner scanner = new Scanner(System.in);
            System.out.println("Nhập chuỗi của bạn: ");
            String str = scanner.nextLine();
            String[] words = str.split(" ");
            ArrayList<String> listFirstWords = new ArrayList<>();
            for(String word : words){
                if(!word.isEmpty()){
                    listFirstWords.add(word.substring(0,1).toUpperCase());
                }

            }
            System.out.println("Chu cai dau cua moi tu la: " + String.join(", ", listFirstWords));
        }

        public static void BT5_XoaKiTuTrung(){
/*  Viết một hàm xóa các ký tự lặp lại trong chuỗi, chỉ giữ lại ký tự xuất hiện đầu tiên của mỗi loại.
    Yêu cầu:
        Hàm nhận vào một chuỗi và trả về chuỗi mới không chứa ký tự lặp lại

 */
            Scanner scanner = new Scanner(System.in);
            System.out.println("Nhap chuoi cua ban:");
            String input = scanner.nextLine();
            StringBuilder newString = new StringBuilder();
            input = input.toLowerCase();
            for(int i = 0; i<input.length();i++){
                boolean isDuplicate = false;
                for (int j = 0; j<i; j++){
                    if (input.charAt(i) == input.charAt(j)){
                        isDuplicate = true;
                        break;
                    }}
                if (!isDuplicate){
                    newString.append(input.charAt(i));
                }
            }
            System.out.println("Chuoi sau khi xoa ki tu trung: " + newString);

        }
        /*  Cho một mảng đã được sắp xếp tăng dần và một số nguyên target, hãy tìm hai số trong
            mảng có tổng bằng target và trả về chỉ số (index) của chúng (bắt đầu từ 1).

         */
        public static void TinhTongTarget(){
            int target;
            int[] arrayList = {1,2,3,4,6,8,9};
            Scanner scanner = new Scanner(System.in);
            System.out.println("Nhap so target: ");
            target = scanner.nextInt();
            for(int i =0; i<arrayList.length;i++){
                for(int j=1; j<arrayList.length-i; j++){
                    if(arrayList[i] + arrayList[j] == target){
                        System.out.println("Chi so cua hai so la: " + (i+1) + " va " + (j+1));
                        return;

                    }
                }

            }
        }
        // Tìm chuỗi con đối xứng (palindromic substring) dài nhất trong một chuỗi cho trước.
        public static void LongestPalindromicSubString(){
            Scanner scanner = new Scanner(System.in);
            System.out.println("Nhập chuỗi của bạn: ");
            String str = scanner.nextLine();
            String longestPalindromic = "";
            for (int i = 0; i < str.length(); i++) {
                for (int j = i + 1; j <= str.length(); j++) {
                    String subStr = str.substring(i, j);
                    String reversedSubStr = new StringBuilder(subStr).reverse().toString();
                    if (subStr.equals(reversedSubStr) && subStr.length() > longestPalindromic.length()) {
                        longestPalindromic = subStr;}
                }}        System.out.println("Chuỗi con đối xứng dài nhất là: " + longestPalindromic);
        }

        public static void main(String[] args) {
        BT1_RemoveVowels();
        BT3_TotalEvenNumbers();
        BT5_XoaKiTuTrung();
        TinhTongTarget();
        LongestPalindromicSubString();
            BT_DemSoTuTrongChuoi();
            TinhThueThuNhap();
            InChuCaiDau();


        }
    }


