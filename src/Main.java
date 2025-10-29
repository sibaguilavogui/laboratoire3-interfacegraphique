import java.util.*;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    // “Base de données” en mémoire
    private static final List<User> users = new ArrayList<>();
    private static final List<Ticket> tickets = new ArrayList<>();

    // Un seul admin pour la démo
    private static final Admin admin = new Admin(100, "Guilavogui", "Guilavogui.admin@uqac.ca");

    public static void main(String[] args) {
        System.out.println("=== Système de gestion de tickets (Lab 2) ===");

        while (true) {
            System.out.println("\n=== Connexion ===");
            System.out.println("1. Administrateur");
            System.out.println("2. Utilisateur");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");
            int choix = readInt();

            switch (choix) {
                case 1 -> runAsAdmin();
                case 2 -> runAsUser();
                case 0 -> {
                    System.out.println("Au revoir !");
                    return;
                }
                default -> System.out.println("Choix invalide.");
            }
        }
    }

    // ===================== MODE ADMIN =====================
    private static void runAsAdmin() {
        int choice;
        do {
            System.out.println("\n=== MENU ADMIN ===");
            System.out.println("1. Voir tous les tickets");
            System.out.println("2. Assigner un ticket à un utilisateur");
            System.out.println("3. Fermer un ticket");
            System.out.println("4. Créer un utilisateur");
            System.out.println("5. Changer le statut d’un ticket");
            System.out.println("0. Déconnexion");
            System.out.print("Votre choix : ");
            choice = readInt();

            switch (choice) {
                case 1 -> voirTousLesTickets();
                case 2 -> assignerTicketAdmin();
                case 3 -> fermerTicketAdmin();
                case 4 -> creerUtilisateur();
                case 5 -> majStatutAdmin();
                case 0 -> System.out.println("Déconnexion admin...");
                default -> System.out.println("Choix invalide !");
            }
        } while (choice != 0);
    }

    // ===================== MODE UTILISATEUR =====================
    private static void runAsUser() {
        if (users.isEmpty()) {
            System.out.println(" Aucun utilisateur enregistré. Demandez à l’administrateur d’en créer un.");
            return;
        }
        System.out.println("\n=== Liste des utilisateurs ===");
        users.forEach(u -> System.out.println("- ID=" + u.getUserID() + " | " + u.getName() + " <" + u.getEmail() + ">"));

        System.out.print("Entrez votre ID utilisateur pour vous connecter : ");
        int id = readInt();
        User current = findUserById(id);
        if (current == null) {
            System.out.println("Utilisateur introuvable.");
            return;
        }
        System.out.println("Connecté en tant que " + current.getName() + " (" + current.getRole() + ")");

        int choice;
        do {
            System.out.println("\n=== MENU UTILISATEUR ===");
            System.out.println("1. Créer un ticket");
            System.out.println("2. Ajouter une description à un ticket");
            System.out.println("3. Mettre à jour le statut d’un ticket");
            System.out.println("4. Ajouter un commentaire à un ticket");
            System.out.println("5. Voir mes tickets (assignés à moi)");
            System.out.println("6. Voir tous les tickets (lecture seule)");
            System.out.println("0. Déconnexion");
            System.out.print("Votre choix : ");
            choice = readInt();

            switch (choice) {
                case 1 -> creerTicket(current);
                case 2 -> ajouterDescription(current);
                case 3 -> majStatutUser(current);
                case 4 -> ajouterCommentaire();
                case 5 -> voirMesTickets(current);
                case 6 -> voirTousLesTickets();
                case 0 -> System.out.println("Déconnexion utilisateur...");
                default -> System.out.println("Choix invalide !");
            }
        } while (choice != 0);
    }

    // ===================== FONCTIONS ADMIN =====================
    private static void assignerTicketAdmin() {
        if (tickets.isEmpty()) {
            System.out.println(" Aucun ticket.");
            return;
        }
        Ticket t = askTicketById();
        if (t == null) return;

        if (users.isEmpty()) {
            System.out.println(" Aucun utilisateur pour l’assignation. Créez-en d’abord (menu admin option 4).");
            return;
        }
        System.out.println("Utilisateurs disponibles :");
        users.forEach(u -> System.out.println("- " + u.getUserID() + " : " + u.getName()));
        System.out.print("ID utilisateur assigné : ");
        int idUser = readInt();
        User u = findUserById(idUser);
        if (u == null) {
            System.out.println("Utilisateur introuvable.");
            return;
        }
        admin.assignTicket(t, u);
    }

    private static void fermerTicketAdmin() {
        Ticket t = askTicketById();
        if (t == null) return;
        admin.closeTicket(t);
    }

    private static void majStatutAdmin() {
        Ticket t = askTicketById();
        if (t == null) return;
        System.out.print("Nouveau statut (OUVERT/ASSIGNE/VALIDATION/TERMINE) : ");
        Status s = parseStatus(scanner.nextLine());
        t.updateStatus(s);
        System.out.println("Statut mis à jour : " + t.getStatus());
    }

    // ===================== FONCTIONS UTILISATEUR =====================
    private static void creerTicket(User createur) {
        System.out.print("ID du ticket : ");
        int id = readInt();
        System.out.print("Titre : ");
        String titre = scanner.nextLine();
        System.out.print("Priorité (BASSE/MOYENNE/HAUTE) : ");
        Priority prio = parsePriority(scanner.nextLine());

        Ticket t = new Ticket(id, titre, prio);
        createur.createTicket(t);   // pose OUVERT + date de création
        admin.registerTicket(t);    // suivi par l’admin (optionnel)
        tickets.add(t);
        System.out.println("Ticket créé : " + t);
    }

    private static void ajouterDescription(User by) {
        Ticket t = askTicketById();
        if (t == null) return;

        System.out.println("Type de description ? (1=Texte, 2=Image, 3=Vidéo, 4=Fichier)");
        int type = readInt();

        switch (type) {
            case 1 -> {
                System.out.print("Texte : ");
                String txt = scanner.nextLine();
                t.addTextDescription(txt, by);
            }
            case 2 -> {
                System.out.print("URL/chemin de l’image : ");
                String uri = scanner.nextLine();
                t.addAttachment(DescriptionType.IMAGE, uri, by);
            }
            case 3 -> {
                System.out.print("URL/chemin de la vidéo : ");
                String uri = scanner.nextLine();
                t.addAttachment(DescriptionType.VIDEO, uri, by);
            }
            case 4 -> {
                System.out.print("URL/chemin du fichier : ");
                String uri = scanner.nextLine();
                t.addAttachment(DescriptionType.FICHIER, uri, by);
            }
            default -> System.out.println("Type invalide.");
        }
        System.out.println("Descriptions du ticket #" + t.getTicketID() + " -> " + t.getDescriptions());
    }

    private static void majStatutUser(User current) {
        Ticket t = askTicketById();
        if (t == null) return;
        // Optionnel : on pourrait restreindre aux tickets assignés à l'utilisateur courant
        System.out.print("Nouveau statut (OUVERT/ASSIGNE/VALIDATION/TERMINE) : ");
        Status s = parseStatus(scanner.nextLine());
        current.updateTicket(t, s);
    }

    private static void voirMesTickets(User current) {
        List<Ticket> assignes = tickets.stream()
                .filter(t -> t.getAssignedUser() != null && t.getAssignedUser().getUserID() == current.getUserID())
                .toList();
        if (assignes.isEmpty()) {
            System.out.println("Aucun ticket assigné à " + current.getName() + ".");
        } else {
            assignes.forEach(System.out::println);
        }
    }

    // ===================== COMMUNS =====================
    private static void creerUtilisateur() {
        System.out.print("ID utilisateur : ");
        int id = readInt();
        System.out.print("Nom : ");
        String nom = scanner.nextLine();
        System.out.print("Email : ");
        String email = scanner.nextLine();
        System.out.print("Rôle : ");
        String role = scanner.nextLine();

        User user = new User(id, nom, email, role);
        users.add(user);
        System.out.println("Utilisateur créé : " + user);
    }

    private static void voirTousLesTickets() {
        if (tickets.isEmpty()) {
            System.out.println("Aucun ticket.");
            return;
        }
        tickets.forEach(System.out::println);
    }

    private static void ajouterCommentaire() {
        Ticket t = askTicketById();
        if (t == null) return;
        System.out.print("Commentaire : ");
        String c = scanner.nextLine();
        t.addComment(c);
        System.out.println("Commentaires : " + t.getComments());
    }

    private static Ticket askTicketById() {
        if (tickets.isEmpty()) {
            System.out.println("Aucun ticket.");
            return null;
        }
        System.out.print("ID du ticket : ");
        int idTicket = readInt();
        Ticket t = tickets.stream().filter(x -> x.getTicketID() == idTicket).findFirst().orElse(null);
        if (t == null) System.out.println("Ticket introuvable.");
        return t;
    }

    private static User findUserById(int id) {
        return users.stream().filter(u -> u.getUserID() == id).findFirst().orElse(null);
    }

    // ===================== PARSERS & LECTURE =====================
    private static int readInt() {
        while (true) {
            String s = scanner.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.print("Veuillez entrer un entier : ");
            }
        }
    }

    private static Priority parsePriority(String s) {
        return Priority.valueOf(s.trim().toUpperCase());
    }

    private static Status parseStatus(String s) {
        return Status.valueOf(s.trim().toUpperCase());
    }
}
