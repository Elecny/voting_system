package com.voting.vote.controller;

import com.voting.vote.model.Brand;
import com.voting.vote.service.VoteService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
public class VoteController {

    private final VoteService voteService;

    public VoteController(VoteService voteService) {
        this.voteService = voteService;
    }

    @GetMapping("/")
    public String index(Model model) {
        List<Brand> brands = voteService.getAllBrands();
        long totalVotes = voteService.getTotalVotes();
        model.addAttribute("brands", brands);
        model.addAttribute("totalVotes", totalVotes);
        return "index";
    }

    @GetMapping("/results")
    public String results(Model model) {
        List<Brand> brands = voteService.getBrandsByVoteCountDesc();
        long totalVotes = voteService.getTotalVotes();
        Brand topBrand = brands.isEmpty() ? null : brands.get(0);
        model.addAttribute("brands", brands);
        model.addAttribute("totalVotes", totalVotes);
        model.addAttribute("topBrand", topBrand);
        return "results";
    }

    @PostMapping("/api/vote/{brandId}")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> vote(@PathVariable Long brandId) {
        Brand brand = voteService.vote(brandId);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("brandId", brand.getId());
        response.put("brandName", brand.getName());
        response.put("voteCount", brand.getVoteCount());
        response.put("totalVotes", voteService.getTotalVotes());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/api/brands")
    @ResponseBody
    public ResponseEntity<List<Brand>> getBrands() {
        return ResponseEntity.ok(voteService.getBrandsByVoteCountDesc());
    }

    @GetMapping("/api/chart-data")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getChartData() {
        List<Brand> brands = voteService.getBrandsByVoteCountDesc();
        long totalVotes = voteService.getTotalVotes();

        List<String> names = new ArrayList<>();
        List<Integer> votes = new ArrayList<>();
        List<Double> percentages = new ArrayList<>();

        for (Brand brand : brands) {
            names.add(brand.getName());
            votes.add(brand.getVoteCount());
            percentages.add(totalVotes > 0 ? Math.round((double) brand.getVoteCount() / totalVotes * 1000.0) / 10.0 : 0.0);
        }

        Map<String, Object> data = new LinkedHashMap<>();
        data.put("names", names);
        data.put("votes", votes);
        data.put("percentages", percentages);
        data.put("totalVotes", totalVotes);

        return ResponseEntity.ok(data);
    }
}