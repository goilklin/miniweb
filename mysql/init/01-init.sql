SET NAMES utf8mb4;
CREATE TABLE `reponses` (
    `id` INT NOT NULL AUTO_INCREMENT,
    `contenu` VARCHAR(255) COLLATE utf8mb4_unicode_ci NOT NULL,
    PRIMARY KEY (`id`)
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_unicode_ci;

INSERT INTO `reponses` (`id`, `contenu`) VALUES
    (1, 'Bonjour ! Tu as contacté le backend Java.'),
    (2, 'Bienvenue sur mon miniweb !'),
    (3, 'La réponse provient de MySQL.'),
    (4, 'Java et MySQL communiquent correctement !'),
    (5, 'Voici une réponse sélectionnée aléatoirement.');
