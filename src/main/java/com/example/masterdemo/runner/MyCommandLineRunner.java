package com.example.masterdemo.runner;

import com.example.masterdemo.mapper.AccountRecordMapper;
import com.example.masterdemo.model.*;
import com.example.masterdemo.service.CSVReadWriteService;
import com.example.masterdemo.service.ReviewService;
import com.example.masterdemo.util.DeDuplicator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Component
public class MyCommandLineRunner implements CommandLineRunner {

    @Autowired
    private final CSVReadWriteService csv;

    @Autowired
    private final DeDuplicator deDuplicator;

    @Autowired
    private final ReviewService reviewService;

    public MyCommandLineRunner(CSVReadWriteService csv, DeDuplicator deDuplicator, ReviewService reviewService) {
        this.csv = csv;
        this.deDuplicator = deDuplicator;
        this.reviewService = reviewService;
    }

    @Override
    public void run(String... args) {
        //List<UserOutput> out = csv.readCSV("data/hr.csv", User.class).stream()
        //        .map(u -> new UserOutput(u.getEmail(), u.getFullName()))
         //       .toList();

        //System.out.println("Read the csv file and converted to UserOutput objects");
        //System.out.println(out.toString());
        //csv.writeCSV("data/output/report.csv", out);
        //System.out.println("rows: " + out.size());

        System.out.println("starting loading csv to memory.....");
        List<AccountRecord> allEntries = load("data");
        List<AccountRecord> uniqueEntries = deDuplicator.merge(allEntries);

        for(AccountRecord record : uniqueEntries) {
            System.out.println("Record-- "+record);
            System.out.println("    ");
        }

        List<Finding> findings = reviewService.review(uniqueEntries, LocalDate.now());


        csv.writeCSV("data/output/findings.csv",findings);

    }

    public List<AccountRecord> load(String dir)
    {
        List<AccountRecord> all = new ArrayList<>();
        csv.readCSV(dir+"/hr.csv", HrRow.class).forEach(h-> all.add(AccountRecordMapper.fromHr(h)));
        csv.readCSV(dir+"/github.csv", GithubRow.class).forEach(g->all.add(AccountRecordMapper.fromGithub(g)));
        csv.readCSV(dir+"/google.csv", GoogleRow.class).forEach(g->all.add(AccountRecordMapper.fromGoogle(g)));
        csv.readCSV(dir+"/slack.csv", SlackRow.class).forEach(s -> all.add(AccountRecordMapper.fromSlack(s)));

        System.out.println("CSV File loaded successfully");
        return all;
    }

}
