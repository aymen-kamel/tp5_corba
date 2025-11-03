package corbaClient;

import corbaBanque.*; // Pour accéder à IBanqueRemote, Compte, etc.
import org.omg.CORBA.*;
import org.omg.CosNaming.*; // Pour le service de nommage CORBA
import org.omg.CosNaming.NamingContextPackage.*;

public class BanqueClient {

    public static void main(String[] args) {
        try {
            // a. Initialisation de l’ORB (Object Request Broker)
            ORB orb = ORB.init(args, null);

            // b. Récupérer le contexte de nommage (service de noms CORBA)
            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);

            // c. Récupérer la référence distante (objet serveur enregistré)
            String nomService = "BanqueService"; // Doit correspondre au nom utilisé dans le serveur
            IBanqueRemote banqueRef = IBanqueRemoteHelper.narrow(ncRef.resolve_str(nomService));

            // d. Appeler les méthodes distantes
            System.out.println("=== Test du Service Banque CORBA ===");

            // Créer un compte
            Compte c1 = new Compte(1, 500.0f);
            banqueRef.creerCompte(c1);
            System.out.println("Compte créé : code=" + c1.code + ", solde=" + c1.solde);

            // Verser de l’argent
            banqueRef.verser(200.0f, 1);
            System.out.println("Versement de 200 DT effectué sur le compte 1");

            // Retirer de l’argent
            boolean res = banqueRef.retirer(100.0f, 1);
            if (res)
                System.out.println("Retrait de 100 DT effectué avec succès !");
            else
                System.out.println("Échec du retrait (solde insuffisant)");

            // Consulter un compte
            Compte c = banqueRef.getCompte(1);
            System.out.println("Compte récupéré : code=" + c.code + ", solde=" + c.solde);

            // Conversion de devise
            double euro = banqueRef.conversion(1000.0f);
            System.out.println("Conversion de 1000 DT en Euro = " + euro);

            // Liste des comptes
            Compte[] comptes = banqueRef.getComptes();
            System.out.println("Liste des comptes existants :");
            for (int i = 0; i < comptes.length; i++) {
                System.out.println("→ Compte " + comptes[i].code + " | Solde : " + comptes[i].solde);
            }

            System.out.println("=== Fin du test client CORBA ===");

        } catch (Exception e) {
            System.err.println("Erreur dans le client CORBA : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
