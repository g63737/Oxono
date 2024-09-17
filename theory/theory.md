# Exercice 1

### Qu’affiche ce programme (en réfléchissant, sur papier, sans l’exécuter) ?

Ce programe affiche les coordonnées du point x et y qui sont d'abord initialiser à (0;0) puis ensuite on utilise la fonction move qui affichera par la suite le déplacement des coordonnées x et y qui sont maintenant à (2;2)

### Si vous changez la visibilité de la classe TestPoint en public, quelle erreur le compilateur rapporte-t-il ?

la classe TestPoint n'est pas public dans le fichier Point, si on veut le changer en public, il faut créer une nouvelle classe TestPoint.java et le mettre en public afin de pouvoir executer le programme 

### Si vous changez la visibilité de la classe Point en visibilité par défaut (retirer le modificateur public), obtenez-vous une erreur ? Si oui laquelle ?

non on n'obient pas d'erreur car le fichier dans lequels se trouvent le code est déjà dans le fichier Point.java

### Remettez le code dans son état d’origine (la classe Point en public et la classe TestPoint en visibilité par défaut).

# Exercice 2

### Ajoutez dans la méthode principale de la classe TestPoint la ligne " System.out.println(p.x);"

Le compilateur affiche une erreur car l'attribut x est privé, donc on ne peutpas l'afficher. Si on veut l'afficher, il va falloir initialiser une methode get (un getteur) afin d'y avoir accès 

### Ajoutez la méthode suivante à la classe Point

" public void move(int dx, int dy) {
    System.out.println("méthode move(int, int)");
    x += dx;
    y += dy;
} "

#### Qu’affiche maintenant le programme ? 

le programme affiche "méthode move(int, int)" en plus de ce qu avait été affichée, cette méthode est une surcharge de la méthode move. 

### Que se passe-t-il si on tente d’ajouter la méthode (le type de retour est différent mais le nombre et le type des paramètres sont identiques)

" public boolean move(double dx, double dy) {
    x += dx;
    y += dy;
    return true;
} "

le programme affiche un erreur car pour surcharger une méthode il faut soit, modifier le nombre de paramètre, soit au minimum changer le type d'un paramètre, or ici, aucune modification n'a été faite

# Exercice 3

### Modifiez le constructeur sans paramètre comme suit (ajout de l’appel println) :

" public Point() {
    System.out.println("test");
    this(0,0);
}"

#### Quelle erreur obtient-on ?

Lorsqu'on initialise un constructeur, la première instruction doit comporter l'appel 'this' avant toutes autres instructions, ici dans ce test ce n'est pas le cas

### Supprimez l’autre constructeur. La classe Point ne définit plus aucun constructeur.

#### Obtient-on toujours une erreur ? Pourquoi ?

on obtient une erreur car le constructeur qui existait sans paramètre à été supprimé, il reste seulement l'autre constructeurou il faut mettre des paramètres, donc lorsqu'on veut instancier un nouveau point, il faut mettre des paramètres

### Supprimez l’autre constructeur. La classe Point ne définit plus aucun constructeur.

#### Obtient-on toujours une erreur ? Pourquoi ?
#### Qu’affiche ce programme ?

On obtient pas d'erreur car dans java il existe un constructeur par défaut sans paramètre qui est créer lorsqu'un constructeur n'est pas initialiser par le programmeur 




