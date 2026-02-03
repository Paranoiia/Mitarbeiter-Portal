package com.firma.mitarbeiter_portal;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.ArrayList;

@CrossOrigin(origins = "http://localhost:5173")

@RestController
public class PortalController {

    private List<Mitarbeiter> personal = new ArrayList<>();

    public PortalController() {
        personal.add(new Entwickler("Lukas", 4500.0, "Java"));
        personal.add(new Manager("Sarah", 7000.0, 50000.0));
        personal.add(new Manager("Steven", 4900.0, 240000.0));
    }

    @GetMapping("/alle-mitarbeiter")
    public List<Mitarbeiter> alleMitarbeiter() {
        return personal;
    }

    @GetMapping("/suche")
    public Mitarbeiter sucheMitarbeiter(@RequestParam String name) {
        for (Mitarbeiter m : personal) {
            if (m.getName().equalsIgnoreCase(name)) {
                return m;
            }
        }
        return null;
    }

    @GetMapping("/erhoehen")
    public Mitarbeiter erhoehenMitarbeiter(@RequestParam String name) {
        for (Mitarbeiter m : personal) {
            if (m.getName().equalsIgnoreCase(name)) {
                m.gehaltErhoehen();
                return m;
            }
        }
        return null;
    }
    @GetMapping("/top-verdiener")
    public List<Mitarbeiter> topVerdiener(@RequestParam double minGehalt) {
        List<Mitarbeiter> topVerdiener = new ArrayList<>();
        for (Mitarbeiter m : personal) {
            if (m.getMonatsGehalt() >= minGehalt) {
                topVerdiener.add(m);
            }
        }
        return topVerdiener;
    }

    @GetMapping("/neuer-Entwickler")
    public Mitarbeiter neuerEntwickler(@RequestParam String name, @RequestParam double monatsGehalt, @RequestParam String progSprache) {
        Entwickler neuerKollege = new Entwickler(name, monatsGehalt, progSprache);
        personal.add((neuerKollege));
        return neuerKollege;
    }
    @GetMapping("/feuern")
    public List<Mitarbeiter> feuern(@RequestParam String name) {
        personal.removeIf(m -> m.getName().equalsIgnoreCase(name));
        return personal;
    }

    @GetMapping("/")
    public String index() {
        return "Das Backend läuft! Bereit für die Mitarbeiter-Verwaltung.";
    }

    @GetMapping("/status")
    public String gibStatus() {
        return "System online";
    }

    @GetMapping("/entwickler-test")
    public Mitarbeiter getEntwickler() {
Entwickler e = new Entwickler("Max", 5000.0, "Java");
return e;
    }

    ;
}
