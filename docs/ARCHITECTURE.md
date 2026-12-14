# Arquitetura inicial

## Decisão de plataforma

O Matrix-Lab é um aplicativo exclusivamente Android. A interface e o código de integração da plataforma são escritos em Kotlin, usando Jetpack Compose e Material 3. O projeto não depende de Flutter.

## Cliente Matrix e criptografia

A comunicação Matrix será integrada pelo artefato Android oficial:

```kotlin
implementation("org.matrix.rustcomponents:sdk-android:26.12.02")
```

Esse artefato fornece bindings Android para o Matrix Rust SDK. O SDK mantém a implementação de protocolo, sincronização e criptografia; o aplicativo deve orquestrar corretamente sessões, armazenamento, verificação de dispositivos, cross-signing e backup de chaves.

A versão foi fixada para que a API e o comportamento sejam reproduzíveis. Atualizações devem ser deliberadas e acompanhadas por testes de regressão.

## Limites da fundação atual

A primeira tela é apenas uma fundação visual. A presença da dependência no Gradle não significa que o cliente esteja inicializado nem que as mensagens estejam criptografadas. Não há login, sessão, sincronização ou envio de mensagens nesta etapa.

## Segurança

- Não escrever algoritmos criptográficos próprios.
- Não registrar tokens, conteúdo privado ou material de chave.
- Não aceitar automaticamente dispositivos desconhecidos.
- Não armazenar sessões ou chaves em preferências sem proteção.
- Testar interoperabilidade com clientes Matrix independentes.
- Tratar falhas de descriptografia como falhas explícitas, sem fallback para texto em claro.

## Compatibilidade e tamanho

O minSdk está definido em API 24, alinhado à referência Element X Android. O Matrix Rust SDK inclui bibliotecas nativas; portanto, o tamanho final do APK deve ser medido após a primeira compilação. Não afirmar redução de tamanho antes de comparar artefatos equivalentes.

## Referências

- Matrix Rust SDK: https://github.com/matrix-org/matrix-rust-sdk
- Componentes Kotlin: https://github.com/matrix-org/matrix-rust-components-kotlin
- Cliente de referência Android: https://github.com/element-hq/element-x-android
