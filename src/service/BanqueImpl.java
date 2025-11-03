package service;

import corbaBanque.*;
import java.util.ArrayList;
import java.util.List;

public class BanqueImpl extends IBanqueRemotePOA {

    private final List<Compte> comptes = new ArrayList<>();

    @Override
    public void creerCompte(Compte cpte) {
        comptes.add(cpte);
        System.out.println("✅ Compte créé : " + cpte.code + " | Solde : " + cpte.solde);
    }

    @Override
    public void verser(float mt, int code) {
        for (Compte c : comptes) {
            if (c.code == code) {
                c.solde += mt;
                System.out.println("💰 Versement de " + mt + " DT effectué sur le compte " + code);
                return;
            }
        }
        System.out.println("⚠️ Compte " + code + " introuvable !");
    }

    @Override
    public boolean retirer(float mt, int code) {
        for (Compte c : comptes) {
            if (c.code == code) {
                if (c.solde >= mt) {
                    c.solde -= mt;
                    System.out.println("💸 Retrait de " + mt + " DT effectué sur le compte " + code);
                    return true;
                } else {
                    System.out.println("❌ Solde insuffisant pour le compte " + code);
                    return false;
                }
            }
        }
        System.out.println("⚠️ Compte " + code + " introuvable !");
        return false;
    }

    @Override
    public Compte getCompte(int code) {
        for (Compte c : comptes) {
            if (c.code == code) {
                return c;
            }
        }
        System.out.println("⚠️ Compte " + code + " introuvable !");
        return new Compte(-1, 0);
    }

    @Override
    public Compte[] getComptes() {
        Compte[] tab = new Compte[comptes.size()];
        for (int i = 0; i < comptes.size(); i++) {
            tab[i] = comptes.get(i);
        }
        return tab;
    }

    @Override
    public double conversion(float mt) {
        double tauxEuro = 3.3; // 1€ = 3.3 DT
        double res = mt / tauxEuro;
        System.out.println("💱 Conversion : " + mt + " DT = " + res + " €");
        return res;
    }
}
