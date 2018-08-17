package utilities;

import java.util.AbstractList;

public interface Aggregate {

    MyIterator createIterator(AbstractList<?> playerPositions);
}
