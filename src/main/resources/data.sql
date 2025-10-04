-- Users (sans id)
INSERT INTO users (username, full_name) VALUES
                                            ('alice', 'Alice Martin'),
                                            ('bob',   'Bob Dupont');

-- Tasks (sans id)
INSERT INTO tasks (title, description, done, due_date, user_id) VALUES
                                                                    ('Acheter du lait', 'Demi-écrémé', FALSE, CURRENT_DATE, 1),
                                                                    ('Réviser Spring',  'Annotations JPA', FALSE, DATEADD('DAY', 3, CURRENT_DATE), 1),
                                                                    ('Footing',         '30 minutes', TRUE, DATEADD('DAY', -1, CURRENT_DATE), 2);
