package pl.edu.pio.warehouse;

public class defaultParcelStack {

    private int[] WEIGHTS = new int[12];

    public int total = -1;

    public void pushParcel(int weight) {
        if (!isFull())
            WEIGHTS[++total] = weight;
    }

        public boolean isEmpty() {
            return total == -1;
        }

            public boolean isFull() {
                return total == 11;
            }

                protected int peekTop() {
                    if (isEmpty())
                        return -1;
                    return WEIGHTS[total];
                }

                    public int popParcel() {
                        if (isEmpty())
                            return -1;
                        return WEIGHTS[total--];
                    }

}
