CREATE DATABASE IF NOT EXISTS hogwarts;
USE hogwarts;

CREATE TABLE pessoa (
                        id INT PRIMARY KEY AUTO_INCREMENT,
                        nome VARCHAR(100) NOT NULL,
                        idade INT NOT NULL,
                        genero VARCHAR(30) NOT NULL,
                        CHECK (idade >= 0)
);

CREATE TABLE trouxa (
                        id INT PRIMARY KEY,
                        profissao VARCHAR(100),
                        saberSobreMagia BOOLEAN NOT NULL,
                        hobbie VARCHAR(100),
                        ceticismo INT NOT NULL,
                        CHECK (ceticismo BETWEEN 1 AND 10),
                        FOREIGN KEY (id) REFERENCES pessoa(id)
);

CREATE TABLE bruxo (
                       id INT PRIMARY KEY,
                       patrono VARCHAR(100),
                       casa ENUM('GRIFINORIA', 'SONSERINA', 'CORVINAL', 'LUFA_LUFA', 'SEM_CASA') NOT NULL,
                       nucleoVarinha VARCHAR(100),
                       sangue ENUM('PURO', 'MESTICO', 'NASCIDO_TROUXA') NOT NULL,
                       pet VARCHAR(100),
                       bichoPapao VARCHAR(100),
                       comensalDaMorte BOOLEAN NOT NULL,
                       FOREIGN KEY (id) REFERENCES pessoa(id)
);

CREATE TABLE aluno (
                       id INT PRIMARY KEY,
                       anoEscolar INT NOT NULL,
                       CHECK (anoEscolar BETWEEN 1 AND 7),
                       FOREIGN KEY (id) REFERENCES bruxo(id)
);

CREATE TABLE professor (
                           id INT PRIMARY KEY,
                           disciplina VARCHAR(100) NOT NULL,
                           FOREIGN KEY (id) REFERENCES bruxo(id)
);

CREATE TABLE funcionario (
                             id INT PRIMARY KEY,
                             cargo VARCHAR(100) NOT NULL,
                             FOREIGN KEY (id) REFERENCES bruxo(id)
);

SELECT * FROM pessoa;
SELECT * FROM trouxa;
SELECT * FROM bruxo;
SELECT * FROM aluno;
SELECT * FROM professor;
SELECT * FROM funcionario;