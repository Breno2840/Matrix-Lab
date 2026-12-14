# Arquitetura inicial

## Plataforma

O Matrix-Lab é exclusivamente Android, com Kotlin e Jetpack Compose. Flutter foi removido desta branch. O identificador é `com.breno2840.matrix_lab` e o minSdk é API 24.

## Cliente Matrix e criptografia

A comunicação Matrix usa o artefato Android oficial:

```kotlin
implementation("org.matrix.rustcomponents:sdk-android:26.12.02")
```

A biblioteca nativa é inicializada em `MatrixLabApplication.onCreate()` por meio de `org.matrix.rustsdk.Android.init(applicationContext)`, seguindo a integração Android do Element X.

A inicialização confirma apenas que as bindings conseguem carregar a biblioteca nativa e receber o contexto Android. Ela não cria uma sessão autenticada, não inicia sincronização e não prova que E2EE esteja funcionando.

## Próxima camada

O cliente Matrix deve ser criado somente após preparar diretórios de sessão e armazenamento SQLite protegido. A senha nunca deve ser salva em texto claro. A chave de proteção local deve ser gerada aleatoriamente e protegida pelo Android Keystore; a política de recuperação precisa ser definida antes de ativar a persistência.

O fluxo deve separar:
1. Cliente temporário para descoberta/validação do homeserver e login.
2. Armazenamento seguro da sessão e do segredo local.
3. Cliente restaurado com backup e cross-signing configurados.
4. Sincronização e apresentação das salas.

## Segurança

- Não implementar algoritmos criptográficos próprios.
- Não registrar tokens, conteúdo privado ou material de chave.
- Não confiar automaticamente em dispositivos desconhecidos.
- Não armazenar sessão/chaves em preferências simples ou arquivos em texto claro.
- Configurar backup e cross-signing de forma explícita.
- Testar interoperabilidade com clientes Matrix independentes.
- Tratar falhas de descriptografia como falhas, sem fallback para texto em claro.

## Compatibilidade e tamanho

O Matrix Rust SDK inclui bibliotecas nativas para arquiteturas Android. O APK universal pode conter várias ABIs e ficar maior; o tamanho final ainda precisa ser medido. Considerar APKs separados por ABI para reduzir o download em aparelhos reais, mantendo x86_64 no emulador de CI.

## Referências técnicas

- Matrix Rust SDK: https://github.com/matrix-org/matrix-rust-sdk
- Componentes Kotlin: https://github.com/matrix-org/matrix-rust-components-kotlin
- Integração de referência Android: https://github.com/element-hq/element-x-android
