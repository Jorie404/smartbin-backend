package fr.mines.smartbin;

import java.util.Collection;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/bins")
public class SmartBinController {

    private final SmartBinService service;

    public SmartBinController(SmartBinService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SmartBin create(@RequestBody SmartBin bin) {
        try {
            return service.create(bin);
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }

    @GetMapping
    public Collection<SmartBin> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public SmartBin findById(@PathVariable String id) {
        try {
            return service.findById(id);
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public SmartBin update(@PathVariable String id, @RequestBody SmartBin bin) {
        try {
            return service.update(id, bin);
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }
}
