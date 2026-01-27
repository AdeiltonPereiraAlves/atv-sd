# Relatório Comparativo: RMI (Questão 01) vs gRPC (Questão 02)

Este documento descreve as diferenças entre a implementação utilizando Java RMI e gRPC para o sistema distribuído proposto.

## Implementação com Java RMI (Questão 01)
*   **Tecnologia**: Java Remote Method Invocation (RMI).
*   **Comunicação**: Síncrona por padrão (bloqueante), embora o padrão de polling simule assincronicidade.
*   **Serialização**: Utiliza a serialização nativa do Java (`Serializable`), o que acopla o sistema à linguagem Java.
*   **Infraestrutura**: Depende do `rmiregistry` para lookup de serviços.
*   **Conectividade**: Protocolo JRMP (Java Remote Method Protocol) sobre TCP.
*   **Simplicidade**: Fácil de implementar em ambiente Java puro, mas difícil de interoperar com outras linguagens.

## Implementação com gRPC (Questão 02)
*   **Tecnologia**: Google Remote Procedure Call (gRPC).
*   **Comunicação**: Suporta chamadas síncronas (blockingStub) e assíncronas (stub com StreamObserver) nativamente sobre HTTP/2.
*   **Serialização**: Protocol Buffers (Protobuf). É agnóstico de linguagem e produz mensagens binárias menores e mais eficientes.
*   **Infraestrutura**: Não requer registry externo dedicado (pode usar DNS, etc). A implementação utiliza canais diretos (`ManagedChannel`).
*   **Conectividade**: HTTP/2, permitindo multiplexação de requisições.
*   **Vantagens**: Melhor performance, menor latência, suporte a streaming, e interoperabilidade entre linguagens.

## Conclusão
A versão gRPC oferece uma solução mais robusta e moderna, desacoplando a serialização da linguagem de programação e oferecendo melhor performance de rede através do HTTP/2. A arquitetura manteve-se a mesma (polling), mas o meio de transporte tornou-se mais eficiente.
