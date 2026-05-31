package com.example.demo.run;

import java.util.List;
import java.util.Optional;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
// import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/api/runs")
public class RunController {

    private final RunRepository runRepository;

    public RunController(RunRepository runRepository) {
        this.runRepository = runRepository;

    }

    @GetMapping("")
    public List<Run> getMethodName() {
        return runRepository.findAll();
    }

    @GetMapping("/{id}")
    public Run getById(@PathVariable Integer id) {
        Optional<Run> run = runRepository.findById(id);
        if (run.isEmpty()) {
            throw new RunNotFoundException();
        }
        return run.get();
    }

    // post
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("")
    void create(@Valid @RequestBody Run run) {
        runRepository.save(run);
    }

    // put
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PutMapping("/{id}")
    void update(@Valid @RequestBody Run run, @PathVariable Integer id) {
        if (!runRepository.existsById(id)) {
            throw new RunNotFoundException();
        }
        Run updatedRun = new Run(
                id,
                run.title(),
                run.startedOn(),
                run.completedOn(),
                run.miles(),
                run.location(),
                runRepository.findById(id).map(Run::version).orElse(null));
        runRepository.save(updatedRun);
    }

    // delete
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    void delete(@PathVariable Integer id) {
        if (!runRepository.existsById(id)) {
            throw new RunNotFoundException();
        }
        runRepository.deleteById(id);
    }

    @GetMapping("/location/{location}")
    List<Run> getByLocation(@PathVariable Location location) {
        return runRepository.findByLocation(location);
    }

    // @GetMapping("/hello")
    // String hello() {
    // return "Hello World from the controller by the get mapping";
    // };

}
