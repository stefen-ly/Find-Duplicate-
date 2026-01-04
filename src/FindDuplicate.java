
import java.util.Arrays;

public class FindDuplicate {

    static Object[] findDuplicate(Object[] data) {
        Object[] tempArray = new Object[data.length];
        int count = 0;

        for (int i = 0; i < data.length; i++) {
            for (int j = i + 1; j < data.length; j++) {
                if (data[i].equals(data[j])) {

                    boolean exists = false;
                    for(int k=0; k<count; k++) {
                        if(tempArray[k].equals(data[i])) {
                            exists = true;
                            break;
                        }
                    }

                    if (!exists) {
                        tempArray[count] = data[i];
                        count++;
                    }
                }
            }
        }

        return Arrays.copyOf(tempArray, count);
    }

    public static void main(String[] args) {
        Integer[] numbers = {5, 1, 3, 5, 1, 9, 1};
        String[] words = {"Java", "Python", "Java", "C++", "Python", "Ruby"};

        System.out.println(Arrays.toString(findDuplicate(numbers)));
        System.out.println(Arrays.toString(findDuplicate(words)));
    }
}