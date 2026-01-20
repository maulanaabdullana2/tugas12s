package com.tugas.java.controller;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

import com.tugas.java.model.dto.PegawaiDto;
import com.tugas.java.model.entity.Pegawai;
import com.tugas.java.service.PegawaiService;

import jakarta.validation.Valid;

import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestTemplate;
import org.springframework.data.domain.Sort;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Controller
@RequiredArgsConstructor
public class PegawaiController {

    private final PegawaiService pegawaiService;
    private final RestTemplate restTemplate = new RestTemplate();

    @ModelAttribute("daftarNegara")
    public List<String> getCountries() {
        try {
            String url = "https://restcountries.com/v3.1/all?fields=name";
            List<Map<String, Object>> response = restTemplate.getForObject(url, List.class);

            if (response != null) {
                return response.stream()
                        .map(country -> (String) ((Map<String, Object>) country.get("name")).get("common"))
                        .sorted()
                        .collect(Collectors.toList());
            }
        } catch (Exception e) {
            System.err.println("Gagal mengambil data negara: " + e.getMessage());
        }
        return Arrays.asList("Indonesia", "Malaysia", "Singapura", "Thailand", "Vietnam");
    }

    @GetMapping({ "/", "/page/{page}" })
    public String index(Model model,
            @PathVariable(required = false) Integer page,
            @RequestParam(value = "keyword", required = false) String keyword) {
        int displayPage = (page == null || page < 1) ? 1 : page;
        Pageable pageable = PageRequest.of(displayPage - 1, 5, Sort.by("namaLengkap").ascending());

        Page<PegawaiDto> pegawaiPage;
        if (keyword != null && !keyword.trim().isEmpty()) {
            pegawaiPage = pegawaiService.searchByName(keyword, pageable);
            model.addAttribute("keyword", keyword);
        } else {
            pegawaiPage = pegawaiService.findAll(pageable);
        }
        model.addAttribute("pegawais", pegawaiPage.getContent());
        model.addAttribute("currentPage", displayPage);
        model.addAttribute("totalPages", pegawaiPage.getTotalPages());

        return "index";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("pegawai", new Pegawai());
        return "pegawai/add";
    }

    @GetMapping("/delete/{nik}")
    public String delete(@PathVariable String nik) {
        pegawaiService.delete(nik);
        return "redirect:/";
    }

    @PostMapping("/save")
    public String save(
            @Valid @ModelAttribute("pegawai") PegawaiDto pegawaiDto,
            BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            return "pegawai/add";
        }

        pegawaiService.save(pegawaiDto);
        return "redirect:/";
    }

    @GetMapping("/edit/{nik}")
    public String editFrom(@PathVariable String nik, Model model) {
        pegawaiService.findById(nik);
        model.addAttribute("pegawai", pegawaiService.findById(nik));
        return "pegawai/edit";
    }

    @PostMapping("/update/{nik}")
    public String update(
            @PathVariable String nik,
            @Valid @ModelAttribute("pegawai") PegawaiDto pegawaiDto,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            return "pegawai/edit";
        }

        pegawaiService.update(nik, pegawaiDto);
        return "redirect:/";
    }

}
