public class test {
    //This is basically an Exclusive test, only one should be true for the result to be true.
    public static void main(String[] args){
        boolean A = true;
        boolean B = false;
        boolean C = false;
        boolean D = false;
        boolean E = true;
        boolean result = true;
        boolean[] array = {A, B, C, D, E};
        int i = 0;

        for(boolean element : array){
            if(element) {
                System.out.println("True occurred at index: " + i);
            }
            i++;
        }
        if(i != 1){
            result = false;
        } else {
            result = true;
        }
        System.out.println("Result: " + result);
    }
}
