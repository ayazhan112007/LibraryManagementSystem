CREATE DATABASE library_db;

\c library_db

-- Кітаптар
CREATE TABLE IF NOT EXISTS books (
    id        SERIAL PRIMARY KEY,
    title     VARCHAR(150) NOT NULL,
    author    VARCHAR(100) NOT NULL,
    genre     VARCHAR(50),
    year      INT,
    quantity  INT NOT NULL CHECK (quantity >= 0),
    available INT NOT NULL CHECK (available >= 0)
);

-- Оқырмандар
CREATE TABLE IF NOT EXISTS readers (
    id        SERIAL PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    phone     VARCHAR(20),
    email     VARCHAR(100)
);

-- Кітап беру / қайтару
CREATE TABLE IF NOT EXISTS loans (
    id          SERIAL PRIMARY KEY,
    book_id     INT NOT NULL REFERENCES books(id),
    reader_id   INT NOT NULL REFERENCES readers(id),
    loan_date   DATE NOT NULL DEFAULT CURRENT_DATE,
    return_date DATE,
    status      VARCHAR(20) NOT NULL DEFAULT 'Берілді'
);

INSERT INTO books (title, author, genre, year, quantity, available) VALUES
    ('Абай жолы', 'Мұхтар Әуезов', 'Роман', 1942, 3, 3),
    ('Көшпенділер', 'Ілияс Есенберлин', 'Тарихи роман', 1976, 2, 2),
    ('Қан мен тер', 'Әбдіжәміл Нұрпейісов', 'Роман', 1970, 1, 1),
    ('Менің атым Қожа', 'Бердібек Соқпақбаев', 'Балалар әдебиеті', 1957, 4, 4),
    ('Қараш-Қараш оқиғасы', 'Мұхтар Әуезов', 'Повесть', 1927, 2, 2),
    ('Ақ кеме', 'Шыңғыс Айтматов', 'Повесть', 1970, 3, 3),
    ('Жау жағадан алғанда', 'Ілияс Есенберлин', 'Роман', 1974, 2, 2),
    ('Өлеңдер жинағы', 'Абай Құнанбайұлы', 'Поэзия', 1909, 5, 5),
    ('Бақытсыз Жамал', 'Міржақып Дулатов', 'Роман', 1910, 1, 1),
    ('Ұшқан ұя', 'Бауыржан Момышұлы', 'Мемуар', 1975, 2, 2),
    ('Кішкентай ханзада', 'Антуан де Сент-Экзюпери', 'Ертегі', 1943, 4, 4),
    ('1984', 'Джордж Оруэлл', 'Антиутопия', 1949, 2, 2),
    ('Ақбілек', 'Жүсіпбек Аймауытов', 'Роман', 1928, 2, 2),
    ('Шерлок Холмс', 'Артур Конан Дойл', 'Детектив', 1892, 3, 3);

INSERT INTO readers (full_name, phone, email) VALUES
    ('Айгерім Сейтқали', '87011234567', 'aigerim@mail.kz'),
    ('Дәулет Нұрланұлы', '87029876543', 'daulet@mail.kz'),
    ('Аружан Сапарова', '87051112233', 'aruzhan@mail.kz'),
    ('Нұрсұлтан Әбенов', '87074445566', 'nursultan@mail.kz'),
    ('Мадина Жұмабекова', '87017778899', 'madina@mail.kz'),
    ('Ерлан Қасымов', '87023334455', 'erlan@mail.kz'),
    ('Әсел Төлеуова', '87476667788', 'asel@mail.kz'),
    ('Бекзат Оспанов', '87089990011', 'bekzat@mail.kz');

SELECT * FROM books;
