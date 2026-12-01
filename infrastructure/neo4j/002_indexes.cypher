CREATE INDEX filme_titulo_idx IF NOT EXISTS
FOR (f:Filme) ON (f.titulo);

CREATE INDEX filme_ano_idx IF NOT EXISTS
FOR (f:Filme) ON (f.ano);

CREATE INDEX evento_timestamp_idx IF NOT EXISTS
FOR (e:EventoVisualizacao) ON (e.timestamp);
