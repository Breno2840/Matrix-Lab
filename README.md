# Matrix-Lab

Cliente Android independente para estudar e experimentar o protocolo Matrix, com foco em mensagens, sincronização e criptografia ponta a ponta (E2EE).

O projeto está migrando de Flutter para **Kotlin nativo + Jetpack Compose**. A integração Matrix será feita pelo **Matrix Rust SDK**, distribuído para Android pelo projeto oficial de componentes Kotlin.

## Tecnologias

- Kotlin e Android nativo.
- Jetpack Compose e Material 3.
- Matrix Rust SDK por meio de `org.matrix.rustcomponents:sdk-android`.
- Android mínimo: API 24 (Android 7.0).
- GitHub Actions para testes e compilação do APK.

## Segurança

O aplicativo não implementa primitivas criptográficas próprias. O Matrix Rust SDK será responsável pelos mecanismos Matrix de criptografia e gerenciamento de chaves. A integração ainda precisa ser configurada e validada: **a tela inicial atual não realiza login, não sincroniza salas e não oferece E2EE funcional**.

Nenhuma versão será considerada segura apenas por exibir um indicador de cadeado. A validação incluirá testes de interoperabilidade com outros clientes Matrix, testes de dispositivos e revisão do armazenamento de sessão e chaves.

## Estado atual

A branch `feature/kotlin-native-foundation` contém a primeira fundação Android nativa e adiciona a dependência do SDK Matrix. O próximo passo é inicializar o cliente e validar a API real do SDK antes de implementar login e persistência de sessão.

Consulte:
- [Arquitetura e decisões técnicas](docs/ARCHITECTURE.md)
- [Roadmap](docs/ROADMAP.md)
- [Análise técnica histórica do FluffyChat](docs/FLUFFYCHAT_ANALYSIS.md)

## Identificador Android

`com.breno2840.matrix_lab`
