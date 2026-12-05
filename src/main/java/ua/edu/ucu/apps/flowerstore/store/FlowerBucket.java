package ua.edu.ucu.apps.flowerstore.store;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A bucket of packs. getPrice() asks each pack for its price (pack.getPrice()) instead of reaching
 * through it (pack.getFlower().getPrice() * pack.getQuantity()): Law of Demeter.
 */
public class FlowerBucket implements Item {
    private final List<FlowerPack> packs = new ArrayList<>();

    public void add(FlowerPack pack) {
        if (pack == null) {
            throw new IllegalArgumentException("Pack cannot be null");
        }
        packs.add(pack);
    }

    public List<FlowerPack> getPacks() {
        return Collections.unmodifiableList(packs);
    }

    @Override
    public double getPrice() {
        double total = 0;
        for (FlowerPack pack : packs) {
            total += pack.getPrice();
        }
        return total;
    }

    @Override
    public String getDescription() {
        return "Flower bucket";
    }
}
