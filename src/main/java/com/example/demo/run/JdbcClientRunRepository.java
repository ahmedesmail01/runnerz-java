package com.example.demo.run;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import jakarta.annotation.PostConstruct;

@Repository
public class JdbcClientRunRepository {
    // private List<Run> runs = new ArrayList<>();

    private static final Logger log = LoggerFactory.getLogger(JdbcClientRunRepository.class);
    private final JdbcClient jdbcClient;

    public JdbcClientRunRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    };

    public List<Run> findAll() {
        return jdbcClient.sql("select * from run").query(Run.class).list();
    };

    public Optional<Run> findById(Integer id) {
        try {
            return jdbcClient.sql("select * from run where id = :id")
                    .param("id", id)
                    .query(Run.class)
                    .optional();
        } catch (Exception e) {
            log.error("Error finding run by id: {}", id, e);
            e.printStackTrace();
            return Optional.empty();
        }
    }

    // @PostConstruct
    // private void init() {
    // runs.add(new Run(1, "first run", LocalDateTime.now(),
    // LocalDateTime.now().plus(1, ChronoUnit.HOURS), 5,
    // Location.INDOOR));
    // runs.add(new Run(2, "second run", LocalDateTime.now(),
    // LocalDateTime.now().plus(1, ChronoUnit.HOURS), 10,
    // Location.OUTDOOR));
    // };

    void create(Run run) {
        try {
            var updated = jdbcClient.sql(
                    "insert into run(id, title, started_on, completed_on, miles, location) values(:id, :title, :startedOn, :completedOn, :miles, :location)")
                    .param("id", run.id())
                    .param("title", run.title())
                    .param("startedOn", run.startedOn())
                    .param("completedOn", run.completedOn())
                    .param("miles", run.miles())
                    .param("location", run.location().toString())
                    .update();
            org.springframework.util.Assert.state(updated == 1, "Failed to insert run: " + run.title());
        } catch (Exception e) {
            log.error("Error inserting run into database: {}", run, e);
            throw new RuntimeException("Failed to insert run", e);
        }
    }

    // void update(Run run, Integer id) {
    // Optional<Run> existedRun = findById(id);
    // if (existedRun.isPresent()) {
    // runs.set(runs.indexOf(existedRun.get()), run);
    // }
    // };

    // void delete(Integer id) {
    // Optional<Run> existedRun = findById(id);
    // if(existedRun.isPresent()){
    // runs.remove(existedRun.get());
    // }else{
    // throw new RunNotFoundException();
    // }
    // }
}
