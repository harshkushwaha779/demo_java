#include <stdio.h>

// void traverseArray(int arr[], int size) {
//     printf("Array elements are:\n");
//     for(int i = 0; i < size; i++) {
//         printf("%d ", arr[i]);
//     }
// }

// int main() {
//     int arr[5] = {10, 20, 30, 40, 50};
//     traverseArray(arr, 5);
//     return 0;
// }
// }

#include <stdio.h>

void traverseArray(int arr[], int size) {
    printf("Array elements are:\n");
    for(int i = 0; i < size; i++) {
        printf("%d ", arr[i]);
    }
}

int main() {
    int arr[5] = {10, 20, 30, 40, 50};
    traverseArray(arr, 5);
    return 0;
}


