package rmiServer;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

import rmiService.BanqueImpl;

public class BanqueServer {
    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099);
            BanqueImpl service = new BanqueImpl();
            Naming.rebind("rmi://localhost:1099/BanqueService", service);
            System.out.println("Serveur Banque pret (Naming) sur le port 1099.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
