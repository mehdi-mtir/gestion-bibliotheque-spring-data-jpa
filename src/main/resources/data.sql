-- Insertion de quelques auteurs
INSERT INTO auteur (nom, prenom, date_naissance, nationalite) VALUES
('Hugo', 'Victor', '1802-02-26', 'Française'),
('Sand', 'George', '1804-07-01', 'Française'),
('Camus', 'Albert', '1913-11-07', 'Française'),
('Orwell', 'George', '1903-06-25', 'Britannique');

-- Insertion de quelques livres
INSERT INTO livre (titre, isbn, annee_publication, nombre_pages, auteur_id) VALUES
('Les Misérables', '978-2-07-040543-1', 1862, 1232, 1),
('Notre-Dame de Paris', '978-2-07-040546-2', 1831, 940, 1),
('La Mare au Diable', '978-2-07-036002-1', 1846, 180, 2),
('L''Étranger', '978-2-07-036002-2', 1942, 184, 3),
('La Peste', '978-2-07-036002-3', 1947, 347, 3),
('1984', '978-2-07-036002-4', 1949, 328, 4),
('La Ferme des animaux', '978-2-07-036002-5', 1945, 112, 4);

