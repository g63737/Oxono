# Question 1 
### Donnez une expression régulière qui valide :

#### 1. un matricule de l’ESI, par exemple g12345 est un matricule valide; 

^[g][0-9]{5}$

#### 2. une liste de matricule de l’ESI, chacun étant séparé du suivant par un espace; 

^([g][0-9]{5}(\s|$))+

#### 3. une texte qui commence par «Bonjour» et termine par «merci.» : «Bonjour, nous avons bien reçu votre message, merci.» est un texte qui match ; 

^[B][o][n][j][o][u][r](.|[\s])*[m][e][r][c][i][\.]$

#### 4. les commande de type add circle 12 10 5 r, à savoir la chaîne de caractère add suivie d’un (ou plusieurs espaces), suivi de circle suivi de trois nombres naturels puis un unique caractère; 

^[a][d][d]\s+[c][i][r][c][l][e]\s+\d+\s+\d+\s+\d+\s+[a-zA-Z]$

#### 5. les commandes de type move 11-5 3 (qui permet de bouger la forme numéro 12 de-5 sur l’axe des x et de 3 sur l’axe des y). Les deux derniers nombres peuvent donc être négatifs (pas le premier).

^[m][o][v][e]\s+[0-9]+s[-]

## Question n°2

Le *group zéro* contient :

*???: 16-09-2024*