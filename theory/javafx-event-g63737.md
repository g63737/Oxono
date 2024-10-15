# Question 1

### Exécutez la classe PrintTextGraphDisplay et insérez un texte dans le TextArea via le bouton Insert. Du texte apparaît maintenant dans la console. Comment interprétezvous ce résultat ? N’hésitez pas à vous aider des figures 4 page 4 et 5 page 4.

lorsqu'on appuie sur le bouton insert de la classe PrintText l'event va se propager dans le graphe de la scène en partant de la racine de ce graphe, le stage puis vers la cible de l'event qui est le buton. Puisqu'il n'y a pas de filtre, l'event remonte ensuite depuis la cible jusqu'a la racine et l'event est executé.

# Question 2

### . Dans la classe PrintText ajoutez le code ci-dessous au composant TextField :

tfdCharacter.addEventFilter(
KeyEvent.KEY_TYPED,
e -> event.consume());

### Quel est l’effet de ce filtre ?
Ilm'empêche d'ecrire dans le input car a chaque touche que je fais, la fonction consome mes entrés clavier. 
### Comment pouvez-vous modifier le filtre pour qu’il consomme uniquement l’encodage des caractères et laisse passer l’encodage de chiffres ?

 tfdCharacter.addEventFilter(
                KeyEvent.KEY_TYPED,
                e -> {
                    String character = e.getCharacter();
                    // Vérifie si le caractère est une lettre
                    if (character.matches("[a-zA-Z]")) {
                        e.consume(); // Consomme l'événement pour les lettres
                    }
                    // Si c'est un chiffre, ne rien faire (laisser passer)
                });

                