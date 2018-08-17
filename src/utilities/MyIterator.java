package utilities;

public interface MyIterator {

    boolean hasNext();

    Object next();

    Object currentItem();

    boolean isEqual(Object obj);
}
