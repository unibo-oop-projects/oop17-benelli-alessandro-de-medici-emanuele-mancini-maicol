package utilities;

import java.util.AbstractList;

public class ConcreteAggregate implements Aggregate {

    @Override
    public MyIterator createIterator(final AbstractList<?> playerPositions) {
        return new ConcreteIterator(playerPositions);
    }
}
