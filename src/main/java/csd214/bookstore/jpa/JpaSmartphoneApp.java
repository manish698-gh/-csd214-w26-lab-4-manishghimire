package csd214.bookstore.jpa;

import csd214.bookstore.entities.SmartphoneEntity;
import jakarta.persistence.*;
import java.util.List;

public class JpaSmartphoneApp {
    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("bookstore-pu");

    public static void main(String[] args) {
        System.out.println("=== Lab 4: JPA Smartphone CRUD Demo ===\n");

        try {
            // --- CREATE ---
            System.out.println("[STEP 1] Creating smartphones...");
            createSmartphone("Apple", 24, 48, 999.99);
            createSmartphone("Samsung", 18, 108, 899.99);
            createSmartphone("Google", 12, 50, 699.99);

            // --- READ ALL ---
            listAllSmartphones("[STEP 2] Current inventory:");

            // --- UPDATE ---
            System.out.println("\n[STEP 3] Updating Apple price...");
            updateSmartphonePrice("Apple", 1099.99);

            // --- READ AFTER UPDATE ---
            listAllSmartphones("[STEP 4] After price update:");

            // --- DELETE ---
            System.out.println("\n[STEP 5] Deleting Samsung...");
            deleteSmartphone("Samsung");

            // --- FINAL READ ---
            listAllSmartphones("[STEP 6] Final inventory:");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            emf.close();
        }
    }

    private static void createSmartphone(String brand, int warranty, int camera, double price) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();

        SmartphoneEntity phone = new SmartphoneEntity(brand, warranty, camera, price);
        em.persist(phone);

        em.getTransaction().commit();
        em.close();
        System.out.println("  Created: " + brand + " (ID: " + phone.getProductId() + ")");
    }

    private static void listAllSmartphones(String header) {
        System.out.println("\n" + header);
        EntityManager em = emf.createEntityManager();

        List<SmartphoneEntity> phones = em.createQuery(
                        "SELECT s FROM SmartphoneEntity s", SmartphoneEntity.class)
                .getResultList();

        if (phones.isEmpty()) {
            System.out.println("  No smartphones found.");
        } else {
            for (SmartphoneEntity phone : phones) {
                System.out.println("  > " + phone);
            }
        }
        em.close();
    }

    private static void updateSmartphonePrice(String brand, double newPrice) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();

        TypedQuery<SmartphoneEntity> query = em.createQuery(
                "SELECT s FROM SmartphoneEntity s WHERE s.brand = :brand",
                SmartphoneEntity.class);
        query.setParameter("brand", brand);

        List<SmartphoneEntity> phones = query.getResultList();

        if (!phones.isEmpty()) {
            SmartphoneEntity phone = phones.get(0);
            phone.setPrice(newPrice);  // Dirty checking
            System.out.println("  Updated: " + brand + " to $" + newPrice);
        }

        em.getTransaction().commit();
        em.close();
    }

    private static void deleteSmartphone(String brand) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();

        TypedQuery<SmartphoneEntity> query = em.createQuery(
                "SELECT s FROM SmartphoneEntity s WHERE s.brand = :brand",
                SmartphoneEntity.class);
        query.setParameter("brand", brand);

        List<SmartphoneEntity> phones = query.getResultList();

        if (!phones.isEmpty()) {
            em.remove(phones.get(0));
            System.out.println("  Deleted: " + brand);
        }

        em.getTransaction().commit();
        em.close();
    }

}