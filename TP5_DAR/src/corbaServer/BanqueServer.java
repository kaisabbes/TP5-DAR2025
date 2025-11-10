package corbaServer;

import servicePackage.BanqueImpl;
import corbaBanque.IBanqueRemote;
import corbaBanque.IBanqueRemoteHelper;
import org.omg.CORBA.ORB;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;
import javax.naming.Context;
import javax.naming.InitialContext;
import java.util.Hashtable;

public class BanqueServer {

    public static void main(String[] args) {
        try {
            // a. initialiser l’ORB
            ORB orb = ORB.init(args, null);
            System.out.println("ORB initialisé.");

            // b. initialiser l'adaptateur d'objets (POA)
            POA rootpoa = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
            rootpoa.the_POAManager().activate();
            System.out.println("RootPOA et POAManager activés.");

            // c. configurer l’annuaire JNDI
            Hashtable<String, String> env = new Hashtable<>();
            env.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.cosnaming.CNCtxFactory");
            env.put(Context.PROVIDER_URL, "iiop://localhost:900");
            Context ctx = new InitialContext(env);
            System.out.println("InitialContext JNDI créé.");

            // d. créer le servant (BanqueImpl),
            BanqueImpl servant = new BanqueImpl();

            // e. enregistrer sa référence pour la rendre disponible dans l’ORB
            org.omg.CORBA.Object ref = rootpoa.servant_to_reference(servant);
            IBanqueRemote href = IBanqueRemoteHelper.narrow(ref);
            System.out.println("Servant référencé auprès du POA.");
            ctx.rebind("BanqueService", href);
            System.out.println("Servant enregistré dans JNDI sous le nom 'BanqueService'.");

            // f. mettre l’ORB en attente de requêtes des clients
            System.out.println("Serveur prêt ; ORB en attente...");
            orb.run();

        } catch (Exception e) {
            System.err.println("Erreur serveur CORBA : " + e.getMessage());
            e.printStackTrace();
        }
    }
}