# Rapport d'audit d'accessibilité – Application PokéQuiz

## 1. Corrections appliquées

| N° | Écran | Problème | Correction |
| --- | --- | --- | --- |
| 1 | Barre du haut | Le bouton retour est une petite flèche (20 × 20 dp) sans nom pour les lecteurs d'écran. | Vrai bouton de 48 dp, annoncé « Retour ». |
| 2 | Tous | Aucun titre n'est déclaré, ce qui empêche la navigation par titres. | Les titres principaux sont déclarés comme tels. |
| 3 | Accueil | L'interrupteur du mode silhouette est réduit à 26 × 16 dp. | Taille normale ; toute la ligne est cliquable. |
| 4 | Accueil, quiz, fiche | « Classement », « Indice » et « Retour » sont de simples textes cliquables, petits et sans rôle de bouton. | Remplacés par de vrais boutons. |
| 5 | Quiz | La description de l'image est son adresse web, qui contient le numéro du Pokémon et donne donc la réponse. | Description adaptée (« Pokémon mystère », puis son nom). |
| 6 | Quiz | L'étiquette du champ de réponse disparaît dès qu'on commence à écrire. | Étiquette toujours visible. |
| 7 | Résultat | « Bonne réponse » ou « Mauvaise réponse » n'est jamais lu par les lecteurs d'écran. | Le résultat est annoncé dès qu'il s'affiche. |
| 8 | Pseudo | Le message d'erreur (pseudo vide ou trop long) ne s'affiche jamais. | Le message s'affiche sous le champ et est lu. |
| 9 | Pokédex | Toutes les cartes sont annoncées « carte ». | Chaque carte est annoncée avec son numéro et son nom. |
| 10 | Pokédex | Le compteur de Pokémon est écrit en 8 sp. | Taille normale (14 sp). |
| 11 | Classement | Le score du joueur n'est signalé que par une couleur, et chaque ligne est lue case par case. | Ajout de « (Toi) » ; chaque ligne est lue d'un bloc. |
| 12 | Fiche | Les étiquettes de type sont annoncées comme des boutons qui ne font rien. | Étiquettes simples, non cliquables. |
| 13 | Thème | Plusieurs contrastes sont très faibles : texte gris 1,85:1, vert « bonne réponse » 1,76:1, texte jaune du bonus 1,49:1, texte blanc sur certains types jusqu'à 1,50:1. | Couleurs corrigées : tous ces textes dépassent désormais 5:1. |
| 14 | Chargement, erreurs | Les indicateurs de chargement et les erreurs ne sont pas annoncés. | Ils sont nommés et annoncés. |
| 15 | Web, Android | La page web est déclarée en anglais et le nom de l'application est « Pokequizz ». | Langue française, nom « PokéQuiz ». |

## 2. Textes restant à corriger

| Clé | Texte actuel | Texte proposé (FR / EN) | Raison |
| --- | --- | --- | --- |
| `leaderboard_you` | absente | Toi / You | Nécessaire à la correction 11. **Sans cette clé, le projet ne compile pas.** |
| `back` | < | Retour / Back | « < » est lu « inférieur à ». |
| `pokemon_artwork` | img\_artwork\_png | `Illustration de %1$s` / `Artwork of %1$s` | Un nom de fichier est lu à la place d'une description. |
| `mystery_pokemon` | image | Pokémon mystère à deviner / Mystery Pokémon to guess | Description sans information. |
| `leaderboard_rank` | Classement | Rang / Rank | La colonne porte le même nom que l'écran. |

## 3. Problèmes restant à traiter

Ces problèmes demandent des modifications plus importantes. Ils n'ont pas été corrigés.

| Priorité | Problème | Solution proposée |
| --- | --- | --- |
| Haute | Le quiz repose uniquement sur l'image : une personne aveugle ne peut pas jouer. | Ajouter un mode avec des indices non visuels fournis par PokéAPI : cri du Pokémon, description, types. |
| Haute | Le bonus de rapidité (10 secondes) désavantage les personnes qui utilisent un lecteur d'écran ou qui ont des difficultés motrices. | Ajouter une option pour désactiver ou allonger le chronomètre. |
| Moyenne | Quand on passe de la question au résultat, le lecteur d'écran reste sur un élément qui a disparu. | Placer le focus sur le titre du nouveau contenu (`FocusRequester`). |
| Moyenne | Avec un texte agrandi, les colonnes du classement et les choix de l'accueil débordent. | Supprimer les largeurs fixes et utiliser un `FlowRow` sur l'accueil. |
| Moyenne | Les barres de progression n'ont pas de nom, et la barre jaune du bonus est peu visible. | Ajouter une description et utiliser une couleur plus foncée. |
| Moyenne | Les animations ne respectent pas le réglage « Réduire les animations » du système. | Lire ce réglage sur chaque plateforme et désactiver les animations s'il est actif. |
| Faible | La police pixelisée des titres est difficile à lire. | La réserver au logo de l'application. |
| Faible | Les noms de types sont en anglais dans une interface en français. | Les traduire dans les fichiers de textes. |
| Faible | Aucun test automatique ne vérifie l'accessibilité. | Ajouter des tests d'interface Compose. |

## 4. Conclusion

Avant l'audit, l'application était difficile à utiliser avec un lecteur d'écran : informations importantes non lues, message d'erreur invisible et contrastes insuffisants. Les quinze corrections appliquées règlent ces problèmes, à condition de mettre aussi à jour les textes de la section 4. Les deux points les plus importants qui restent à traiter sont l'absence d'alternative à l'image pour les personnes aveugles et la limite de temps du bonus.
