// Print Star Pyramid 

// public class StarPyramid {
//     public static void main(String[] args) {

//         for (int i = 1; i <= 5; i++) {
//             for (int j = 1; j <= i; j++) {
//                 System.out.print("*");
//             }
//             System.out.println();
//         }

//     }
// }

// For Reverse Pyramid
// public class StarPyramid {
//     public static void main(String[] args) {

//         for (int i = 5; i >= 1; i--) {
//             for (int j = 1; j <= i; j++) {
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }

//

// To Print
//  0 1 2 3
//  1 2 3 4
//  2 3 4 5

// public class StarPyramid {

//     public static void main(String[] args) {

//         for (int i = 0; i <= 2; i++) {
//             for (int j = i; j <= i + 3; j++) {
//                 System.out.print(j);
//             }
//             System.out.println();
//         }
//     }

// }

// To Print
// *** *** ***
// *** *** ***
// *** *** ***

public class StarPyramid {

    public static void main(String[] args) {

        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.print("*** ");
            }
            System.out.println();
        }
    }

}
