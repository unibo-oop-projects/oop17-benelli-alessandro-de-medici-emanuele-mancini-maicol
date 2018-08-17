package utilities;

import java.util.AbstractList;

public final class ConcreteIterator implements MyIterator {

    private final AbstractList<?> arrayList;
    private int index = -1;

    public ConcreteIterator(final AbstractList<?> playerPositions) {
        this.arrayList = playerPositions;
    }

    @Override
    public boolean hasNext() {
        return index < (this.arrayList.size() - 1);
    }

    @Override
    public Object next() {
        return this.arrayList.get(++index);
    }

    @Override
    public Object currentItem() {
        return this.arrayList.get(index);
    }

    @Override
    public boolean isEqual(final Object obj) {
        while (hasNext()) {
            if (next().equals(obj)) {
                return true;
            }
        }
        return false;
    }
}
