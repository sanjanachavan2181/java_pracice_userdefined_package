package demo;
public class data
{
 public static boolean isValidId(char[] id) {

        int count = 0;

        // Manual length calculation (NO built-in methods)
        for (char c : id) {
            count++;
        }

        if (count == 5) {
            return true;
        } else {
            return false;
        }
    }
}