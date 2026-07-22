import dao.*;
import entities.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;
import jakarta.transaction.Transactional;

import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("default");
        EntityManager em = emf.createEntityManager();
        try {

        //LetDAO ///////////////////////////////
//
//        LetDAO letDAO = new LetDAO(em);
//        Let let = letDAO.findByPalubniCislo("ET7725");

//        if (let != null) {
//            System.out.println("Let nalezen: " + let.getPalubniCislo());
//        } else {
//            System.out.println("Let nenalezen");
//        }
//        em.close();
//        emf.close();
        // LetDAO ////////////////////////////

        // LeteckaLinkaDAO
//        LeteckaLinkaDAO linkaDAO = new LeteckaLinkaDAO(em);
//
//        em.getTransaction().begin();
//        linkaDAO.createNewLinka("Ukrainian Airlines", "Ukraine", "UK");
//        em.getTransaction().commit();
//
//        LeteckaLinka linka = linkaDAO.findAll().get(0); // Najdeme první linku
//        em.getTransaction().begin();
//        linkaDAO.updateLinkaStat(linka, "Czech Republic");
//        em.getTransaction().commit();
//
//        System.out.println("Seznam leteckých linek:");
//        linkaDAO.findAll().forEach(l ->
//                System.out.println(l.getNazev() + " (" + l.getIataKod() + ") - " + l.getStat())
//        );
//
//        em.close();
//        emf.close();
        // LeteckaLinkaDAO


        // TypLetadlaDAO
//        TypLetadlaDAO dao = new TypLetadlaDAO(em);
//        System.out.println("Všechny typy letadel:");
//        List<TypLetadla> vsechny = dao.getAllTypyLetadel();
//        for (TypLetadla t : vsechny) {
//            System.out.println(t.getModel() + " (" + t.getKapacitaCestujicich() + " cestujících)");
//        }
//
//        int hraniceKapacity = 150;
//        System.out.println("\nTypy letadel s kapacitou >= " + hraniceKapacity + ":");
//        List<TypLetadla> kapacitni = dao.findByKapacita(hraniceKapacity);
//        for (TypLetadla t : kapacitni) {
//            System.out.println(t.getModel() + " - " + t.getKapacitaCestujicich() + " míst");
//        }
        // TypLeteadlaDAO


        //LetisteDAO
//        LetisteDAO dao = new LetisteDAO(em);
//
//        String kod = "LKPR";
//        String stat = "Czech Republic";
//
//        boolean exists = dao.existsByIcaoKod(kod);
//        System.out.println("Letiště " + kod + " existuje: " + exists);
//
//        long count = dao.countByCountry(stat);
//        System.out.println("Počet letišť v zemi " + stat + ": " + count);
        //LettisteDAO

        //PolohaDAO
//        PolohaDAO dao = new PolohaDAO(em);
//
//        Integer letId = 1; // існуючий ID рейсу
//
//        System.out.println("Všechny položky letové ID " + letId + ":");
//        List<Poloha> polohy = dao.findByLetId(letId);
//        for (Poloha p : polohy) {
//            System.out.println(" - čas: " + p.getId().getCas() +
//                    ", rychlost: " + p.getRychlost() +
//                    ", souřadnice: [" + p.getSirka() + ", " + p.getDelka() + "]");
//        }
//
//        System.out.println("\n Poslední pozice: ");
//        Poloha posledni = dao.findLatestPoloha(letId);
//        System.out.println(" - čas: " + posledni.getId().getCas() +
//                ", rychlost: " + posledni.getRychlost());
        //PolohaDAO


        //OsobyDAO
//        OsobyDAO osobyDAO = new OsobyDAO(em);
//        CestujiciDAO cestujiciDAO = new CestujiciDAO(em);
//        PosadkaDAO posadkaDAO = new PosadkaDAO(em);
//
//        System.out.println("Vyhledání osoby podle jména:");
//        Osoby osoba = osobyDAO.findByJmeno("Eva");
//        System.out.println("Jméno: " + osoba.getJmeno() + ", příjmení: " + osoba.getPrijmeni());
//
//        System.out.println("\nVyhledání cestujícího podle sedadla:");
//        Cestujici cestujici = cestujiciDAO.findBySeatNumber("12A");
//        System.out.println("Cestující: " + cestujici.getJmeno() + " " + cestujici.getPrijmeni() +
//                ", sedadlo: " + cestujici.getCisloSedadla());
//
//        System.out.println("\n Vyhledání posádky podle pozice:");
//        Posadka posadka = posadkaDAO.findByPozice("Flight Attendant");
//        System.out.println("Posádka: " + posadka.getJmeno() + " " + posadka.getPrijmeni() +
//                ", pozice: " + posadka.getPracovniPozice());
        //OsobyDAO


        //TelefonniCisloDAO
//        TelefonniCisloDAO telDAO = new TelefonniCisloDAO(em);
//
////        em.getTransaction().begin();
////        telDAO.createTelefonniCislo("+420 123 456 780");
////        em.getTransaction().commit();
//
//        TelefonniCislo cislo = telDAO.findByCislo("+420601000008");
//
//        if(cislo != null) {
//            System.out.println("Nalezeno telefonní číslo ID: " + cislo.getId());
//        }
        //TelefonniCisloDAO


        //RidiciVezDAO
//        RidiciVezDAO dao = new RidiciVezDAO(em);
//
//        em.getTransaction().begin();

//        dao.updateNazevById(1, "Main Tower Prague");
//
//        em.getTransaction().commit();
//
//        try {
//            RidiciVez vez = dao.findByNazev("Main Tower Prague");
//            System.out.println("Věž byla nalezena: " + vez.getUmisteni());
//        } catch (Exception e) {
//            System.out.println("Žádná věž tohoto jména nebyla nalezena.");
//        }
        //RidiciVezDAO


        // ///////////////////////////////////////////////////////////
        OsobyDAO osobyDAO = new OsobyDAO(em);
        CestujiciDAO cestujiciDAO = new CestujiciDAO(em);
        RidiciVezDAO vezDAO = new RidiciVezDAO(em);

        // 1️ INSERT –vytvoření nové osoby (NEPOUŽÍVÁ SE DÁLE)
        // Zahájení transakce – všechny změny v databázi budou provedeny v jejím rámci
        em.getTransaction().begin();
        // Vytvoření nové instance osoby
        Osoby osobaInsert = new Osoby();
        osobaInsert.setJmeno("Katka");
        osobaInsert.setPrijmeni("Turkova");
        osobaInsert.setDatumNarozeni(LocalDate.of(1988, 3, 12));
        osobaInsert.setCisloPasu("AB122156");
        osobaInsert.setTelefonniCislo("+420500090001");
        // Uložení osoby do databáze pomocí DAO
        osobyDAO.create(osobaInsert);
        // Potvrzení a ukončení transakce – změny se uloží do databáze
        em.getTransaction().commit();
        System.out.println(" INSERT: přidána osoba Katak Novakova");

        // 2️ UPDATE –  měníme název věže (libovolné, zde konkrétně věž s ID = 1)
        // Zahájení transakce – změny provedené v jejím rámci budou potvrzeny najednou
        em.getTransaction().begin();
        RidiciVez vez = vezDAO.find(1);
        // Kontrola, zda věž existuje
        if (vez != null) {
            vez.setNazev("Aktualizovaná věž");
            vezDAO.update(vez);
            System.out.println(" UPDATE: přejmenována věž ID 1");
        } else {
            System.out.println("UPDATE: věž s ID 1 nebyla nalezena");
        }
        em.getTransaction().commit();


        // 3️ DELETE –odstranění osoby s příjmením
        // Zahájení transakce – všechny změny v databázi budou provedeny v jejím rámci
        em.getTransaction().begin();
        Osoby osobaKmazani = osobyDAO.findByJmeno("Radka");
        // Kontrola, zda byla osoba nalezena
        if (osobaKmazani != null) {
            osobyDAO.delete(osobaKmazani);
            System.out.println(" DELETE: odstraněna osoba 'Roman'");
        } else {
            System.out.println(" DELETE: žádná osoba 'Roman' nenalezena");
        }
        // Potvrzení a ukončení transakce – změny se uloží do databáze
        em.getTransaction().commit();



        // 4️ SELECT –výpis všech věží, které mají vyplněný (nenulový) název
        try {
            // Aktualizace názvu věže
            // Zahájení transakce
            em.getTransaction().begin();
            RidiciVez vez1 = vezDAO.find(6);
            // Pokud věž existuje, změní se její název
            if(vez1 != null) {
                vez1.setNazev("Actual Tower");
                vezDAO.update(vez1);
            }
            // Potvrzení a ukončení transakce
            em.getTransaction().commit();

            // Výpis všech věží s neprázdným názvem
            System.out.println("Věže s názvem:");
            List<RidiciVez> vezeSNazvem = vezDAO.findAllWithNazev();
            vezeSNazvem.forEach(v ->
                    System.out.println(v.getNazev() + " | " + v.getUmisteni())
            );

        } catch (Exception e) {
            if(em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {

        }


//       4️ SELECT –výpis všech typů letadel pro konkrétní let podle palubního čísla (např. "ET2999")
        // Vytvoření instance DAO pro práci s entitou Let
        LetDAO letDAO = new LetDAO(em);

        Let let = letDAO.findByPalubniCislo("ET2999"); // letDAO je instance
        // Kontrola, zda byl let nalezen
        if (let != null) {
            System.out.println("Typy letadel pro let " + let.getPalubniCislo() + ":");
            for (TypLetadla typ : let.getTypyLetadel()) {
                System.out.println("- " + typ.getModel() + " (" + typ.getVyrobce() + ")");
            }
        } else {
            System.out.println("Let nebyl nalezen.");
        }

//       // SELECT KONEC


//         5 TRANSAKCE – vytvoření nové osoby jako cestující (bez přiřazení k letu při vytvoření, ale přidána následně)
        try {
            em.getTransaction().begin();

            // Vytvoření osoby
            Cestujici osoba = new Cestujici();
            osoba.setCisloPasu("SF907554");
            osoba.setJmeno("Pauline");
            osoba.setPrijmeni("Hladkova");
            osoba.setDatumNarozeni(LocalDate.of(1992, 10, 10));
            osoba.setTelefonniCislo("+420072945877");
            osoba.setCisloSedadla("3X");

            em.persist(osoba); // vytvoří záznam v osobě i v tabulce cestujici díky dědičnosti

            // Najdeme let
            Let let1 = em.find(Let.class, 2044);
            if (let1 == null) {
                throw new IllegalArgumentException("Let s ID 2044 neexistuje.");
            }

            // Přidáme osobu do prepravuje (ManyToMany v entitě Let)
            let1.getOsoby().add(osoba);  // automaticky vytvoří záznam v join table prepravuje

            em.getTransaction().commit();
        } catch (Exception ex) {
            em.getTransaction().rollback();
            ex.printStackTrace();
        } finally {

        }


///     DEDICNOST
        System.out.println("Výpis seznamu všech cestujících (Cestujici):");
        //Vytvoření a provedení dotazu – vybírá konkrétní sloupce z entity Cestujici
        List<Object[]> vysledky = em.createQuery(
                "SELECT c.cisloPasu, c.jmeno, c.prijmeni, c.cisloSedadla FROM Cestujici c", Object[].class
        ).getResultList();

        for (Object[] row : vysledky) {
            System.out.println("Pas: " + row[0]
                    + ", Jmeno: " + row[1]
                    + ", Prijmeni: " + row[2]
                    + ", Misto: " + row[3]);
        }

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }

    }
}