CREATE TABLE categories (
    id          UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    slug        VARCHAR(50)  NOT NULL UNIQUE,
    name_en     VARCHAR(100) NOT NULL,
    name_ar     VARCHAR(100) NOT NULL,
    icon        VARCHAR(50) NOT NULL,
    sort_order  INT          NOT NULL DEFAULT 0,
    created_at  TIMESTAMPTZ  NOT NULL DEFAULT now()
);

INSERT INTO categories (slug, name_en, name_ar, icon, sort_order) VALUES 
    ('clothes', 'Clothes', 'ملابس', 'tshirt', 1),
    ('shoes', 'Shoes', 'أحذية', 'shoe', 2),
    ('accessories', 'Accessories', 'إكسسوارات', 'eyeglasses', 3),
    ('beauty', 'Beauty', 'تجميل', 'sparkles', 4),
    ('home', 'Home', 'المنزل', 'sofa', 5),
    ('food', 'Food', 'طعام', 'fork.knife', 6);