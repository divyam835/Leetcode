int removeElement(int* arr, int n, int k) {
    int ptr = 0;
    for(int i = 0; i<n; i++){
        if(arr[i] == k){
            continue;
        }
        arr[ptr] = arr[i];
        ptr++;
    }
    return ptr;
}