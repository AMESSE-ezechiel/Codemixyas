import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String mixxussd = "*145#";
        String ussd;

        do {
            System.out.println("Saisir le code mixx");
            ussd = scanner.nextLine();
        } while (!ussd.equals(mixxussd));

        System.out.println("1. Transfert d'argent");
        System.out.println("2. Retrait d'argent");
        System.out.println("3. Achat de crédit/forfait");
        System.out.println("4. Paiement de facture");
        System.out.println("5. Paiement marchand");
        System.out.println("6. Services financiers");
        System.out.println("7. Mon compte");
        System.out.println("8. Selfcare");

        System.out.println("Selectionnez une option (0 pour quitter)");

        Scanner scanner1 = new Scanner(System.in);

        int choice = scanner1.nextInt();
        int montant;
        int numero;
        int choix_frais;
        int frais = 0;
        int m = 1234;
        int tentativesrestantes = 3;
        int motDePasseSaisi;
        int choix;

        while (choice != 0 && choice < 1 || choice > 8) {
            System.out.println("Selectionnez une option et 0 pour quitter");
            choice = scanner.nextInt();
        }

        switch (choice) {
            case 0:
                System.out.println("Bye bye");
                break;
            case 1:
                System.out.print("Entrer le montant: ");
                montant = scanner.nextInt();
                System.out.println("Entrer le numero du destinataire ou:\n" + "1.Pour acceder aux favoris\n" + "2.TCash: sans numero");
                numero = scanner.nextInt();
                System.out.println("Ajouter les frais de retrait pour le destinataire?\n" + "1.Oui\n" + "2.Non");
                choix_frais = scanner.nextInt();
                switch (choix_frais) {
                    case 1:
                        if (montant >= 200) {
                            frais = 100;
                        }
                        System.out.println("vous allez envoyer un montant de " + montant + "FCFA au " + numero + ",frais: " + frais + "\nFCFA,Entrer votre code secret: ");
                        while (tentativesrestantes > 0) {
                            motDePasseSaisi = scanner.nextInt();

                            if (m == (motDePasseSaisi)) {
                                System.out.println("Vous avez envoyez une somme de " + montant + " FCFA au " + numero);
                                break;
                            } else {
                                tentativesrestantes--;
                                System.out.println("Mot de passe incorrect. Tentative restantes " + tentativesrestantes);
                            }
                        }

                        if (tentativesrestantes == 0) {
                            System.out.println("Nombre maximal d'essais dépassé. Compte bloqué");
                        }

                            break;
                    case 2:
                        System.out.println("vous allez envoyer un montant de " + montant + "FCFA au " + numero + ",frais: 0" + "\nFCFA,Entrer votre code secret: ");
                        while (tentativesrestantes > 0) {
                            motDePasseSaisi = scanner.nextInt();

                            if (m == (motDePasseSaisi)) {
                                System.out.println("Vous avez envoyez une somme de " + montant + " FCFA au " + numero);
                                break;
                            } else {
                                tentativesrestantes--;
                                System.out.println("Mot de passe incorrect. Tentative restantes " + tentativesrestantes);
                            }
                        }

                        if (tentativesrestantes == 0) {
                            System.out.println("Nombre maximal d'essais dépassé. Compte bloqué");
                        }
                        break;
                    default:
                        break;
                        }

                        break;
                    case 2:
                        System.out.println("En cour de developpement");
                        break;
                    case 3:
                        System.out.println("Service indisponible");
                        break;
                    case 4:
                        System.out.println("Service indisponible");
                        break;
                    case 5:
                        System.out.println("Service indisponible");
                        break;
                    case 6:
                        System.out.println("En cour de developpement");
                        break;
                    case 7:
                        System.out.println("1. Solde");
                        System.out.println("2. Dernieres transaction");
                        System.out.println("3. Identite");
                        System.out.println("4. Creer mon compte");
                        System.out.println("5. Solde promo");
                        System.out.println("0. Page précédente : ");
                        choix = scanner.nextInt();

                        switch (choix) {
                            case 1:

                                while (tentativesrestantes > 0) {
                                    System.out.println("Veuillez saisir le mot de passe :");
                                    motDePasseSaisi = scanner.nextInt();

                                    if (m == (motDePasseSaisi)) {
                                        System.out.println("Votre solde est 100.000 .");
                                        break;
                                    } else {
                                        tentativesrestantes--;
                                        System.out.println("Mot de passe incorrect. Tentative restantes " + tentativesrestantes);
                                    }
                                }

                                if (tentativesrestantes == 0) {
                                    System.out.println("Nombre maximal d'essais dépassé. Compte bloqué");
                                }
                                break;
                            default:
                        }
                        break;



                    case 8:
                        System.out.println("En cour de developpement");
                        break;
                    default:
                        System.out.println("Invalide");
                        break;
                }
        }
    }
