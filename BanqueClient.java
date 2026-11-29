package rmiClient;

import java.rmi.Naming;
import java.util.Date;

import metier.Compte;
import rmiService.IBanque;

public class BanqueClient {
    public static void main(String[] args) {
        try {
            IBanque banque = (IBanque) Naming.lookup("rmi://localhost:1099/BanqueService");
            test(banque);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void test(IBanque banque) throws Exception {
        System.out.println(banque.creerCompte(new Compte(1, 1000, new Date())));
        System.out.println(banque.creerCompte(new Compte(2, 2500.5, new Date())));
        System.out.println(banque.creerCompte(new Compte(1, 300, new Date())));  // code deja existant
        System.out.println(banque.getInfoCompte(1));
        System.out.println(banque.getInfoCompte(2));
        System.out.println(banque.getInfoCompte(99));                              // compte inexistant
    }
}
