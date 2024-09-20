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

# Exercice 4

### Qu’affiche ce programme ?

Il afffiche tout d'abord un cercle dont le centre est en position (0;0) de rayon 5.
Ensuite grace a la méthode move, le centre du cercle s'est déplacer et se trouve maintenant en position (2,5).
Pour finir, le cercle a subit un changement, il a doublé de de taille grace a la méthode scale. Son rayon vaut 10 maintenant

### Combien d’instances différentes de la classe Point sont créées dans ce programme ?

seulement une 

# Exercice 5 

### Qu’affiche ce programme ?

Il afffiche tout d'abord un cercle dont le centre est en position (0;0) de rayon 5.
Ensuite grace a la méthode move, le centre du cercle s'est déplacer et se trouve maintenant en position (2,5).
Pour finir, grace à la méthode move, avec la valeur (-2,-5), le cercle se trouve a sa place d'origine. 

### Combien d’instances de la classe Point et Circle sont créées dans ce programme

une instance pour Cercle et une pour Point

### Quelles sont les instances référencées par la variable p et p2 dans le main ?

p est référencer par l'instance Point et p2 est référencer par l'instance Circle

### Quelle instance référence l’attribut center de l’instance c créée dans le main ?

elle est référencer par l'instance P

### 3. Ajoutez une copie défensive à la ligne 14 de la classe Circle comme suit: 

this.center = new Point(center.getX(), center.getY()); //copie défensive

#### Qu’affiche maintenant le programme TestDefensiveCopy ?

au lieu de se retrouver a la position (0;0) le cercle trouve maintenant à l aposition (-2,-5) 

### Remplacez la ligne 26 de la classe Circle par la ligne suivante :

return new Point(center.getX(), center.getY()); //copie défensive

#### Qu’affiche maintenant le programme TestDefensiveCopy ?
le cercle n'a jamais changé de position, peut importe les modification qu'on apporte, car a chaque fois qu'on return les valeur des coordonnées du centre, un nouveau point se créer et est automatiquement initialisé à (0;0)

### Combien d’instances de la classe Point et Circle sont créées dans ce programme ?

la classe Point est crééer 3x et la classe Circle une seule fois

### Quelles sont les instances référencées par la variable p et p2 dans le main ?
p est référencer par l'instance Point et p2 est référencer par l'instance Circle

### Quelle instance référence l’attribut center de l’instance c créée dans le main ?

elle est référencer par l'instance P

# Exercice 6 

### Qu’affiche ce programme ?

il affiche le point à la position  (0;0)
ensuite il affiche le point a la position (2,2)

### Quelle(s) erreur(s) de compilation obtient-on si on modifie la première ligne comme suit :

Point p = new ColoredPoint(2, 4, 0xFF0000FF);

Les types ne sont pas compatible entre eux, cela provoque une erreur

### Peut-on ajouter la ligne suivante au main ?

ColoredPoint p2 = new Point(2, 4);

il retourne la meme erreur quà l'exercice précédent

### Peut-on remplacer le contenu de la méthode toString() de ColoredPoint via :

Oui on peut remplacer meme si ca affichera quand meme la methode to String de la méthode Point

### Quelle erreur obtient-on si l’on modifie la déclaration de la classe Point comme suit, expliquez :

public class Point extends ColoredPoint { 
    ...
}

Parce que coloredPoint dépend de la classe Point, c'est son parent, et non l'inverse 

### Quelle erreur obtient-on si on déclare final la classe Point :
public final class Point {
...
}

On n'obtient pas d'erreur

# Exercice 7

### Peut-on ajouter la ligne suivante au main ?

Object p3 = new Point(2, 4);

Oui cela est possible car un Point est de type Objet 

### Peut-on ajouter la ligne suivante au main ?

Object p4 = new ColoredPoint(2, 4, 0xFF0000FF);

cela ne marche pas car ColoredPoint dépends de Point qui dépend de Object

### Peut-on ajouter la ligne suivante au main ?
p.hashCode();

oui on peut, cela permet de renvoyer la valeur de hachage de l'objet sur lequel elle est invoquée, ici qui est l'objet P de type Point



















