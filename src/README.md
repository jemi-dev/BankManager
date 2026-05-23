# BankManager

## Description
Application Java illustrant le concept d'héritage.  
Une classe parente `BankAccount` est héritée par trois types de comptes :  
compte courant, compte épargne et certificat de dépôt.

## Structure du projet
- `BankAccount.java` : Classe mère avec les attributs `account` et `balance`
- `CheckingAccount.java` : Compte courant, hérite de `BankAccount`, ajoute `limit`
- `SavingsAccount.java` : Compte épargne, hérite de `BankAccount`
- `COD.java` : Certificat de dépôt, hérite de `BankAccount`
- `Main.java` : Classe principale contenant la méthode `main`

## Fonctionnalités
- Création d'instances des trois types de comptes
- Accès aux attributs hérités `account` et `balance` depuis les classes enfants
- Affichage des informations de chaque compte dans la console

## Comment exécuter
1. Cloner le dépôt
2. Ouvrir le projet dans IntelliJ IDEA
3. Exécuter la classe `Main.java`
4. Les informations des comptes s'affichent automatiquement dans la console

## Technologies utilisées
- Java
- JDK 21
- IntelliJ IDEA

## AUTEURE
AKA ESTHER JEMIMA GLOIRE DIVINE
