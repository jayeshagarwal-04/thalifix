-- ThaliFix seed data v1 (Day 1)
-- Foods Jayesh actually eats. Prices are approximate Indian-market rates,
-- to be corrected with real local prices. Nutrition values are per 100g
-- (dry weight for dal/rice/atta/oats/soya; egg and banana per piece below).

INSERT INTO food_items (name, calories, protein, carbs, fats, fiber) VALUES
  ('Soya chunks',    345, 52.0, 33.0,  0.5, 13.0),
  ('Egg',            155, 13.0,  1.1, 11.0,  0.0),
  ('Milk (toned)',    60,  3.2,  4.8,  3.0,  0.0),
  ('Arhar dal',      343, 22.0, 57.0,  1.5, 15.0),
  ('Rice',           360,  6.7, 80.0,  0.6,  1.3),
  ('Atta',           340, 12.0, 72.0,  1.7, 11.0),
  ('Oats',           389, 16.9, 66.0,  6.9, 10.6),
  ('Banana',          89,  1.1, 23.0,  0.3,  2.6),
  ('Dahi',            60,  3.5,  4.7,  3.3,  0.0),
  ('Roasted chana',  360, 19.0, 58.0,  5.0, 12.0),
  ('Peanuts',        567, 26.0, 16.0, 49.0,  8.5);

-- Approximate prices (INR): price for quantity in unit
INSERT INTO food_prices (food_id, price, quantity, unit)
SELECT id, 200, 1, 'kg'    FROM food_items WHERE name = 'Soya chunks';
INSERT INTO food_prices (food_id, price, quantity, unit)
SELECT id, 7,   1, 'piece' FROM food_items WHERE name = 'Egg';
INSERT INTO food_prices (food_id, price, quantity, unit)
SELECT id, 60,  1, 'litre' FROM food_items WHERE name = 'Milk (toned)';
INSERT INTO food_prices (food_id, price, quantity, unit)
SELECT id, 140, 1, 'kg'    FROM food_items WHERE name = 'Arhar dal';
INSERT INTO food_prices (food_id, price, quantity, unit)
SELECT id, 60,  1, 'kg'    FROM food_items WHERE name = 'Rice';
INSERT INTO food_prices (food_id, price, quantity, unit)
SELECT id, 45,  1, 'kg'    FROM food_items WHERE name = 'Atta';
INSERT INTO food_prices (food_id, price, quantity, unit)
SELECT id, 90,  400, 'g'   FROM food_items WHERE name = 'Oats';
INSERT INTO food_prices (food_id, price, quantity, unit)
SELECT id, 60,  12, 'piece' FROM food_items WHERE name = 'Banana';
INSERT INTO food_prices (food_id, price, quantity, unit)
SELECT id, 35,  400, 'g'   FROM food_items WHERE name = 'Dahi';
INSERT INTO food_prices (food_id, price, quantity, unit)
SELECT id, 160, 1, 'kg'    FROM food_items WHERE name = 'Roasted chana';
INSERT INTO food_prices (food_id, price, quantity, unit)
SELECT id, 140, 1, 'kg'    FROM food_items WHERE name = 'Peanuts';
