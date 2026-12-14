package pl.edu.pio.warehouse;

public class FifoParcelQueue extends defaultParcelStack {

    public defaultParcelStack temp = new defaultParcelStack();

    @Override
    public int popParcel() {
        while (!isEmpty())

            temp.pushParcel(super.popParcel());

        int ret = temp.popParcel();

        while (!temp.isEmpty())

            pushParcel(temp.popParcel());

        return ret;
    }
}
