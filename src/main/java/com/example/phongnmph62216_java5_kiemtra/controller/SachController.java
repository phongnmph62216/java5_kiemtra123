package com.example.phongnmph62216_java5_kiemtra.controller;


import com.example.phongnmph62216_java5_kiemtra.entity.Sach;
import com.example.phongnmph62216_java5_kiemtra.service.SachService;
import com.example.phongnmph62216_java5_kiemtra.service.TacgiaVervice;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@Controller
public class SachController {
    private final SachService sachService;

    private final TacgiaVervice tacgiaVervice;



    @GetMapping("/sachs")
        public String bang(Model model) {
            return findPaginated(1, "masach", "asc", model);

//         List<.....> ...... = productService.getAll.....();

//          model.addAttribute(".....", .......);

//           return "view/products";

        }

         @GetMapping("/phantrang/page/{pageNo}")
             public String findPaginated(@PathVariable int pageNo , @RequestParam("sortField") String sortField,
                                         @RequestParam ("sortDir") String sortDir , Model model
                                         ){
                 int pageSize = 1;

                 Page<Sach> page = sachService.findPaginated(pageNo, pageSize, sortField, sortDir);
                 List<Sach> sachs = page.getContent();
         //        send data to view
                 model.addAttribute("currentPage", pageNo);
                 model.addAttribute("totalPages", page.getTotalPages());
                 model.addAttribute("totalItems", page.getTotalElements());
                 model.addAttribute("sortField", sortField);
                 model.addAttribute("pageSize", pageSize);
                 model.addAttribute("sortDir", sortDir);
                 model.addAttribute("reverseSortDir", sortDir.equals("asc") ? "desc" : "asc");
                 model.addAttribute("sachs", sachs);

         //        view
                 return "view/sach";

             }


             @GetMapping ("/sachs/delete/{id}")
                 public String deleteProduct(@PathVariable("id") long id) {

                     // delete product
                     sachService.deleteSachById(id);

                     return "redirect:/sachs";
                 }



                   @GetMapping("/sachs/showNewForm")
                       public String showNewForm(Model model) {
                           Sach sach = new Sach();

                           model.addAttribute("sach", sach);
                           model.addAttribute("tacgias", tacgiaVervice.getAllSach());


                           return "view/new_sach";
                       }


@PostMapping("/sachs/save")
    public String save(@Valid @ModelAttribute("sach") Sach sach, BindingResult bindingResult, Model model) {

            if (bindingResult.hasErrors()) {
                model.addAttribute("tacgias", tacgiaVervice.getAllSach());
                return "view/new_sach";
            }

            sachService.saveSach(sach);

            return "redirect:/sachs";

    }

@GetMapping("/sachs/showFormForUpdate/{id}")
    public String showFormForUpdate(@PathVariable("id") long id, Model model) {

        Sach sach = sachService.getSachbyID(id);
        model.addAttribute("sach", sach);
        model.addAttribute("tacgias", tacgiaVervice.getAllSach());

        return "view/update_sach";


    }


     @PostMapping("/sachs/update/{id}")
         public String update(@PathVariable("id") long id, @Valid @ModelAttribute("sach") Sach sach, BindingResult bindingResult, Model model) {

                 if (bindingResult.hasErrors()) {
                     model.addAttribute("tacgias", tacgiaVervice.getAllSach());
                     return "view/update_sach";
                 }
                 sachService.updateSach(id, sach);
             return "redirect:/sachs";
         }


         @GetMapping("/sachs/search")
             public String search(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
                 List<Sach> sachs;
                 if (keyword != null && !keyword.trim().isEmpty()) {
                     sachs = sachService.findByNameContaining(keyword);
                     model.addAttribute("keyword", keyword);
                 } else {
         //            products = productService.getAllProducts();
                      return findPaginated(1, "masach", "asc", model);

                 }
                 model.addAttribute("sachs", sachs); //chu y phai doi
                 model.addAttribute("currentPage", 1);
                 model.addAttribute("totalPages", 1);
                 return "view/sach";
             }


@GetMapping("/sachs/sortByPrice")
    public String sortByPrice(Model model) {

        List<Sach> saches = sachService.sortByPrice();
        model.addAttribute("sachs", saches);
        return "view/sach";
    }


}
