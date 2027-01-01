// Example for the linear search

public class App {
    public static void main(String[] args) {
        int [] number = {1,2,3,4,5} ;
        int n = number.length ;
        int x = 4 ;
int index = search(number, n, x);
if (index == -1 ){
    System.out.println("the number doesn't found ");
}
else {
System.out.println("the number you fucking search for is int the index " + index + "int the array");
}
}

public static int search  ( int number[] , int n , int x ){
for ( int i = 0 ; i < n ; i++){
    if (number[i] == x )
    {
        return i ;
    }
    
}
return -1 ;
}
}

