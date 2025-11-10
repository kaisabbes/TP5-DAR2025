package corbaClient;

import corbaBanque.IBanqueRemote;
import corbaBanque.IBanqueRemoteHelper;
import corbaBanque.Compte;
import javax.naming.Context;
import javax.naming.InitialContext;
import java.util.Properties;

public class BanqueClient {
    public static void main(String[] args) {
        try {
            // a. Charger les propriétés JNDI
            Properties props = new Properties();
            props.load(BanqueClient.class.getResourceAsStream("/jndi.properties"));
            Context ctx = new InitialContext(props);
            System.out.println("Contexte JNDI initialisé.");

            // b. Récupérer la référence distante depuis le service de noms
            Object objRef = ctx.lookup("BanqueService");
            System.out.println("Référence de service récupérée depuis JNDI.");

            // c. Convertir la référence vers IBanqueRemote via le Helper (stub)
            IBanqueRemote banque = IBanqueRemoteHelper.narrow((org.omg.CORBA.Object) objRef);
            System.out.println("Stub CORBA IBanqueRemote obtenu.");

            // d. Appels distants sur le serveur

            Compte c1 = new Compte();
            c1.code = 104;
            c1.solde = 250.0f;
            banque.creerCompte(c1);
            banque.verser(200.0f, 104);
            banque.retirer(100.0f, 104);
            Compte c2 = new Compte();
            c2.code = 105;
            c2.solde = 250.0f;
            banque.creerCompte(c2);
            banque.verser(110.0f, 105);
            banque.retirer(40.0f, 105);
            System.out.println("Détails compte : code=" + c2.code + ", solde=" + c2.solde);

            // Consulter tous les comptes
            Compte[] comptes = banque.getComptes();
            System.out.println("\n Liste des comptes :");
            for (Compte cp : comptes) {
                System.out.println(" Code: " + cp.code + ", Solde: " + cp.solde);
            }

            // Conversion Euro to Dinar
            float montant = 100f;
            double enDT = banque.conversion(montant);
            System.out.println(montant + " € = " + enDT + " DT");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
