import java.util.Scanner;
public class frq1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number of rows");
        int r = sc.nextInt(); 
        System.out.println("enter the number of  columns");
        int c = sc.nextInt();
        int a[][] = new int[r][c];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                a[i][j]=sc.nextInt();
            }
        }
        System.out.print("enter the row index to be checked");
        int row = sc.nextInt();
        boolean result = isNonZeroRow(row,a);
        if (result){
            System.out.println("Non Zero Row");
        }else{
            System.out.println("contains zero");
        }
    }
    public static boolean isNonZeroRow(int r, int [][]a){
        for (int i = 0; i < a[r].length;i++){
            if (a[r][i] == 0) {
                return false;
            }
        }
        return true;
    }
}
