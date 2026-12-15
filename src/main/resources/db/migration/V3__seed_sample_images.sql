-- Sample images for local development, so the app has something to show.
-- picsum.photos returns a stable random photo per "seed" name; swap for real
-- uploaded images once booth owners can add their own.

UPDATE booths
SET logo_url  = 'https://picsum.photos/seed/' || slug || '-logo/200/200',
    cover_url = 'https://picsum.photos/seed/' || slug || '-cover/1200/400';

-- One main photo per product.
INSERT INTO product_images (product_id, url, sort_order)
SELECT p.id,
       'https://picsum.photos/seed/' || replace(lower(p.name), ' ', '-') || '/600/600',
       1
FROM products p;

-- Fitron Watch: an extra photo for each color variant, to exercise variant_id.
INSERT INTO product_images (product_id, variant_id, url, sort_order)
SELECT pv.product_id,
       pv.id,
       'https://picsum.photos/seed/fitron-watch-' || lower(pv.options ->> 'Color') || '/600/600',
       1 + pv.sort_order
FROM product_variants pv
JOIN products p ON p.id = pv.product_id
WHERE p.name = 'Fitron Watch';
