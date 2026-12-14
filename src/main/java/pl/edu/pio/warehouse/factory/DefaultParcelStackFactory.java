package pl.edu.pio.warehouse.factory;

import pl.edu.pio.warehouse.defaultParcelStack;
import pl.edu.pio.warehouse.FifoParcelQueue;
import pl.edu.pio.warehouse.PyramidParcelStack;
import pl.edu.pio.warehouse.factory.Parcelstackfactory;

public class DefaultParcelStackFactory implements Parcelstackfactory {

    @Override
    public defaultParcelStack GetStandardStack() {
        return new defaultParcelStack();
    }

    @Override
    public defaultParcelStack GetSpareStack() {
        return new defaultParcelStack();
    }

    @Override
    public defaultParcelStack GetFifoQueue() {
        return new FifoParcelQueue();
    }

    @Override
    public defaultParcelStack GetPyramidStack() {
        return new PyramidParcelStack();
    }

}
