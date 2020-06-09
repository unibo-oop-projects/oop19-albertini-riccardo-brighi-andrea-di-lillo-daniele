package model.items;

import java.util.Set;

public interface UnlockedItems <X>{

    void addItem(X newElement);

    X getCurrentItem();

    Set<X> getItems();

    boolean checkItem(X item);

    void setCurrentItem(X item);

}
