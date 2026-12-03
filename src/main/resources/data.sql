-- Dados fictícios para POC. Em produção, os dados vêm do DB2.

INSERT INTO parametros (id, produto_id, sigla_produto, descritivo, tipo, valor) VALUES
(1, 1, 'UG', 'Taxa de juros ao mês', 'TAXA', '1.9900'),
(2, 1, 'UG', 'IOF aplicado na operação', 'TAXA', '0.3800'),
(3, 1, 'UG', 'Quantidade máxima de parcelas', 'LIMITE', '48'),
(4, 1, 'UG', 'Valor mínimo de liberação', 'LIMITE', '500.00'),
(5, 2, 'LY', 'Taxa de juros ao mês', 'TAXA', '2.4900'),
(6, 2, 'LY', 'IOF aplicado na operação', 'TAXA', '0.3800'),
(7, 2, 'LY', 'Quantidade máxima de parcelas', 'LIMITE', '36'),
(8, 2, 'LY', 'Renda mínima exigida', 'LIMITE', '3000.00');

INSERT INTO contratos (numero_contrato, produto_id, saldo_devedor, nome_cliente, data_vencimento_parcela, data_conclusao_prevista, taxa_juros, valor_parcela, quantidade_parcelas) VALUES
('CT-2026-0001', 1, 15230.75, 'Maria Silva', '2026-12-10', '2028-12-10', 1.9900, 512.34, 36),
('CT-2026-0002', 1, 8450.00, 'João Pereira', '2026-12-15', '2027-12-15', 1.9900, 287.65, 36),
('CT-2026-0003', 2, 22400.90, 'Ana Costa', '2026-12-20', '2029-12-20', 2.4900, 745.12, 36),
('CT-2026-0004', 2, 3120.00, 'Pedro Santos', '2027-01-05', '2027-07-05', 2.4900, 198.40, 18);
