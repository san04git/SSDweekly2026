
public class ArrayProcessor {

  
    public int getArrayLength(Object[] a) {
        int count = 0;

        try {
            // Loop indefinitely until accessing a[count] goes past the end of the array
            while (true) {
                Object t = a[count];
                count++;
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            // Exception signals that we have reached the end of the array
        }

        return count;
    }
}

