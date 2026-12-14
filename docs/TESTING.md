# Testes e compilação

## Verificação local

Com JDK 17, Android SDK 36 e Gradle 8.13 instalados:

```bash
gradle testDebugUnitTest
gradle assembleDebug
```

Para executar o smoke test que carrega a biblioteca nativa Matrix SDK, use um emulador Android API 35 com imagem Google APIs e ABI x86_64:

```bash
gradle connectedDebugAndroidTest
```

O teste `MatrixSdkInitializationTest` verifica que a classe Application foi criada e que `org.matrix.rustsdk.Android.init(context)` terminou sem erro. Isso valida o carregamento das bindings e da biblioteca nativa, não login, sincronização ou E2EE.

## CI

O workflow `.github/workflows/android-ci.yml` executa testes unitários, o smoke test em emulador e a compilação do APK debug. O APK é publicado como artefato do GitHub Actions.

## Critérios para considerar E2EE validada

O smoke test do SDK não é um teste criptográfico. A validação E2EE exigirá contas Matrix de teste, salas criptografadas, troca de mensagens com Element e testes de verificação de dispositivos, backup/recuperação de chaves e restauração de sessão.
