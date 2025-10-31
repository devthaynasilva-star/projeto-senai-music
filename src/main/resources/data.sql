-- Artistas
INSERT IGNORE INTO tb_artista (nome_artista, genero_musical, nacionalidade, ano_estreia)
VALUES ('Laura Souguellis', 'Gospel', 'Brasileira', 2012);

-- Músicas
INSERT IGNORE INTO tb_musica (titulo_musica, genero, duracao_musica, ano_lancamento)
VALUES ('Em Teus Braços', 'Gospel', 4.20, 2016);

-- Álbuns
INSERT IGNORE INTO tb_album (titulo_album, genero_album, quantidade_musica, ano_lancamento)
VALUES ('Laura Souguellis Worship', 'Gospel', 10, 2019);
