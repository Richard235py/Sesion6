package ed260bubblesort;

public class ED260bubbleSort {
    public static void main(String[] args) {
        int arr1[] = {5,3,8,4,2};
        int arr2[] = {5,3,8,4,2};
        int arr3[] = {5,3,8,4,2};

        mostrar(arr1);
        bubbleSort(arr1);
        mostrar(arr1);

        mostrar(arr2);
        insertionSort(arr2);
        mostrar(arr2);

        mostrar(arr3);
        selectionSort(arr3);
        mostrar(arr3);
    }

    public static void bubbleSort(int[] arr){
        for(int i=0;i<arr.length;i++){
            boolean intercambio=false;
            for(int j=0;j<arr.length-1-i;j++){
                if(arr[j]>arr[j+1]){
                    int aux=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=aux;
                    intercambio=true;
                }
            }
            if(!intercambio) break;
        }
    }

    public static void insertionSort(int[] arr){
        for(int i=1;i<arr.length;i++){
            int key=arr[i];
            int j=i-1;
            while(j>=0 && arr[j]>key){
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=key;
        }
    }

    public static void selectionSort(int[] arr){
        for(int i=0;i<arr.length-1;i++){
            int min=i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]<arr[min]) min=j;
            }
            int aux=arr[min];
            arr[min]=arr[i];
            arr[i]=aux;
        }
    }

    public static void mostrar(int[] arr){
        for(int x:arr) System.out.print(x+" ");
        System.out.println();
    }
}
