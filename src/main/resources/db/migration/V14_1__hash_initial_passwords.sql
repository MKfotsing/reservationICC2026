-- V2_2 crée bob et anna avec le mot de passe '12345678' en clair : la connexion (BCrypt) le refuse.
-- On le remplace par sa version hachée (celle laissée en commentaire dans V2_2), le mot de passe reste 12345678.
-- Seuls les mots de passe pas encore hachés sont modifiés : un mot de passe déjà changé reste intact.
UPDATE `users`
SET `password` = '$2a$12$EyDxX5wWsrJGIyo2MFIRR.LqLmmqssUdPgwasMrG7TvZmjW9ECeLW'
WHERE `login` IN ('bob', 'anna')
  AND `password` NOT LIKE '$2%';
