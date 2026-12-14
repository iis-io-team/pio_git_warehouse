package pl.edu.pio.warehouse.factory;

import pl.edu.pio.warehouse.defaultParcelStack;

    public interface Parcelstackfactory {

        public defaultParcelStack GetStandardStack();

        public defaultParcelStack GetSpareStack();

        public defaultParcelStack GetFifoQueue();

        public defaultParcelStack GetPyramidStack();

    }
