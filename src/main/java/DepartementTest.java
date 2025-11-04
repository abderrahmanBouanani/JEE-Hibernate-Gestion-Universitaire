import entities.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class DepartementTest {

    public static void main(String[] args) {
        // Configuration de Hibernate
        SessionFactory sessionFactory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        Session session = null;
        Transaction transaction = null;

        try {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();

            // 1. Création d'un nouveau département
            Departement departement = new Departement("Sciences et Technologies");
            session.persist(departement);

            // 2. Ajout de deux filières rattachées à ce département
            Filiere filiereInformatique = new Filiere("Informatique");
            Filiere filierePhysique = new Filiere("Physique");

            departement.addFiliere(filiereInformatique);
            departement.addFiliere(filierePhysique);

            session.persist(filiereInformatique);
            session.persist(filierePhysique);

            // 3. Création de deux cours
            Cours coursAlgorithmique = new Cours("Algorithmique");
            Cours coursJavaAvance = new Cours("Java Avancé");

            session.persist(coursAlgorithmique);
            session.persist(coursJavaAvance);

            // 4. Création de deux étudiants et rattachement à leurs filières et cours
            Etudiant etudiant1 = new Etudiant("Alice Dupont");
            Etudiant etudiant2 = new Etudiant("Bob Martin");

            // Rattachement aux filières
            filiereInformatique.addEtudiant(etudiant1);
            filierePhysique.addEtudiant(etudiant2);

            // Rattachement aux cours
            etudiant1.addCours(coursAlgorithmique);
            etudiant1.addCours(coursJavaAvance);
            etudiant2.addCours(coursAlgorithmique);

            session.persist(etudiant1);
            session.persist(etudiant2);

            // 5. Sauvegarde dans la base de données
            transaction.commit();

            System.out.println("Données sauvegardées avec succès !");

        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
            sessionFactory.close();
        }
    }
}