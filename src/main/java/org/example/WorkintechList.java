package org.example;

import java.util.ArrayList;
import java.util.Collections;

public class WorkintechList<E extends Comparable<? super E>> extends ArrayList<E> {

    @Override
    public boolean add(E element) {

        if (!contains(element)) {
            boolean result = super.add(element);
            sort();
            return result;
        }

        return false;
    }

    public void sort() {
        Collections.sort(this);
    }

    @Override
    public boolean remove(Object o) {
        boolean result = super.remove(o);
        sort();
        return result;
    }
}