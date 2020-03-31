package utility;

import java.util.HashSet;
import java.util.Set;

public class SourceImpl<T> implements Source<T> {

    private final Set<Observer<? super T>> observers = new HashSet<>();

    /**
     * @param observer the observer to add
     *                 <p>
     *                 add the observer
     *                 </p>
     */
    @Override
    public void addObserver(final Observer<? super T> observer) {
        this.observers.add(observer);
    }

    /**
     * @param observers the observers to add
     *                  <p>
     *                  add all the observers
     *                  </p>
     */

    @Override
    public void addAllObservers(final Set<? extends Observer<? super T>> observers) {
        this.observers.addAll(observers);
    }

    @Override
    public final Set<Observer<? super T>> getObserversSet() {
        return this.observers;
    }

    @Override
    public final void notifyObservers(final T arg) {
        observers.forEach(i -> i.update(this, arg));
    }
}
