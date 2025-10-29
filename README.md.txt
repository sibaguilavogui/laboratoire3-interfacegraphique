Laboratoire 3 – Interface graphique (Swing)

Cours : Architecture des logiciels (GEI311)
Nom : Guilavogui Siba
Code permanent : GUIS15049901
Session : Automne 2025

lien video demo: https://uqac.ca.panopto.com/Panopto/Pages/Viewer.aspx?id=9050c736-1d9c-41e3-beb7-b3850018673d

Section I — Objectif du laboratoire

Ce troisième laboratoire a pour objectif de transformer le système de gestion de tickets développé lors du Laboratoire 2 – Modificabilité en une application graphique à l’aide de Java Swing.

L’objectif est de permettre à l’utilisateur et à l’administrateur d’interagir à travers une interface visuelle intuitive, tout en conservant les principes de bonne conception orientée objet, de modifiabilité et de faible couplage.

Section II — Description du travail réalisé

L’application est désormais une interface graphique complète permettant de gérer des tickets avec des actions dynamiques et un affichage en temps réel.

Composantes principales :
Classe	Description
MainSwing	Fenêtre principale de l’application, gère l’affichage, les onglets, les boutons et les interactions avec le dépôt.
LoginDialog	Fenêtre de connexion qui permet de choisir entre le mode Administrateur et le mode Utilisateur sans fermer l’application.
Admin	Classe représentant l’administrateur, responsable de la création d’utilisateurs, de l’assignation et de la fermeture des tickets.
User	Classe représentant les utilisateurs du système (développeurs, testeurs, etc.). Ils peuvent créer et commenter des tickets.
Ticket	Gère les informations principales d’un ticket : identifiant, titre, priorité, statut, descriptions et commentaires.
Description	Contient les informations relatives aux descriptions textuelles ou aux pièces jointes (image, vidéo, fichier).
Enums	Définit les constantes utilisées : Status, Priority, et DescriptionType.
InMemoryRepository	Gère les tickets et utilisateurs en mémoire, sans base de données.
Section III — Fonctionnalités principales
1. Connexion multi-rôle

L’interface de connexion (LoginDialog) permet de se connecter comme Administrateur ou Utilisateur.

Le changement de rôle peut se faire sans fermer le programme.

2. Interface graphique (MainSwing)

Affichage des tickets sous forme de tableau dynamique.

Panneau latéral avec les actions suivantes :

Rafraîchir les tickets.

Assigner un ticket à un utilisateur.

Modifier le statut d’un ticket.

Ajouter une description texte ou une pièce jointe.

Fermer un ticket.

3. Rôles et permissions
Rôle	Actions autorisées
Administrateur	Créer utilisateur, créer ticket, assigner, modifier statut, fermer ticket.
Utilisateur	Créer un ticket, ajouter une description, commenter, consulter ses tickets.
Section IV — Architecture logicielle et principes de conception

L’architecture du système respecte les principes SOLID et GRASP introduits précédemment.

Principes appliqués :
Principe	Application
SRP (Responsabilité unique)	Chaque classe a un rôle bien défini (UI, logique métier, modèle).
Low Coupling	L’interface graphique (Swing) est indépendante des classes métiers.
High Cohesion	Les classes gèrent uniquement leurs propres données et comportements.
Controller (GRASP)	MainSwing agit comme contrôleur entre les actions de l’utilisateur et la logique métier.
Creator (GRASP)	User crée les tickets et Ticket crée ses descriptions.
OCP (Ouvert/Fermé)	De nouveaux types de descriptions ou statuts peuvent être ajoutés sans modifier le code existant.
Section V — Améliorations par rapport au Laboratoire 2
Élément	Laboratoire 2 (Console)	Laboratoire 3 (Swing)
Interface	Basée sur des menus textuels (CLI)	Interface graphique intuitive (Swing)
Connexion	Sélection par saisie dans la console	Boîte de dialogue graphique (LoginDialog)
Affichage des tickets	Liste textuelle	Tableau interactif mis à jour dynamiquement
Création d’utilisateurs et tickets	Commandes dans la console	Boutons et champs de saisie dans la fenêtre
Gestion des rôles	Choix fixe au lancement du programme	Changement de rôle possible sans fermer l’application
Lisibilité et expérience utilisateur	Simple mais limitée	Améliorée, claire et fluide grâce à Swing
Section VI — Défis rencontrés

Synchroniser les données entre le tableau et le dépôt mémoire.

Gérer le changement de rôle (admin/utilisateur) sans redémarrage.

Mettre à jour automatiquement la liste des tickets après chaque action.

Contrôler l’accès aux fonctionnalités selon le rôle connecté.

Gérer les événements et les actions des boutons dans l’interface.

Section VII — Leçons apprises

Compréhension approfondie de Java Swing et de la gestion des événements.

Application concrète des principes de faible couplage et de responsabilité unique dans une interface graphique.

Importance de séparer la logique métier (User, Ticket, Admin) de la logique de présentation (MainSwing, LoginDialog).

Meilleure maîtrise de la modificabilité : ajout de nouvelles fonctionnalités sans impacter la structure existante.

Utilisation du modèle MVC simplifié : Vue (Swing) – Modèle (Tickets, Users) – Contrôleur (MainSwing).

Section VIII — Contenu du dépôt GitHub

/src : contient le code source Java complet.

MainSwing.java : classe principale de l’interface graphique.

LoginDialog.java : fenêtre de connexion.

Admin.java, User.java, Ticket.java, Description.java : logique métier.

Priority.java, Status.java, DescriptionType.java : énumérations de configuration.

README.md : rapport détaillé du laboratoire.

Section IX — Conclusion

Ce laboratoire a permis de démontrer la transition d’une application console vers une interface graphique complète et modulaire.
L’approche utilisée montre comment la modificabilité logicielle permet d’ajouter une interface utilisateur sans réécrire la logique principale du système.

Le projet final constitue ainsi une base solide pour une future évolution vers une application connectée à une base de données ou un service web.