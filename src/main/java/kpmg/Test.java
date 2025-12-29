package kpmg;

public class Test {
    public static void main(String[] args) {
        Cricket cricket = new Cricket();
        Football football = new Football();

        int[] arr1 = {26,32,36,33,24,31,30,35,36,21,28};
        int[] arr2 = {32,21,27,35,24,36,31,25,23,30,22};

        cricket.calculateAvgAge(arr1);
        football.calculateAvgAge(arr2);

        cricket.retirePlayer(11);
        cricket.retirePlayer(7);

        football.retirePlayer(1);
        football.retirePlayer(1);

        football.playerTransfer(659,5);

    }
}
