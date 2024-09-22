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

# Exercice 8

### Quelle erreur de compilation obtenez-vous si vous ajoutez :
System.out.println("test");

l'instruction super(x,y) doit être la première instruction dans un constructeur qui dépends d'une autre classe

### Quelle erreur de compilation obtenez-vous si vous supprimez la ligne : 
super(x,y);

l'instruction super(x,y) est utilisé afin d'appeler ou d'accéder à des membres définies sur l'objet parent. 

### Après avoir supprimé la ligne au point précédent, ajoutez dans la classe Point le constructeur suivant :
public Point() {
    this(0,0);
}

(je comprend pas la question car le constructeur point est déjà dans cet état, mais l'erreur reste la même)

# Exercice 9

### ... Qu’affiche ce programme ?

"constructor of A
constructor of B
constructor of C"

ce bout de code montre comment l'héritage fonctionne en Java avec les constructeurs, on remarque ici que chaque classe appelle automatiquement le constructeur de sa classe parente avant d'exécuter son propre code, c'est pour cela que le constructeur de la classe A est exécuter en premier, car c'est la place la plus haute dans la hiérarchie des classes. Ensuite c'est le constructeur B qui est appelé et enfin, le constructeur C qui s'éxecute 

###  Supprimez le constructeur de la classe C, qu’affiche maintenant le programme ?

"constructor of A
constructor of B"

c'est la même justification que la question juste en haut à la différence que là, la classe C a un constructeur par défaut qui fait appel automatiquement la classe B car elle hérite de cette classe. Sans même définir de constructeur dans C, les constructeurs A et B continuent à être appelés. 


### Après avoir remis le constructeur de la classe C, ajoutez dans chaque constructeur un appel explicite au constructeur de la super-classe (super();). Vérifiez que l’effet est bien identique

l'effet reste bien identique, car Java ajoute automatiquement des appels si on les mets pas explecitement 

### À votre avis, quelles sont les constructeurs de la classe Object ? Vérifiez en consultant la javadoc

public Object()

La classe Object est la classe racine de toutes les classes en Java. Toutes les classes en héritent directement ou indirectement. On remarque que le constructeur de la classe Object est un constructeur par défaut sans argument. 


# Exercice 10

### Qu’affiche ce programme ?

le point p est à (0,0) et n'est pas "pinned" donc il peut se déplacer. Ensuite, après le premier déplacement grace a la méthode move(), il est à (1,1).
Une fois qu'il est "pinned", il ne peut plus bouger, donc le deuxième appel à move() n'a pas d'effet, et le point reste donc a sa place (1,1)

### Selon vous, quelle méthode move est exécutée :
### ▷ celle de Point car la variable est déclarée de type Point ?
### ▷ celle de PinnablePoint car l’objet référencé par la variable à ce moment-là est de type PinnablePoint ?

c'est celle de PinnablePoint qui est exécuté car l'objet référencé par la variable à ce moment-là est de type PinnablePoint

### Ajoutez une exception à la méthode move. Quelle erreur obtenez-vous ?

 Cela crée un conflit parce que on ne peux pas surcharger une méthode de la classe parente avec une méthode qui ajoute une nouvelle exception vérifiée si l'originale ne l'a pas. Ici point ne déclare pas d'exeption, on ne peut donc pas ajouter throws exeption dans PinnablePoint 

 ### Remplacez Exception par une IllegalStateException. Avez-vous toujours une erreur ? Pourquoi ?
en remplaçant exception par IllegalStateException, on évite l'erreur de compilation parce que IllegalStateException est une exception non vérifiée. Cela fonctionne sans problème avec l'annotation @Override car la méthode parente n'a pas besoin de déclarer les exceptions non vérifiées.

### Retirez la clause throws (mais gardez le throw), avez–vous une erreur ? 

Non, ça marche parfaitement comme ça aussi car même si on enlève throw, la methode est toujours capable de lancer une exeption, en faisant ça c'est comme si je disais à Java que la méthode ne déclare pas d'exeption dans sa signature. 

### Remplacez le type de retour par PinnablePoint, avez-vous une erreur ?

Non, la méthode marche parfaitement, c'est juste que maintenant la valeur retourner sera de type PinnablePoint et non Point. 

### Remplacez le type de retour par Object, obtenez-vous une erreur ? pourquoi ?

Oui car la méthode move de PinnedPoint ne fais plus référence a Point donc cela cause un conflit entre les surcharges de méthode. 

###  Remplacez le modificateur d’accès public par protected, quelle erreur obtienton ?

Il faut que la méthode soit public car quand elle est protected, vu qu'elles ne sont pas dans le même package, il est impossible pour la méthode move() de PinnedPoint fasse référence à la méthode move() de Point

### Dans la méthode move, que fait l’appel "super.move(...);" ?

elle appel la méthode move de la classe parente Point. Ensuite elle effectue le déplacement des coordonnées x et y de l'objet PinnablePoint en fonction des valeurs dx et dy, mais seulement si l'objet n'est pas "pinned". Si l'objet est "pinned", le déplacement est empêché et une exception est levée.


# Exercice 11

### Ajoutez le mot clé protected devant la méthode move. Que constatez-vous ?

Cela entraîne une erreur de compilation, car une méthode d'interface ne peut pas être protected, elles sont implicitements Public et doivent l'être 

### Remplacez protected par public. Que constatez-vous ?

Elles sont implicitements publique, le fait de préciser ne change rien. 

### Modifiez la déclaration de la classe Point afin qu’elle implémente l’interface Movable :

public class Point implements Movable {
    ...
}

### Remplacez Point par Movable dans les déclarations de TestPolymorphisme. Qu’affiche le programme ?

Le programme affiche qu'il y a un problème entre les valeurs de retour car l'implémentation de movable et la classe point n'as pas le même type de retour. 



















