package ua.edu.ucu.apps.flowerstore.decorator;

import ua.edu.ucu.apps.flowerstore.store.Item;

/**
 * Base decorator: keeps the wrapped item and forwards to it. A concrete decorator only says what
 * it adds ({@link #extraPrice()} and {@link #extraDescription()}).
 */
public abstract class ItemDecorator implements Item {
    private final Item item;

    protected ItemDecorator(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("Item to decorate cannot be null");
        }
        this.item = item;
    }

    protected Item getItem() {
        return item;
    }

    /** What this decoration costs. */
    protected abstract double extraPrice();

    /** What this decoration adds to the description, e.g. "with a ribbon". */
    protected abstract String extraDescription();

    @Override
    public double getPrice() {
        return item.getPrice() + extraPrice();
    }

    @Override
    public String getDescription() {
        return item.getDescription() + ", " + extraDescription();
    }
}
