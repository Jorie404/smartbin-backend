package fr.mines.smartbin;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * Stores smart bins and provides basic operations for them.
 */
@Service
public class SmartBinService {

    private static final Logger logger =
            LoggerFactory.getLogger(SmartBinService.class);

    private final Map<String, SmartBin> bins = new LinkedHashMap<>();

    /**
     * Adds a bin if its ID is not already used.
     *
     * @param bin the bin to add
     * @return the added bin
     * @throws IllegalArgumentException if the ID already exists
     */
    public SmartBin create(SmartBin bin) {
        if (bins.containsKey(bin.getId())) {
            logger.warn("Cannot create bin because ID {} already exists", bin.getId());
            throw new IllegalArgumentException("Bin ID already exists");
        }
        bins.put(bin.getId(), bin);
        logger.info("Created bin {}", bin.getId());
        return bin;
    }

    /**
     * Returns all bins currently stored in this service.
     *
     * @return the stored bins
     */
    public Collection<SmartBin> findAll() {
        logger.trace("Listing all smart bins");
        return bins.values();
    }

    /**
     * Finds a bin by its ID.
     *
     * @param id the ID of the bin
     * @return the bin with this ID
     * @throws IllegalArgumentException if no bin has this ID
     */
    public SmartBin findById(String id) {
        logger.debug("Looking up bin {}", id);
        SmartBin bin = bins.get(id);
        if (bin == null) {
            logger.error("Bin {} was not found", id);
            throw new IllegalArgumentException("Bin not found: " + id);
        }
        return bin;
    }

    /**
     * Updates the fill level and weight of an existing bin.
     *
     * @param id the ID of the bin to update
     * @param updatedBin the bin with the new values
     * @return the updated bin
     * @throws IllegalArgumentException if no bin has this ID
     */
    public SmartBin update(String id, SmartBin updatedBin) {
        SmartBin bin = findById(id);
        bin.setFillLevel(updatedBin.getFillLevel());
        bin.setWeight(updatedBin.getWeight());
        logger.info("Updated bin {}", id);
        return bin;
    }
}
