-- ThaliFix database schema v1 (Day 1)
-- Rule: nutrition & budget numbers are calculated in Spring Boot + SQL, never by the LLM.

CREATE TABLE users (
    id            BIGINT PRIMARY KEY AUTO_INCREMENT,
    name          VARCHAR(100) NOT NULL,
    email         VARCHAR(150) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    created_at    TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE user_profiles (
    user_id         BIGINT PRIMARY KEY REFERENCES users(id),
    height_cm       DECIMAL(5,1) NOT NULL,
    weight_kg       DECIMAL(5,1) NOT NULL,
    age             INT NOT NULL,
    gender          VARCHAR(10) NOT NULL,
    activity_level  VARCHAR(20) NOT NULL,   -- sedentary / light / moderate / active
    goal            VARCHAR(20) NOT NULL,   -- bulking / cutting / maintaining
    monthly_budget  INT NOT NULL,           -- in INR
    diet_type       VARCHAR(10) NOT NULL,   -- veg / non-veg
    mess_or_self    VARCHAR(10) NOT NULL    -- mess / self-cook
);

-- Calculated in Java (BMR/TDEE + macros), stored so history stays stable
CREATE TABLE nutrition_targets (
    user_id    BIGINT PRIMARY KEY REFERENCES users(id),
    calories   INT NOT NULL,
    protein_g  INT NOT NULL,
    carbs_g    INT NOT NULL,
    fats_g     INT NOT NULL,
    fiber_g    INT NOT NULL,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Nutrition per 100g
CREATE TABLE food_items (
    id       BIGINT PRIMARY KEY AUTO_INCREMENT,
    name     VARCHAR(100) NOT NULL,
    calories DECIMAL(6,1) NOT NULL,
    protein  DECIMAL(5,1) NOT NULL,
    carbs    DECIMAL(5,1) NOT NULL,
    fats     DECIMAL(5,1) NOT NULL,
    fiber    DECIMAL(5,1) NOT NULL,
    iron_mg  DECIMAL(5,2),
    b12_mcg  DECIMAL(5,2)
);

-- Indian-market prices, e.g. soya chunks 200 INR per 1 kg
CREATE TABLE food_prices (
    food_id  BIGINT REFERENCES food_items(id),
    price    DECIMAL(8,2) NOT NULL,
    quantity DECIMAL(8,2) NOT NULL,
    unit     VARCHAR(10) NOT NULL,          -- kg / litre / piece
    PRIMARY KEY (food_id)
);

CREATE TABLE meal_logs (
    id         BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id    BIGINT NOT NULL REFERENCES users(id),
    logged_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    source     VARCHAR(10) NOT NULL,        -- photo / text / manual
    raw_input  TEXT                         -- original Hinglish text or photo ref
);

CREATE TABLE meal_log_items (
    meal_log_id BIGINT NOT NULL REFERENCES meal_logs(id),
    food_id     BIGINT NOT NULL REFERENCES food_items(id),
    quantity_g  DECIMAL(6,1) NOT NULL,
    PRIMARY KEY (meal_log_id, food_id)
);

CREATE TABLE budget_plans (
    id           BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id      BIGINT NOT NULL REFERENCES users(id),
    month        VARCHAR(7) NOT NULL,       -- YYYY-MM
    total_budget INT NOT NULL
);

CREATE TABLE grocery_list_items (
    plan_id    BIGINT NOT NULL REFERENCES budget_plans(id),
    food_id    BIGINT NOT NULL REFERENCES food_items(id),
    quantity   DECIMAL(8,2) NOT NULL,
    unit       VARCHAR(10) NOT NULL,
    approx_cost DECIMAL(8,2) NOT NULL,
    PRIMARY KEY (plan_id, food_id)
);

CREATE TABLE mess_menus (
    user_id     BIGINT NOT NULL REFERENCES users(id),
    day_of_week VARCHAR(10) NOT NULL,
    meal        VARCHAR(10) NOT NULL,       -- breakfast / lunch / dinner
    items       TEXT NOT NULL,
    PRIMARY KEY (user_id, day_of_week, meal)
);
