package servicePackage;

import corbaBanque.Compte;
import corbaBanque.IBanqueRemotePOA;
import java.util.*;

public class BanqueImpl extends IBanqueRemotePOA {

    private final Map<Integer, Compte> comptes = new HashMap<>();
    @Override
    public void creerCompte(Compte cpte) {
        comptes.put(cpte.code, cpte);
        System.out.println("Compte créé: code=" + cpte.code + ", solde=" + cpte.solde);
    }
    @Override
    public void verser(float mt, int code) {
        Compte c = comptes.get(code);
        if (c != null) {
            c.solde += mt;
            System.out.println("Versement: +" + mt + " . compte " + code + " , solde=" + c.solde);
        } else {
            System.out.println("Compte " + code + " introuvable pour versement.");
        }
    }
    @Override
    public void retirer(float mt, int code) {
        Compte c = comptes.get(code);
        if (c != null) {
            if (mt <= c.solde) {
                c.solde -= mt;
                System.out.println("Retrait: -" + mt + " . compte " + code + " , solde=" + c.solde);
            } else {
                System.out.println("Retrait refusé: montant " + mt + " supérieur au solde ");
            }
        } else {
            System.out.println("Compte " + code + " introuvable pour retrait.");
        }
    }
    @Override
    public Compte getCompte(int code) {
        return comptes.get(code);
    }
    @Override
    public Compte[] getComptes() {
        Collection<Compte> values = comptes.values();
        for (Compte c : values) {
            System.out.println(" Compte " + c.code + ": solde=" + c.solde);
        }
        return values.toArray(new Compte[0]);
    }
    @Override
    public double conversion(float mt) {
        return mt * 3.3;
    }
}