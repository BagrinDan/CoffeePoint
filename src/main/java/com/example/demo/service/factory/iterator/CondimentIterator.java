package com.example.demo.service.factory.iterator;

import com.example.demo.model.enums.coffee_enums.CondimentEnum;

import java.util.List;

public class CondimentIterator implements IteratorP<CondimentEnum> {
    private final List<CondimentEnum> condiments;
    private int position = 0;

    public CondimentIterator(List<CondimentEnum> condiments) {
        this.condiments = condiments;
    }

    @Override
    public boolean hasNext() {
        int maxCondiments = 5;
        return condiments != null
                && position < condiments.size()
                && position < maxCondiments;
    }

    @Override
    public CondimentEnum next() {
        if (!hasNext()) {
            return null;
        }
        return condiments.get(position++);
    }
}
