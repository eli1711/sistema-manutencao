INSERT INTO solicitacao_manutencao
    (solicitante, setor, descricao_problema, data_hora_solicitacao, finalizada)
VALUES
    ('João Silva', 'TI', 'Impressora não está funcionando', CURRENT_TIMESTAMP, false);

INSERT INTO solicitacao_manutencao
    (solicitante, setor, descricao_problema, data_hora_solicitacao, finalizada)
VALUES
    ('Maria Oliveira', 'Administração', 'Ar-condicionado parou de gelar', CURRENT_TIMESTAMP, false);

INSERT INTO solicitacao_manutencao
    (solicitante, setor, descricao_problema, data_hora_solicitacao, data_hora_encerramento, acao_tomada, finalizada)
VALUES
    ('Carlos Santos', 'Financeiro', 'Computador não liga', CURRENT_TIMESTAMP - 2, CURRENT_TIMESTAMP, 'Troca da fonte de alimentação', true);

INSERT INTO solicitacao_manutencao
    (solicitante, setor, descricao_problema, data_hora_solicitacao, data_hora_encerramento, acao_tomada, finalizada)
VALUES
    ('Ana Souza', 'Recursos Humanos', 'Porta da sala de reunião quebrada', CURRENT_TIMESTAMP - 5, CURRENT_TIMESTAMP - 1, 'Substituição da fechadura', true);
