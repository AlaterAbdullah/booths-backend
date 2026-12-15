-- Booths
CREATE TABLE booths (
    id                UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    slug              VARCHAR(80)  NOT NULL UNIQUE,
    name              VARCHAR(100) NOT NULL,
    about             TEXT,
    is_home_business  BOOLEAN      NOT NULL DEFAULT false,
    city              VARCHAR(80),
    area              VARCHAR(80),
    logo_url          TEXT,
    cover_url         TEXT,
    rating_average    NUMERIC(2,1) NOT NULL DEFAULT 0,
    rating_count      INT          NOT NULL DEFAULT 0,
    status            VARCHAR(20)  NOT NULL DEFAULT 'LIVE' CHECK (status IN ('PENDING', 'LIVE', 'PAUSED')),
    created_at        TIMESTAMPTZ  NOT NULL DEFAULT now()
);

-- Products: each belongs to one booth and one category.
CREATE TABLE products (
    id           UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    booth_id     UUID         NOT NULL REFERENCES booths(id) ON DELETE CASCADE,
    category_id  UUID         NOT NULL REFERENCES categories(id),
    name         VARCHAR(160) NOT NULL,
    description  TEXT,
    currency     VARCHAR(3)   NOT NULL DEFAULT 'JOD',
    is_active    BOOLEAN      NOT NULL DEFAULT true,
    created_at   TIMESTAMPTZ  NOT NULL DEFAULT now(),
    -- Lets reviews check that a product belongs to the booth they name.
    UNIQUE (id, booth_id)
);
CREATE INDEX idx_products_booth_id ON products(booth_id);
CREATE INDEX idx_products_category_id ON products(category_id);

-- Variants: one row per option combination (size, color, scent, weight...), each with its own price and stock.
CREATE TABLE product_variants (
    id                UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    product_id        UUID          NOT NULL REFERENCES products(id) ON DELETE CASCADE,
    options           JSONB         NOT NULL DEFAULT '{}',
    price             NUMERIC(10,3) NOT NULL CHECK (price >= 0),
    compare_at_price  NUMERIC(10,3) CHECK (compare_at_price IS NULL OR compare_at_price > price),
    stock             INT           NOT NULL DEFAULT 0 CHECK (stock >= 0),
    sort_order        INT           NOT NULL DEFAULT 0
);
CREATE INDEX idx_product_variants_product_id ON product_variants(product_id);

-- Images: a product's photos, optionally tied to one variant (e.g. the Black photos).
CREATE TABLE product_images (
    id          UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    product_id  UUID NOT NULL REFERENCES products(id) ON DELETE CASCADE,
    variant_id  UUID REFERENCES product_variants(id) ON DELETE SET NULL,
    url         TEXT NOT NULL,
    sort_order  INT  NOT NULL DEFAULT 0
);
CREATE INDEX idx_product_images_product_id ON product_images(product_id);

-- Reviews: a shopper's rating of a booth, optionally about one of its products.
-- product_id empty  = a review of the booth itself (service, delivery, packaging).
-- product_id filled = a review of that product, which must belong to the same booth.
CREATE TABLE reviews (
    id           UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    booth_id     UUID        NOT NULL REFERENCES booths(id) ON DELETE CASCADE,
    product_id   UUID,
    author_name  VARCHAR(80) NOT NULL,
    rating       INT         NOT NULL CHECK (rating BETWEEN 1 AND 5),
    comment      TEXT,
    created_at   TIMESTAMPTZ NOT NULL DEFAULT now(),
    FOREIGN KEY (product_id, booth_id) REFERENCES products(id, booth_id) ON DELETE CASCADE
);
CREATE INDEX idx_reviews_booth_id ON reviews(booth_id);
CREATE INDEX idx_reviews_product_id ON reviews(product_id);

-- ---------- Sample data ----------

INSERT INTO booths (slug, name, about, is_home_business, city, rating_average, rating_count) VALUES
    ('albarqawy-academy', 'Al Barqawy Academy', 'Mini martial arts store.',                            false, 'Amman', 4.8, 1),
    ('kuwait-abayat',     'Kuwait Abayat',      'Kuwaiti style abayas.',                               false, 'Amman', 4.6, 0),
    ('leo-jeans',         'Leo Jeans',          'Old school, classic jeans (Lee, Wrangler, Levi''s).', false, 'Amman', 4.8, 0),
    ('yazan-watches',     'Yazan Watches',      'Modern watches with high quality.',                   true,  'Amman', 4.3, 0),
    ('foot-locker',       'Foot Locker',        'Original shoe brands.',                               false, 'Amman', 4.9, 0),
    ('bath-and-body',     'Bath and Body',      'Body care and fragrances.',                           false, 'Amman', 4.4, 1),
    ('abdeen-home',       'Abdeen Home',        'Furniture for every room.',                           false, 'Amman', 4.9, 0),
    ('alhaj-hussein',     'Al Haj Hussein',     'Grills and Iraqi kebab.',                             false, 'Amman', 4.9, 0);

