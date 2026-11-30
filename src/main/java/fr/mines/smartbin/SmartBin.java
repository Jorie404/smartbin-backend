package fr.mines.smartbin;

/**
 * Represents a smart bin and stores its current fill level and weight.
 */

public class SmartBin {

    private String id;
    private double fillLevel;
    private double weight;
    private boolean needsCollection;

    public SmartBin() {
    }

    public SmartBin(String id, double fillLevel, double weight) {
        setId(id);
        setFillLevel(fillLevel);
        setWeight(weight);
        updateCollectionStatus();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Bin ID cannot be empty");
        }
        this.id = id;
    }

    public double getFillLevel() {
        return fillLevel;
    }

    public void setFillLevel(double fillLevel) {
        if (!Double.isFinite(fillLevel) || fillLevel < 0 || fillLevel > 100) {
            throw new IllegalArgumentException("Fill level must be between 0 and 100");
        }
        this.fillLevel = fillLevel;
        updateCollectionStatus();
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        if (!Double.isFinite(weight) || weight < 0) {
            throw new IllegalArgumentException("Weight cannot be negative");
        }
        this.weight = weight;
        updateCollectionStatus();
    }

    /**
     * Checks whether this bin has reached a collection threshold.
     *
     * @return true if the fill level or weight has reached its threshold
     */

    public boolean isNeedsCollection() {
        return needsCollection;
    }

    private void updateCollectionStatus() {
        needsCollection = fillLevel >= 80 || weight >= 48;
    }
}
