# Matrix-Lab

Cliente Android independente para estudar e experimentar o protocolo Matrix, com foco em mensagens, sincronização e criptografia ponta a ponta (E2EE).

O projeto está migrando de Flutter para **Kotlin nativo + Jetpack Compose**. A integração Matrix é feita pelo **Matrix Rust SDK**, distribuído para Android pelo projeto oficial de componentes Kotlin.

## Tecnologias

- Kotlin e Android nativo.
- Jetpack Compose e Material 3.
- Matrix Rust SDK por meio de `org.matrix.rustcomponents:sdk-android`.
- Android mínimo: API 24 (Android 7.0).
- GitHub Actions com testes unitários, smoke test em emulador Android e compilação do APK.

## Segurança

O aplicativo não implementa primitivas criptográficas próprias. O Matrix Rust SDK será responsável pelos mecanismos Matrix de criptografia e gerenciamento de chaves.

O SDK nativo já é inicializado durante a inicialização do processo Android. Isso valida o carregamento das bindings e da biblioteca nativa, mas **não significa que o cliente esteja conectado, que mensagens estejam sendo sincronizadas ou que E2EE esteja pronta**. Login, armazenamento protegido de sessão, verificação de dispositivos, cross-signing e backup de chaves ainda precisam ser implementados e testados.

Nenhuma versão será considerada segura apenas por exibir um indicador de cadeado. A validação incluirá testes de interoperabilidade com outros clientes Matrix, testes de dispositivos e revisão do armazenamento de sessão e chaves.

## Estado atual

A branch `feature/kotlin-native-foundation` contém a fundação Android nativa e a inicialização do SDK. O próximo marco é implementar a criação de um cliente temporário para descoberta do homeserver e login, sem persistir credenciais até que o armazenamento seguro esteja pronto.

Consulte:
- [Arquitetura e decisões técnicas](docs/ARCHITECTURE.md)
- [Roadmap](docs/ROADMAP.md)
- [Análise técnica histórica do FluffyChat](docs/FLUFFYCHAT_ANALYSIS.md)

## Identificador Android

`com.breno2840.matrix_lab`
