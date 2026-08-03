-- ==========================================================================
-- Banco: biblioteca — schema completo (Parte 3 do projeto)
-- Convertido para PostgreSQL (serial em vez de integer manual)
-- ==========================================================================

DROP TABLE IF EXISTS usuario_email CASCADE;
DROP TABLE IF EXISTS usuario_telefone CASCADE;
DROP TABLE IF EXISTS funcionario_telefone CASCADE;
DROP TABLE IF EXISTS telefone_editora CASCADE;
DROP TABLE IF EXISTS autor_livro CASCADE;
DROP TABLE IF EXISTS emprestimo CASCADE;
DROP TABLE IF EXISTS livro CASCADE;
DROP TABLE IF EXISTS funcionario CASCADE;
DROP TABLE IF EXISTS usuario CASCADE;
DROP TABLE IF EXISTS autor CASCADE;
DROP TABLE IF EXISTS categoria CASCADE;
DROP TABLE IF EXISTS editora CASCADE;
DROP TABLE IF EXISTS cargo CASCADE;

-- ------------------------------ Tabelas independentes ---------------------

create table cargo (
	id_cargo serial primary key,
	nome varchar (25) not null
);

create table editora (
	id_editora serial primary key,
	nome varchar (50) not null,
	cidade varchar (50) not null
);

create table categoria (
	id_categoria serial primary key,
	nome_categoria varchar (60) not null,
	descricao varchar (60) not null
);

create table autor (
	id_autor serial primary key,
	nome varchar (60) not null,
	nacionalidade varchar (50) not null,
	data_nascimento date not null
);

create table usuario (
	id_usuario serial primary key,
	nome varchar (60) not null,
	cpf varchar (14) not null,
	estado varchar (50) not null,
	cidade varchar (50) not null,
	rua varchar (50) not null,
	bairro varchar (50) not null,
	numero integer not null
);

-- ------------------------------ Tabelas dependentes ------------------------

create table funcionario (
	id_funcionario serial primary key,
	nome varchar (60) not null,
	salario integer not null,
	id_cargo integer not null,
	foreign key (id_cargo) references cargo(id_cargo)
);

create table livro (
	id_livro serial primary key,
	titulo varchar (60) not null,
	isbn varchar (20) not null,
	ano_publicacao integer not null,
	quantidade_exemplares integer not null,
	id_editora integer not null,
	id_categoria integer not null,
	foreign key (id_editora) references editora(id_editora),
	foreign key (id_categoria) references categoria(id_categoria)
);

create table emprestimo (
	id_emprestimo serial primary key,
	status varchar (25) not null,
	data_emprestimo date not null,
	data_devolucao date not null,
	id_livro integer not null,
	id_funcionario integer not null,
	id_usuario integer not null,
	foreign key (id_livro) references livro(id_livro),
	foreign key (id_funcionario) references funcionario(id_funcionario),
	foreign key (id_usuario) references usuario(id_usuario)
);

create table autor_livro (
	id_livro integer not null,
	id_autor integer not null,
	primary key (id_livro, id_autor),
	foreign key (id_livro) references livro(id_livro),
	foreign key (id_autor) references autor(id_autor)
);

create table telefone_editora (
	id_telefone_editora serial primary key,
	ddd char (2) not null,
	numero varchar (20) not null,
	id_editora integer not null,
	foreign key (id_editora) references editora(id_editora)
);

create table usuario_telefone (
	id_telefone_usuario serial primary key,
	ddd char (2) not null,
	numero varchar (20) not null,
	id_usuario integer not null,
	foreign key (id_usuario) references usuario(id_usuario)
);

create table usuario_email (
	id_email serial primary key,
	nome varchar (60) not null,
	id_usuario integer not null,
	foreign key (id_usuario) references usuario(id_usuario)
);

create table funcionario_telefone (
	id_func_telefone serial primary key,
	ddd char (2) not null,
	numero varchar (20) not null,
	id_funcionario integer not null,
	foreign key (id_funcionario) references funcionario(id_funcionario)
);

-- ==========================================================================
-- Dados de teste — pensados para que as 6 consultas da Parte 3 retornem
-- resultado de verdade (filtros de LIKE, GROUP BY, LEFT JOIN etc.)
-- ==========================================================================

INSERT INTO cargo (nome) VALUES
('Bibliotecário'),        -- 1
('Auxiliar de Biblioteca'),-- 2
('Atendente');             -- 3

INSERT INTO funcionario (nome, salario, id_cargo) VALUES
('Ana Beatriz Lima', 3200, 1),
('Carlos Eduardo Souza', 2100, 2),
('Fernanda Costa', 1800, 3),
('Rafael Nunes', 3400, 1);

INSERT INTO editora (nome, cidade) VALUES
('Companhia das Letras', 'São Paulo'),
('Editora Rocco', 'Rio de Janeiro'),
('Editora Aleph', 'São Paulo');

INSERT INTO categoria (nome_categoria, descricao) VALUES
('Ficção Científica', 'Livros de ficção científica'),
('Romance', 'Livros de romance'),
('Suspense', 'Livros de suspense e mistério'),
('Biografia', 'Biografias e memórias');

INSERT INTO autor (nome, nacionalidade, data_nascimento) VALUES
('Isaac Asimov', 'Americana', '1920-01-02'),
('Machado de Assis', 'Brasileira', '1839-06-21'),
('Agatha Christie', 'Britânica', '1890-09-15');

INSERT INTO livro (titulo, isbn, ano_publicacao, quantidade_exemplares, id_editora, id_categoria) VALUES
('Fundação', '9788576573253', 2009, 4, 3, 1),        -- Ficção Científica
('Eu, Robô', '9788576570001', 2014, 2, 3, 1),         -- Ficção Científica
('Dom Casmurro', '9788525406958', 1899, 5, 1, 2),     -- Romance
('E Não Sobrou Nenhum', '9788525050703', 2016, 3, 2, 3), -- Suspense
('O Alienista', '9788525406900', 1882, 2, 1, 2);      -- Romance (não será emprestado)

INSERT INTO autor_livro (id_livro, id_autor) VALUES
(1, 1), -- Fundação - Asimov
(2, 1), -- Eu, Robô - Asimov
(3, 2), -- Dom Casmurro - Machado de Assis
(4, 3), -- E Não Sobrou Nenhum - Agatha Christie
(5, 2); -- O Alienista - Machado de Assis

INSERT INTO usuario (nome, cpf, estado, cidade, rua, bairro, numero) VALUES
('Maria Souza', '11122233344', 'PB', 'João Pessoa', 'Rua das Flores', 'Centro', 100),
('João Pereira', '22233344455', 'PB', 'João Pessoa', 'Av. Brasil', 'Jardim América', 500),
('Beatriz Lima', '33344455566', 'PB', 'Campina Grande', 'Rua Nova', 'Catolé', 250);

-- Empréstimos: alguns "Atrasado" (para o filtro LIKE), e o livro "O Alienista"
-- (id_livro = 5) propositalmente não recebe nenhum empréstimo (para o LEFT JOIN)
INSERT INTO emprestimo (status, data_emprestimo, data_devolucao, id_livro, id_funcionario, id_usuario) VALUES
('Atrasado',  '2026-06-01', '2026-06-15', 1, 1, 1),
('Devolvido', '2026-06-05', '2026-06-19', 2, 2, 1),
('Emprestado','2026-07-01', '2026-07-15', 3, 1, 2),
('Atrasado',  '2026-06-20', '2026-07-04', 4, 3, 2),
('Devolvido', '2026-07-10', '2026-07-24', 1, 1, 3);
