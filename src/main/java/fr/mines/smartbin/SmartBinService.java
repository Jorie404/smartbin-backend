package fr.mines.smartbin;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class SmartBinService {

    private final Map<String, SmartBin> bins = new LinkedHashMap<>();

    public SmartBin create(SmartBin bin) {
        if (bins.containsKey(bin.getId())) {
            throw new IllegalArgumentException("Bin ID already exists");
        }
        bins.put(bin.getId(), bin);
        return bin;
    }

    public Collection<SmartBin> findAll() {
        return bins.values();
    }

    public SmartBin findById(String id) {
        SmartBin bin = bins.get(id);
        if (bin == null) {
            throw new IllegalArgumentException("Bin not found: " + id);
        }
        return bin;
    }

    public SmartBin update(String id, SmartBin updatedBin) {
        SmartBin bin = findById(id);
        bin.setFillLevel(updatedBin.getFillLevel());
        bin.setWeight(updatedBin.getWeight());
        return bin;
    }
}
