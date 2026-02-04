package com.belov.motopragmat.Controller;


import com.belov.motopragmat.Model.Service;
import com.belov.motopragmat.Model.Specialist;
import com.belov.motopragmat.Service.ServiceService;
import com.belov.motopragmat.Service.SpecialistService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final ServiceService serviceService;
    private final SpecialistService specialistService;

    public AdminController(ServiceService serviceService, SpecialistService specialistService) {
        this.serviceService = serviceService;
        this.specialistService = specialistService;
    }

    @GetMapping("/services")
    public String viewServices(Model model) {
        model.addAttribute("services", serviceService.findAllServices());
        return "admin/services";
    }

    @GetMapping("/add-service")
    public String addServiceForm(Model model) {
        model.addAttribute("service", new Service());
        return "admin/add-service";
    }

    @PostMapping("/add-service")
    public String addService(@ModelAttribute Service service) {
        serviceService.saveService(service);
        return "redirect:/admin/services";
    }

    @GetMapping("/specialists")
    public String viewSpecialists(Model model) {
        model.addAttribute("specialists", specialistService.findAllSpecialists());
        return "admin/specialists";
    }

    @GetMapping("/add-specialist")
    public String addSpecialistForm(Model model) {
        model.addAttribute("specialist", new Specialist());
        return "admin/add-specialist";
    }

    @PostMapping("/add-specialist")
    public String addSpecialist(@ModelAttribute Specialist specialist) {
        specialistService.saveSpecialist(specialist);
        return "redirect:/admin/specialists";
    }
}
