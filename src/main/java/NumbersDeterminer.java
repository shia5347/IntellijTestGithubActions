public class NumbersDeterminer {
    public NumbersDeterminer() {}

    public boolean even(int n) throws NumberFormatException{

        if(n < 0 || n > 100) {
           throw new NumberFormatException();
        }

        if(n%2==0) {
            return true;
        } else {
            return false;
        }
    }
}
