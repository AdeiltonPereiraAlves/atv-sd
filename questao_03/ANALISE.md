# Análise de Confiabilidade e Soluções (Questão 03)

## Problemas Identificados

### 1. O Servidor cai durante o processamento
Na arquitetura atual (Q1/Q2), o Receiver chama o Server síncronamente (`serverStub.print(msg)`). Se o Server cair:
- **Problema**: O Receiver recebe uma exceção (`StatusRuntimeException: UNAVAILABLE`). A mensagem é perdida se não for tratada, ou o cliente (Sender) recebe erro.
- **Solução**:
    - **Retentativa (Retry)**: O Receiver deve capturar a exceção e tentar novamente (exponential backoff).
    - **Filas Persistentes**: O Receiver deve persistir a mensagem em disco/banco antes de tentar enviar. Se falhar, marca para reprocessamento futuro.

### 2. O Cliente cai antes de receber uma resposta
- **Problema**: O Sender mantém o resultado em memória (`Repository.results`). Se o Cliente cair e reiniciar, pode perder o ID da mensagem ou o Sender pode expirar o resultado. Se o Sender reiniciar, tudo é perdido (memória volátil).
- **Solução**:
    - **Persistência no Sender**: O Sender deve persistir os resultados em disco. Assim, se reiniciar, os dados continuam lá.
    - **Consulta por ID**: O cliente, ao reiniciar, deve ter mecanismo para consultar mensagens pendentes ou persistir seus próprios IDs pendentes.

### 3. Substituição de Pulling por Push Notification
- **Problema Atual**: O Sender faz polling constante (`GetResultTask`) no Receiver para buscar resultados. Isso gera tráfego desnecessário e latência.
- **Solução (Push)**: O Receiver deve "notificar" o Sender assim que o resultado estiver pronto.
    - **Implementação**: O Receiver atuará como cliente do Sender para esta operação, invocando `Sender.deliverResult(result)`.
    - **Implicação**: O Sender deve expor um serviço gRPC para receber o resultado. O Receiver precisa saber o endereço do Sender.

## Alterações na Questão 03
1.  **Persistência**: Adicionada persistência em arquivo (`JSON` ou serialização Java) nos Repositórios do Sender e Receiver.
2.  **Push Notification**:
    -   Remoção de `GetResultTask`.
    -   Adição de método `deliverResult` no `SenderService`.
    -   Receiver chama `SenderService.deliverResult`.

## Implicações
- **Complexidade**: Aumenta a complexidade de configuração (Receiver precisa conhecer Sender).
- **Acoplamento Bidirecional**: Sender conhece Receiver E Receiver conhece Sender. Isso pode criar ciclos de dependência na inicialização (resolvido com `depends_on` e retry na conexão).
