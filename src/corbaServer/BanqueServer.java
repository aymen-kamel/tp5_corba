package corbaServer;

import corbaBanque.*;
import service.BanqueImpl;
import org.omg.CORBA.*;
import org.omg.CosNaming.*;
import org.omg.PortableServer.*;
import org.omg.PortableServer.POA;
import java.util.Properties;

public class BanqueServer {
    public static void main(String[] args) {
        try {
            // a. Charger les propriétés JNDI
            Properties props = new Properties();
            props.load(BanqueServer.class.getResourceAsStream("/jndi.properties"));

            // b. Initialiser ORB
            ORB orb = ORB.init(args, props);

            // c. Récupérer le RootPOA et activer le POAManager
            POA rootpoa = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
            rootpoa.the_POAManager().activate();

            // d. Créer le servant
            BanqueImpl banqueImpl = new BanqueImpl();

            // e. Enregistrer la référence CORBA
            org.omg.CORBA.Object ref = rootpoa.servant_to_reference(banqueImpl);
            IBanqueRemote href = IBanqueRemoteHelper.narrow(ref);

            // f. Enregistrer dans le Naming Service
            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);

            String nomService = "BanqueService";
            NameComponent[] path = ncRef.to_name(nomService);
            ncRef.rebind(path, href);

            System.out.println("🏦 Serveur CORBA prêt et enregistré sous le nom : " + nomService);

            // g. Mettre l’ORB en attente de requêtes
            orb.run();

        } catch (Exception e) {
            System.err.println("❌ Erreur dans le serveur CORBA : ");
            e.printStackTrace();
        }
    }
}
