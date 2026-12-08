
INSERT INTO products
(id, name, subtitle, description, price, category, image, region, created_at)
VALUES
(1, 'Red Wine Alesia', 'Profundidade e elegância em sintonia',
'De cor rubi intensa e brilhante, Alesia revela aromas envolventes de frutas vermelhas maduras, notas sutis de especiarias e um delicado toque de carvalho. Encorpado e equilibrado.',
899.99, 'red',
'https://wrlwnjbrulmivjllqufy.supabase.co/storage/v1/object/public/imagens-projeto/image-wine-red-alesia.png',
'Itália', TIMESTAMP WITH TIME ZONE '2026-10-31 15:54:23.812866+00:00'),

(2, 'Larnache', 'Intensidade de sabor',
'De coloração rubi profunda com reflexos violáceos, revela aromas de frutas vermelhas maduras. No paladar, é encorpado e aveludado.',
999.99, 'red',
'https://wrlwnjbrulmivjllqufy.supabase.co/storage/v1/object/public/imagens-projeto/image-wine-red-larnache.png',
'Portugal', TIMESTAMP WITH TIME ZONE '2026-10-31 15:54:23.812866+00:00'),

(3, 'Vitalo Vermelho', 'Um brinde ao vermelho que desperta sentidos',
'De tom rubi intenso com reflexos violáceos, exala aromas de frutas vermelhas maduras, como morango e amora. No paladar, revela corpo médio e textura aveludada.',
2300.00, 'red',
'https://wrlwnjbrulmivjllqufy.supabase.co/storage/v1/object/public/imagens-projeto/image-wine-red-vitalo.png',
'Chile', TIMESTAMP WITH TIME ZONE '2026-10-31 15:54:23.812866+00:00'),

(4, 'Da Luz Branco', 'Leveza e frescor em cada taça',
'Um vinho branco aromático e delicado, com notas cítricas e um final fresco. Uma boa escolha para acompanhar momentos leves.',
189.90, 'white',
'https://wrlwnjbrulmivjllqufy.supabase.co/storage/v1/object/public/imagens-projeto/image-wine-da-luz.png',
'Brasil', TIMESTAMP WITH TIME ZONE '2026-10-31 15:54:23.812866+00:00'),

(5, 'Fresh Rosé', 'Aroma delicado, final refrescante',
'Rosé de perfil leve, cor delicada e notas de frutas vermelhas frescas. Sirva gelado para aproveitar todo o seu frescor.',
149.90, 'rose',
'https://wrlwnjbrulmivjllqufy.supabase.co/storage/v1/object/public/imagens-projeto/image-wine-fresh-rose.png',
'Brasil', TIMESTAMP WITH TIME ZONE '2026-10-31 15:54:23.812866+00:00'),

(17, 'Encanto da Serra', 'Cabernet Sauvignon de corpo médio e perfil elegante',
'De cor rubi intensa, apresenta aromas de frutas vermelhas maduras e notas de especiarias. Seus taninos equilibrados acompanham carnes assadas, massas e queijos curados.',
59.90, 'red',
'https://wrlwnjbrulmivjllqufy.supabase.co/storage/v1/object/public/imagens-projeto/Vinho%20Encanto%20da%20Serra%20com%20uvas%20e%20chocolate.png',
'Campanha Gaúcha, RS',
TIMESTAMP WITH TIME ZONE '2026-11-11 17:28:23.013+00:00');

ALTER TABLE products ALTER COLUMN id RESTART WITH 18;
