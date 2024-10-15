# Question 1

### Quelle erreur lève le compilateur si vous tentez d’ajouter la ligne ci-dessus ?

le compilateur nous dit qu'on e peux pas changer de type car la variable box a été initialisé pour y mettre des entiers et non des doubles

### Lors de l’instanciation et de l’assignation à la ligne Box Integer box = new Box Integer (new Integer(42)); quel avertissement donne le compilateur ?

Le paramètre Integer est redondant, on est plus obligé d'écrire ce code comme ça.

# Question 2 

### À votre avis, le type Box Integer est-il un sous-type du type Box Object ? En d’autres mots, peut-on écrire Box Object box = new Box<Integer>(42);

non on ne peut pas ecrire ca comme ca car box Integer n'est pas un sous type de box Object

# Question 3

### 1. Quelle erreur lève le compilateur à la ligne 6 ?
non on ne peut pas ecrire ca comme ca car box Integer n'est pas un sous type de box Object donc elle ne peut pas convertir le type 

### 2. Remplacez la ligne 6 par Box<Integer> box = new Box<Integer>(new Integer(42)); quelle erreur lève maintenant le compilateur et à quelle ligne ?

l'erreur maintenant nous dis que Integer est redondant, on n'écrit plus de cette manière depuis la version récente de java

# Question 4 

### Quelle erreur lève le compilateur et à quelle ligne ?
 
le compilateur ne peux as accepter de mettre quoi que ce soitcomme élément dans box. Dans ce cas, la methode setElement est donc inutilisable. 

# Question 5 

### . Quelle erreur signale le compilateur si l’on retire extends Comparable<T> dans l’entête de la classe comme suit ? public class Pair<T>...

on est obligé de faire un extends Comparable si on veut utilisé la methode compareTo de la methode ordered


# Question 6

### Quelle erreur lève le compilateur si l’on remplace la 1er ligne du main par la ligne suivante ? Pourquoi ? Pair<Number> pair = new Pair<>(new Integer(32), new Integer(42));

car le type de variable Number n'est pas compatible avec le type variable T car c'est une classe abstraite qui ne définit pas de comparaison entre les differents type de nombres

# Question 7

###  Voici un en-tête de méthode générique de la classe Collections :
### static <T> void copy(List<? super T> d, List<? extends T> s)
### Cette méthode est plus générale que la méthode :


````public class App {````

````    static <T> void copy(List<? super T> d, List<? extends T> s) {````

````        d.addAll(s);````

````    }````

````    public static void main(String[] args) {````

````        List<Number> d = new ArrayList<>();````

````        List<Integer> s = new ArrayList<>();````

````        s.add(1);````

````        s.add(2);````

````        s.add(3);````

````        copy(d, s);````

````        System.out.println(d);````

````    }````

````}`

### static <T> void copy2(List<T> d, List<T> s)
### Pour montrer cela, donnez un exemple d’appel de la méthode copy tel que le type e d est différent du type de s.



````    public static void main(String[] args) {````

````        List<Integer> s = new ArrayList<>();````

````        Comparator<Integer> c = Comparator.naturalOrder();````

````        s.add(19);````

````        s.add(25);````

````        s.add(3);````

````        s.add(153);````

````        s.add(-8);````

````        System.out.println(s);````

````        sort(s, c);````

````        System.out.println(s);````

````    }````

````}````










