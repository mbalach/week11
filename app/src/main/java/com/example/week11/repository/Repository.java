package com.example.week11.repository;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Repository<T> implements Iterable<T>{

    private final List<T> items;

    public Repository() {
        this.items = new ArrayList<>();
    }

    /**
     * Add an item to the repository
     *
     * @param item the item to add
     * */
    public void addItem(T item) {
        items.add(item);
    }

    /**
     * Remove an item from the repository
     *
     * @param item the item to remove
     * @return true is successful
     * */
    public boolean removeItem(T item) {
        return items.remove(item);
    }

    /**
     * Get item at a specific index
     * @param index the index to get the item from
     * @return the item got from the index
     * */
    public T getItem(int index) {
        if ( index >= 0 && index < items.size() ) {
            return items.get(index);
        }
        return null;
    }

    /**
     * Get all items in the container
     * @return list of all items */
    public List<T> getAllItems() {
        return new ArrayList<>(items);
    }

    /**
     * Filters the repository based on the given predicate
     *
     * @param predicate the condition on filtering
     * @return new filtered repository*/
    public Repository<T> filter(Predicate<T> predicate) {
        Repository<T> filteredRepository = new Repository<>();
        List<T> filteredItems = items.stream().filter(predicate).collect(Collectors.toList());

        filteredItems.forEach(filteredRepository::addItem);

        return filteredRepository;
    }

    public void processItems(java.util.function.Consumer<T> processor) {
        items.forEach(processor);
    }


    @Override
    public Iterator<T> iterator() {
        return items.iterator();
    }

}
