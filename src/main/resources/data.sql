INSERT INTO MEAL(NAME, DESCRIPTION, PRICE, NORMATIVE)
VALUES('Döner Kebab', 'Spiced lamb, beef
                "or chicken roasted on a vertical
                "rotisserie and shaved into thin
                "slices, commonly served in flatbreads,
                wraps, or rice plates.',
       7.00, 200);

INSERT INTO ALLERGEN(NAME) VALUES('Milk');
INSERT INTO ALLERGEN(NAME) VALUES('Eggs');
INSERT INTO ALLERGEN(NAME) VALUES('Fish');
INSERT INTO ALLERGEN(NAME) VALUES('Crustacean Shellfish');
INSERT INTO ALLERGEN(NAME) VALUES('Tree Nuts (e.g., almonds, walnuts, pecans)');
INSERT INTO ALLERGEN(NAME) VALUES('Peanuts');
INSERT INTO ALLERGEN(NAME) VALUES('Wheat');
INSERT INTO ALLERGEN(NAME) VALUES('Soybeans');
INSERT INTO ALLERGEN(NAME) VALUES('Sesame');

INSERT INTO ALLERGEN(NAME) VALUES('Celery');
INSERT INTO ALLERGEN(NAME) VALUES('Mustard');
INSERT INTO ALLERGEN(NAME) VALUES('Lupin');
INSERT INTO ALLERGEN(NAME) VALUES('Sulphites / Sulphur Dioxide');
INSERT INTO ALLERGEN(NAME) VALUES('Molluscs');

INSERT INTO ALLERGEN(NAME) VALUES('Pollen (grass, trees, weeds)');
INSERT INTO ALLERGEN(NAME) VALUES('Dust Mites');
INSERT INTO ALLERGEN(NAME) VALUES('Animal Dander (cats, dogs, etc.)');
INSERT INTO ALLERGEN(NAME) VALUES('Mold');

INSERT INTO ALLERGEN(NAME) VALUES('Latex');
INSERT INTO ALLERGEN(NAME) VALUES('Penicillin / Antibiotics');
INSERT INTO ALLERGEN(NAME) VALUES('Insect Venom (bees, wasps)');

INSERT INTO MEAL_ALLERGEN(meal_id, allergen_id)
VALUES(
SELECT id FROM MEAL WHERE NAME = 'Döner Kebab',
SELECT id FROM ALLERGEN WHERE NAME = 'Milk');