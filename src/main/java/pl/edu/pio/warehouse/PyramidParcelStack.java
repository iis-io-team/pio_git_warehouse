package pl.edu.pio.warehouse;

public class PyramidParcelStack extends defaultParcelStack {

    int totalRejected = 0;

    public int reportRejected() {
        return totalRejected;
    }

    public void pushParcel(int weight) {
        if (!isEmpty() && weight > peekTop())
            totalRejected++;
        else
            super.pushParcel(weight);
    }
}
