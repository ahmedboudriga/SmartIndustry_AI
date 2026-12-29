package com.example.smartindustry_ai.tools;

import com.example.smartindustry_ai.entity.*;
import com.example.smartindustry_ai.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class MaintenanceTools {

    private final MachineRepository machines;
    private final TechnicienRepository techniciens;
    private final InterventionRepository interventions;
    private final PanneRepository pannes;
    private final PieceRechangeRepository pieces;

    @McpTool(name = "lister_machines",
            description = """
            Liste les machines industrielles enregistrées dans la base de données (code, nom, type, \
            localisation, statut, date d'installation). Peut filtrer par statut : DISPONIBLE, EN_PANNE ou EN_MAINTENANCE. \
            À utiliser pour : 'quelles machines sont disponibles ?', 'quelles machines sont en panne ?', 'liste des machines'. \
            Ne sert PAS à expliquer comment réparer ou entretenir une machine (utiliser la documentation pour cela).""")
    public List<Machine> listerMachines(
            @McpToolParam(description = "Statut à filtrer : DISPONIBLE, EN_PANNE ou EN_MAINTENANCE. Laisser vide pour toutes les machines.",
                    required = false) String statut) {
        log.info("[OUTIL MCP] lister_machines(statut={})", statut);
        if (statut == null || statut.isBlank()) {
            return machines.findAll();
        }
        try {
            return machines.findByStatut(StatutMachine.valueOf(statut.trim().toUpperCase()));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Statut invalide : " + statut
                    + ". Valeurs possibles : DISPONIBLE, EN_PANNE, EN_MAINTENANCE");
        }
    }

    @McpTool(name = "get_machine",
            description = """
            Retourne les informations d'une machine précise à partir de son code (ex : M01) : nom, type, \
            localisation, statut, date d'installation. À utiliser quand l'utilisateur parle d'une machine par son code.""")
    public Object getMachine(
            @McpToolParam(description = "Code de la machine, par exemple M01") String codeMachine) {
        log.info("[OUTIL MCP] get_machine(codeMachine={})", codeMachine);
        return machines.findByCode(codeMachine.trim().toUpperCase())
                .<Object>map(m -> m)
                .orElse("Aucune machine trouvée avec le code " + codeMachine);
    }

    @McpTool(name = "derniere_intervention",
            description = """
            Retourne la dernière intervention de maintenance réalisée sur une machine (date, type, description, durée) \
            avec le technicien qui l'a effectuée. À utiliser pour : 'qui a fait la dernière maintenance de M01 ?'.""")
    public Object derniereIntervention(
            @McpToolParam(description = "Code de la machine, par exemple M01") String codeMachine) {
        log.info("[OUTIL MCP] derniere_intervention(codeMachine={})", codeMachine);
        return interventions.findFirstByMachine_CodeOrderByDateInterventionDesc(codeMachine.trim().toUpperCase())
                .<Object>map(i -> i)
                .orElse("Aucune intervention enregistrée pour la machine " + codeMachine);
    }

    @McpTool(name = "historique_interventions",
            description = """
            Retourne l'historique complet des interventions (préventives et correctives) d'une machine, \
            de la plus récente à la plus ancienne, avec les techniciens. À utiliser pour : 'quelles interventions \
            a subi M01 ?', ou pour préparer un diagnostic basé sur le passé de la machine.""")
    public List<Intervention> historiqueInterventions(
            @McpToolParam(description = "Code de la machine, par exemple M01") String codeMachine) {
        log.info("[OUTIL MCP] historique_interventions(codeMachine={})", codeMachine);
        return interventions.findByMachine_CodeOrderByDateInterventionDesc(codeMachine.trim().toUpperCase());
    }

    @McpTool(name = "historique_pannes",
            description = """
            Retourne l'historique des pannes d'une machine : code d'erreur, date, gravité, cause constatée, \
            solution appliquée, résolue ou non. À utiliser pour un diagnostic : 'quelles pannes a eue M01 ?'.""")
    public List<Panne> historiquePannes(
            @McpToolParam(description = "Code de la machine, par exemple M01") String codeMachine) {
        log.info("[OUTIL MCP] historique_pannes(codeMachine={})", codeMachine);
        return pannes.findByMachine_CodeOrderByDatePanneDesc(codeMachine.trim().toUpperCase());
    }

    @McpTool(name = "pannes_par_code_erreur",
            description = """
            Retourne toutes les fois où un code d'erreur donné (ex : E102) est apparu sur les machines de l'usine, \
            avec la cause et la solution appliquée à l'époque. À utiliser pour savoir si une erreur est déjà arrivée. \
            Ne donne PAS la procédure officielle de réparation (elle se trouve dans la documentation).""")
    public List<Panne> pannesParCodeErreur(
            @McpToolParam(description = "Code d'erreur, par exemple E102") String codeErreur) {
        log.info("[OUTIL MCP] pannes_par_code_erreur(codeErreur={})", codeErreur);
        return pannes.findByCodeErreur(codeErreur.trim().toUpperCase());
    }

    @McpTool(name = "pieces_de_rechange",
            description = """
            Retourne les pièces de rechange associées à une machine : référence, nom, quantité en stock, prix unitaire. \
            À utiliser pour : 'avons-nous un joint pour M01 ?', 'quel est le stock de pièces de M02 ?'.""")
    public List<PieceRechange> piecesDeRechange(
            @McpToolParam(description = "Code de la machine, par exemple M01") String codeMachine) {
        log.info("[OUTIL MCP] pieces_de_rechange(codeMachine={})", codeMachine);
        return pieces.findByMachine_Code(codeMachine.trim().toUpperCase());
    }

    @McpTool(name = "lister_techniciens",
            description = "Liste les techniciens de maintenance (nom, prénom, spécialité, téléphone).")
    public List<Technicien> listerTechniciens() {
        log.info("[OUTIL MCP] lister_techniciens()");
        return techniciens.findAll();
    }
}