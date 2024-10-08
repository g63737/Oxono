# Question 1

### Dans la classe HelloWorld modifiez le code d’instanciation de la scène ci-dessous en modifiant la valeur des paramètres numériques.

avant : 
Scene scene = new Scene(root, 250, 100);
après :
Scene scene = new Scene(root, 800, 50);

la modale est plus longue et sa hauteur est plus courte

### Juste après avoir modifié le titre de la primaryStage ajoutez le code ci-dessous :
primaryStage.initStyle(StageStyle.TRANSPARENT);

### Quel est l’effet de cette méthode initStyle() sur la fenêtre?

le background de la fenêtre est transparante et n'a pas de décoration

### Afin de placer le composant Text au centre de l’écran, la méthode setCenter() de la classe BorderPane est appelée

BorderPane root = new BorderPane(); root.setCenter(helloText);

### Que ce passe-t-il si on choisit d’appeler une des méthodes ci-dessous?

▷ setTop() //le texte se trouve en haut à gauche de la modale

▷ setBottom() //le texte se trouve en bas à gauche de la modale

▷ setLeft() //le texte se trouve en haut à gauche de la modale 

▷ setRight() //le texte se trouve en haut à droite de la modale 

### En vous aidant de la documentation modifiez la classe HelloWorldProperty pour que le texte soit souligné.

helloText.setUnderline(true);

# Question 2
### Sur base du code HelloWorldCheckBox ci-avant. 

### Quel est la différence de comportement entre les trois CheckBox de la classe HelloWorldCheckBox?

First = on peut soit cocher, soit décocher

Second = la checkbox contient un - à l'initialisation , ensuite on peut seulement cocher ou décocher mais le - n'apparait plus

Third = on peut cocher, décocher et faire apparaitre le -

### Quel est l’effet sur l’affichage des CheckBox si on supprime les lignes de code ci dessous?

le first et le third n'est pas centré 

### Modifiez la classe HelloWorldtextField et transformez le composant TextField en un PasswordField. Quelles sont les conséquences de cette modification?

ca affiche les carracteres en boule noires. 


