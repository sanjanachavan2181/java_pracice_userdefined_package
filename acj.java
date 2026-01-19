import demo.data;
class acj
{
  public static void main(String[] args) {

        char[] hospitalId = {'A', '1', 'B', '2', 'C'};

        if (data.isValidId(hospitalId)) {
            System.out.println("Hospital ID is valid");
        } else {
            System.out.println("Hospital ID is invalid");
        }
    }
}