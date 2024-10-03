# Question 1

### Donner une expression lambda permettant de filter les personnes dont le nom commence par la lettre J.

List<Person> filteredList = filter(myList, Person p -> {return p.getLastName().charAt(0) == 'J'});

### Donner une expression lambda permettant de filter les personnes dont le nom commence par la lettre J et dont l’âge est inférieur à 50.

List<Person> filteredList = filter(myList, Person p -> {return p.getLastName().charAt(0) == 'J' && p.getAge() < 50 });

# Question 2

### Simplifiez le code grâce à l’utilisation d’une expression lambda pour définir le comparateur.

List<String>filteredList = filter(myList, String word1 , String word2 -> {return word1.lenght() == word2.lenght()})

List<String> filteredList = myList.stream()
    .filter(word1 -> word1.lenght() == word2.lenght();)
    .toList();


### Donnez une expression lambda pour trier la liste en fonction de l’ordre alphabétique de la première lettre.

list.sort(word1,word2)-> charactere.compare(word1.toLowerCase.charAt(0),word2.toLowerCase.charAt(0));

# Question 3

### Reprenons la classe ComparatorExample . Parmi les expressions lambda suivantes, lesquelles sont acceptées par le compilateur ?

l'exemple numéro 3 et le 9 qui sont valide. 




