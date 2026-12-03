class Index{
<<<<<<< HEAD
    public static void main(String arg[]){
        int n = 5;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(i);
            }
            System.out.println();
        }
        for(int i=1;i<=n-1;i++){
            for(int j=1;j<=(n-i);j++){

                System.out.print(n-i);
=======
    public static void main(String args[]){

        //Butterfly Pattern

        for(int i=1;i<=5;i++){

            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            for(int j=1;j<=2*(5-i);j++){
                System.out.print(" ");
            }
            for(int k=1;k<=i;k++){
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=4;i>=1;i--){
            for (int j=1;j<=i;j++){
                System.out.print("*");
            }
            for(int j=1;j<=2*(5-i);j++){
                System.out.print(" ");
            }
            for(int k=1;k<=i;k++){
                System.out.print("*");
>>>>>>> f5167fde19d2b7100543b652b2144586f4e24dd9
            }
            System.out.println();
        }
    }
<<<<<<< HEAD
=======
}




// Three Sum Problem



import java.util.Arrays;

class Index {
    public static void main(String args[]) {

        int arr[] = {-1, 0, 1, 2, -1, -4};

        Arrays.sort(arr);

        for (int i = 0; i < arr.length - 2; i++) {

            if (i > 0 && arr[i] == arr[i - 1]) {
                continue;
            }

            int left = i + 1;
            int right = arr.length - 1;

            while (left < right) {

                int sum = arr[i] + arr[left] + arr[right];

                if (sum == 0) {

                    System.out.println(
                        arr[i] + " " + arr[left] + " " + arr[right]
                    );

                    left++;
                    right--;

                    while (left < right && arr[left] == arr[left - 1]) {
                        left++;
                    }

                    while (left < right && arr[right] == arr[right + 1]) {
                        right--;
                    }
                }

                else if (sum < 0) {
                    left++;
                }

                else {
                    right--;
                }
            }
        }
    }
}


// three sum using Brute Force Method

class Index {
    public static void main(String args[]) {

        int arr[] = {-1, 0, 1, 2, -1, -4};

        for (int i = 0; i < arr.length; i++) {

            for (int j = i + 1; j < arr.length; j++) {

                for (int k = j + 1; k < arr.length; k++) {

                    if (arr[i] + arr[j] + arr[k] == 0) {

                        System.out.println(
                            arr[i] + " " + arr[j] + " " + arr[k]
                        );
                    }
                }
            }
        }
    }
>>>>>>> f5167fde19d2b7100543b652b2144586f4e24dd9
}