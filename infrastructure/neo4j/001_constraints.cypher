CREATE CONSTRAINT usuario_id_unique IF NOT EXISTS
FOR (u:Usuario) REQUIRE u.id IS UNIQUE;

CREATE CONSTRAINT usuario_email_unique IF NOT EXISTS
FOR (u:Usuario) REQUIRE u.email IS UNIQUE;

CREATE CONSTRAINT filme_id_unique IF NOT EXISTS
FOR (f:Filme) REQUIRE f.id IS UNIQUE;

CREATE CONSTRAINT filme_origem_unique IF NOT EXISTS
FOR (f:Filme) REQUIRE (f.fonte, f.idExterno) IS UNIQUE;

CREATE CONSTRAINT genero_id_unique IF NOT EXISTS
FOR (g:Genero) REQUIRE g.id IS UNIQUE;

CREATE CONSTRAINT pessoa_id_unique IF NOT EXISTS
FOR (p:Pessoa) REQUIRE p.id IS UNIQUE;

CREATE CONSTRAINT evento_id_unique IF NOT EXISTS
FOR (e:EventoVisualizacao) REQUIRE e.idEvento IS UNIQUE;

CREATE CONSTRAINT favorito_par_unique IF NOT EXISTS
FOR ()-[r:FAVORITOU]-() REQUIRE r.chavePar IS UNIQUE;

CREATE CONSTRAINT avaliacao_par_unique IF NOT EXISTS
FOR ()-[r:AVALIOU]-() REQUIRE r.chavePar IS UNIQUE;

CREATE CONSTRAINT desinteresse_par_unique IF NOT EXISTS
FOR ()-[r:NAO_INTERESSADO]-() REQUIRE r.chavePar IS UNIQUE;