-- Products: which booth, which category. Leo Jeans sells clothes AND accessories (belts).
INSERT INTO products (booth_id, category_id, name, description)
SELECT b.id, c.id, p.name, p.description
FROM (VALUES
    ('albarqawy-academy', 'clothes',     'Kyokushin Karate Uniform', 'High quality karate uniform.'),
    ('kuwait-abayat',     'clothes',     'Black Kuwaiti Abaya',      NULL),
    ('leo-jeans',         'clothes',     'Straight Jeans',           'Old school straight jeans (Lee).'),
    ('leo-jeans',         'accessories', 'Leather Belt',             NULL),
    ('foot-locker',       'shoes',       'White Sneakers',           NULL),
    ('bath-and-body',     'beauty',      'Body Lotion',              NULL),
    ('yazan-watches',     'accessories', 'Fitron Watch',             NULL),
    ('abdeen-home',       'home',        'Study Table',              'A desk for studying and working.'),
    ('alhaj-hussein',     'food',        'Iraqi Kebab',              NULL)
) AS p(booth_slug, category_slug, name, description)
JOIN booths b ON b.slug = p.booth_slug
JOIN categories c ON c.slug = p.category_slug;

-- Variants: each category uses the options that make sense for it.
INSERT INTO product_variants (product_id, options, price, compare_at_price, stock, sort_order)
SELECT p.id, v.options::jsonb, v.price, v.compare_at_price, v.stock, v.sort_order
FROM (VALUES
    -- Clothes: Size (and Color when there's a choice)
    ('Kyokushin Karate Uniform', '{"Size": "150 cm"}',                        10, NULL, 5, 1),
    ('Kyokushin Karate Uniform', '{"Size": "160 cm"}',                        10, NULL, 5, 2),
    ('Kyokushin Karate Uniform', '{"Size": "170 cm"}',                        12, NULL, 3, 3),
    ('Black Kuwaiti Abaya',      '{"Size": "M"}',                             30, NULL, 4, 1),
    ('Black Kuwaiti Abaya',      '{"Size": "L"}',                             30, NULL, 4, 2),
    ('Straight Jeans',           '{"Waist": "30", "Color": "Blue"}',          15, NULL, 6, 1),
    ('Straight Jeans',           '{"Waist": "32", "Color": "Blue"}',          15, NULL, 6, 2),
    ('Straight Jeans',           '{"Waist": "32", "Color": "Black"}',         15, NULL, 0, 3),
    -- Shoes: Size
    ('White Sneakers',           '{"Size": "41"}',                            39, NULL, 2, 1),
    ('White Sneakers',           '{"Size": "42"}',                            39, NULL, 5, 2),
    ('White Sneakers',           '{"Size": "43"}',                            39, NULL, 1, 3),
    -- Accessories: Length or Color
    ('Leather Belt',             '{"Length": "100 cm"}',                       5, NULL, 8, 1),
    ('Fitron Watch',             '{"Color": "Black"}',                        10,   15, 4, 1),
    ('Fitron Watch',             '{"Color": "Silver"}',                       10,   15, 4, 2),
    -- Beauty: Scent and Volume
    ('Body Lotion',              '{"Scent": "Vanilla", "Volume": "236 ml"}',   8, NULL, 9, 1),
    ('Body Lotion',              '{"Scent": "Vanilla", "Volume": "473 ml"}',  14, NULL, 4, 2),
    -- Home: Color
    ('Study Table',              '{"Color": "White"}',                         7, NULL, 3, 1),
    ('Study Table',              '{"Color": "Oak"}',                           7, NULL, 3, 2),
    -- Food: Weight
    ('Iraqi Kebab',              '{"Weight": "500 g"}',                       12, NULL, 20, 1),
    ('Iraqi Kebab',              '{"Weight": "1 kg"}',                        23, NULL, 20, 2)
) AS v(product_name, options, price, compare_at_price, stock, sort_order)
JOIN products p ON p.name = v.product_name;

-- Reviews: one about a product, one about a booth itself.
INSERT INTO reviews (booth_id, product_id, author_name, rating, comment)
SELECT p.booth_id, p.id, 'Omar', 5, 'Strong fabric, perfect for training.'
FROM products p
WHERE p.name = 'Kyokushin Karate Uniform';

INSERT INTO reviews (booth_id, author_name, rating, comment)
SELECT b.id, 'Lina', 4, 'Fast delivery and nicely packed.'
FROM booths b
WHERE b.slug = 'bath-and-body';