package com.example.smartindustry_ai.config;

import com.example.smartindustry_ai.entity.*;
import com.example.smartindustry_ai.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {
    private final MachineRepository machines;
    private final TechnicienRepository techniciens;
    private final InterventionRepository interventions;
    private final PanneRepository pannes;
    private final PieceRechangeRepository pieces;

    @Override
    public void run(String... args) {
        if (machines.count() > 0) return;

        Machine m1 = machine("M01", "Presse hydraulique PH-200", "Presse", "Atelier A", StatutMachine.DISPONIBLE, "2021-03-15");
        Machine m2 = machine("M02", "Convoyeur à bande CB-50", "Convoyeur", "Atelier A", StatutMachine.EN_MAINTENANCE, "2020-06-01");
        Machine m3 = machine("M03", "Robot soudeur RS-6", "Robot", "Atelier B", StatutMachine.EN_PANNE, "2022-09-20");
        Machine m4 = machine("M04", "Compresseur d'air CA-30", "Compresseur", "Local technique", StatutMachine.DISPONIBLE, "2019-11-10");

        Technicien t1 = technicien("Ben Ali", "Karim", "Hydraulique", "20111222");
        Technicien t2 = technicien("Trabelsi", "Sana", "Automatisme", "20333444");
        Technicien t3 = technicien("Gharbi", "Mehdi", "Mécanique", "20555666");

        intervention(m1, t1, "PREVENTIVE", "2026-10-05", "Changement huile hydraulique et filtres", 2.5);
        intervention(m1, t3, "CORRECTIVE", "2026-11-20", "Remplacement joint de vérin après fuite", 4.0);
        intervention(m2, t3, "PREVENTIVE", "2026-12-01", "Contrôle tension de la bande", 1.5);
        intervention(m3, t2, "CORRECTIVE", "2026-12-12", "Diagnostic erreur communication automate", 3.0);
        intervention(m4, t1, "PREVENTIVE", "2026-09-15", "Purge du réservoir et contrôle pressostat", 1.0);

        panne(m1, "E101", "Pression hydraulique basse", "2026-11-19", "MOYENNE", "Fuite au niveau du joint du vérin", "Remplacement du joint", true);
        panne(m1, "E102", "Surchauffe moteur", "2026-08-02", "CRITIQUE", "Ventilateur encrassé", "Nettoyage du ventilateur", true);
        panne(m3, "E310", "Erreur de communication automate", "2026-12-11", "CRITIQUE", "Câble réseau défectueux", "En cours", false);

        piece(m1, "JNT-PH200-01", "Joint de vérin", 8, 45.0);
        piece(m1, "FLT-PH200-02", "Filtre à huile", 5, 30.0);
        piece(m2, "BND-CB50-01", "Bande transporteuse", 2, 380.0);
        piece(m3, "CAB-RS6-01", "Câble réseau industriel", 6, 25.0);
    }

    private Machine machine(String code, String nom, String type, String loc, StatutMachine s, String date) {
        Machine m = new Machine();
        m.setCode(code); m.setNom(nom); m.setType(type); m.setLocalisation(loc);
        m.setStatut(s); m.setDateInstallation(LocalDate.parse(date));
        return machines.save(m);
    }

    private Technicien technicien(String nom, String prenom, String spec, String tel) {
        Technicien t = new Technicien();
        t.setNom(nom); t.setPrenom(prenom); t.setSpecialite(spec); t.setTelephone(tel);
        return techniciens.save(t);
    }

    private void intervention(Machine m, Technicien t, String type, String date, String desc, double h) {
        Intervention i = new Intervention();
        i.setMachine(m); i.setTechnicien(t); i.setType(type);
        i.setDateIntervention(LocalDate.parse(date)); i.setDescription(desc); i.setDureeHeures(h);
        interventions.save(i);
    }

    private void panne(Machine m, String code, String desc, String date, String gravite,
                       String cause, String solution, boolean resolue) {
        Panne p = new Panne();
        p.setMachine(m); p.setCodeErreur(code); p.setDescription(desc);
        p.setDatePanne(LocalDate.parse(date)); p.setGravite(gravite);
        p.setCause(cause); p.setSolutionAppliquee(solution); p.setResolue(resolue);
        pannes.save(p);
    }

    private void piece(Machine m, String ref, String nom, int qte, double prix) {
        PieceRechange p = new PieceRechange();
        p.setMachine(m); p.setReference(ref); p.setNom(nom);
        p.setQuantiteStock(qte); p.setPrixUnitaire(prix);
        pieces.save(p);
    }
}