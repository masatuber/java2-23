public class Main {
  public static void main(String[] args) {
    int[] array1 = {3,8,4}; int[] array2 = array1;
    System.out.println(array2[0]);
  }
}
// array1の参照を代入しているだけ
// array1を保持したままarray2にコピーする