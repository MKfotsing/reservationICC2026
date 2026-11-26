-- Les rôles sont désormais dans user_role : l'ancienne colonne n'est plus utilisée
ALTER TABLE `users` DROP COLUMN `role`;
