package utility;

import java.util.HashSet;
import java.util.Set;

public class SourceImpl<T> implements Source<T> {

    private final Set<Observer<? super T>> observers = new HashSet<>();

    @Override
    public final void addObserver(final Observer<? super T> observer) throws NullPointerException {
        this.observers.add(observer);
    }

    @Override
    public final void removeObserver(final Observer<? super T> observer) throws NullPointerException {
        this.observers.remove(observer);
    }

    @Override
    public final Set<Observer<? super T>> getObserversSet() {
        return this.observers;
    }

    @Override
    public final void notifyObservers(final T arg) {
        Set.copyOf(this.observers).forEach(i -> i.update(this, arg));
    }
}
