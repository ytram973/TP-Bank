package com.tpbank.app;

import com.tpbank.model.Compte;
import com.tpbank.model.Operation;
import com.tpbank.service.BanqueService;
import java.util.Scanner;

public class ConsoleApp {
    private static BanqueService service = new BanqueService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== TP BANK SYSTEM ===");
        
        while (true) {
            System.out.println("\n1. Voir comptes client");
            System.out.println("2. Dépôt");
            System.out.println("3. Retrait");
            System.out.println("4. Historique");
            System.out.println("5. tous les comptes ");
            System.out.println("9. Quitter");

            System.out.print("Choix : ");
            
            if(scanner.hasNextInt()) {
                int choix = scanner.nextInt();
                traiterChoix(choix);
            } else {
                scanner.next(); 
            }
        }
    }

    private static void traiterChoix(int choix) {
        try {
            switch (choix) {
                case 1:
                    System.out.print("ID Client (ex: 1) : ");
                    int idC = scanner.nextInt();
                    for (Compte c : service.getComptesClient(idC)) {
                        System.out.println("- " + c.getType() + " N°" + c.getNumero() + " : " + c.getSolde() + "€");
                    }
                    break;
                case 2:
                    System.out.print("Numéro Compte : ");
                    String numD = scanner.next();
                    System.out.print("Montant : ");
                    double mtD = scanner.nextDouble();
                    service.effectuerDepot(numD, mtD);
                    System.out.println("Succès.");
                    break;
                case 3:
                    System.out.print("Numéro Compte : ");
                    String numR = scanner.next();
                    System.out.print("Montant : ");
                    double mtR = scanner.nextDouble();
                    service.effectuerRetrait(numR, mtR);
                    System.out.println("Succès.");
                    break;
                case 4:
                    System.out.print("Numéro Compte : ");
                    String numH = scanner.next();
                    for(Operation op : service.getHistorique(numH)) {
                        System.out.println(op);
                    }
                    break;
                case 5:
                    System.out.print("tous les compte : ");
                    for(Compte c :  service.getTousComptes()) {
                        System.out.println(c);
                    }
                    break;
                case 9:
                    System.exit(0);
            }
        } catch (Exception e) {
            System.out.println("ERREUR : " + e.getMessage());
        }
    }
}