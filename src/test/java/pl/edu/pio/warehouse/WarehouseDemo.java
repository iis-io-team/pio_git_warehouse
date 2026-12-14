package pl.edu.pio.warehouse;

import pl.edu.pio.warehouse.defaultParcelStack;
import pl.edu.pio.warehouse.PyramidParcelStack;
import pl.edu.pio.warehouse.factory.DefaultParcelStackFactory;
import pl.edu.pio.warehouse.factory.Parcelstackfactory;

class WarehouseDemo {

    public static void main(String[] args) {
        Parcelstackfactory factory = new DefaultParcelStackFactory();

        defaultParcelStack[] stacks = { factory.GetStandardStack(), factory.GetSpareStack(),
                factory.GetFifoQueue(), factory.GetPyramidStack()};

        for (int i = 1; i < 15; i++)
            for (int j = 0; j < 3; j++)
                stacks[j].pushParcel(i);

        java.util.Random rn = new java.util.Random();
        for (int i = 1; i < 15; i++)
            stacks[3].pushParcel(rn.nextInt(20));

        for (int i = 0; i < stacks.length; i++) {
            while (!stacks[i].isEmpty())
                System.out.print(stacks[i].popParcel() + "  ");
            System.out.println();
        }

        System.out.println("total rejected is "
                + ((PyramidParcelStack) stacks[3]).reportRejected());

    }

}
