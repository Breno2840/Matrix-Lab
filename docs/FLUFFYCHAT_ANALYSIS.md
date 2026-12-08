# Análise técnica: FluffyChat

Data da análise: 2026-12-08

Repositório de referência: https://github.com/krille-chan/fluffychat

## Objetivo

Usar o FluffyChat como referência de arquitetura e integração Matrix em Flutter. O Matrix-Lab terá código, interface, identidade e decisões próprias. Esta análise não autoriza copiar ou adaptar arquivos do FluffyChat.

## Stack observada

No `pubspec.yaml` consultado na branch `main`:

- Flutter e Dart; o projeto declara Dart `>=3.11.1 <4.0.0`.
- `matrix: ^18.0.0` como SDK Matrix.
- `flutter_vodozemac: ^0.10.0` para a implementação criptográfica baseada em Vodozemac.
- `sqflite_common_ffi` e configuração SQLCipher para armazenamento local.
- `flutter_webrtc` e `livekit_client` para componentes de comunicação em tempo real.
- `flutter_secure_storage` para armazenamento seguro de segredos no dispositivo.
- `go_router`, `provider` e `shared_preferences` entre as dependências de aplicação.

A lista completa inclui muitos recursos de um cliente maduro (notificações, mídia, chamadas, localização, desktop e web). Não devemos importar tudo para o laboratório desde o primeiro dia.

## Organização observada

A pasta `lib/` separa:

- `config/`: configuração e preferências.
- `pages/`: fluxos e telas, incluindo login, lista de conversas, chat, verificação de chaves e chamadas.
- `utils/`: inicialização, gerenciamento de clientes, persistência, notificações e integrações.
- `widgets/`: composição da aplicação e componentes reutilizáveis.

O ponto arquitetural mais importante é a separação entre o ciclo de vida do `Client` Matrix, a interface Flutter e os serviços auxiliares. O FluffyChat cria e restaura clientes, configura banco de dados, implementações nativas e eventos de sincronização antes de montar a interface.

## Aprendizados para o Matrix-Lab

1. Manter uma camada de serviço Matrix separada dos widgets.
2. Persistir a sessão e o estado local; não tratar login como uma chamada isolada.
3. Inicializar e testar sincronização antes de implementar uma interface completa.
4. Tratar E2EE como um fluxo próprio: dispositivos, chaves, verificação e recuperação. Não declarar o app seguro só por adicionar uma dependência criptográfica.
5. Separar chamadas de voz/vídeo da primeira versão de mensagens. O FluffyChat integra WebRTC e LiveKit, o que aumenta bastante o escopo.
6. Adicionar notificações e execução em segundo plano somente depois de validar o fluxo básico.

## Decisão provisória sobre o SDK

O FluffyChat consultado usa `matrix: ^18.0.0` e `flutter_vodozemac: ^0.10.0`. Essa combinação é uma referência inicial plausível, mas ainda não está aprovada para o Matrix-Lab: precisamos verificar a versão de Flutter/Dart instalada no ambiente de desenvolvimento, conferir a documentação e testar `flutter pub get` e compilação Android em um projeto mínimo.

Não atualizar automaticamente para uma versão principal mais nova do SDK apenas porque ela aparece no pub.dev. Primeiro comparar changelog, requisitos e compatibilidade com o código de exemplo.

## Licença

O FluffyChat declara AGPL-3.0-or-later. O Matrix-Lab será desenvolvido de forma independente e usará o FluffyChat como referência de estudo. Qualquer reutilização ou adaptação futura de código exige uma avaliação explícita da licença e das obrigações aplicáveis. As licenças de cada dependência também serão verificadas separadamente.

## Fontes consultadas

- https://github.com/krille-chan/fluffychat
- https://github.com/krille-chan/fluffychat/blob/main/pubspec.yaml
- https://github.com/krille-chan/fluffychat/blob/main/lib/main.dart
- https://github.com/krille-chan/fluffychat/blob/main/lib/utils/client_manager.dart
- https://github.com/krille-chan/fluffychat/blob/main/lib/widgets/matrix.dart
- https://pub.dev/packages/matrix/versions
