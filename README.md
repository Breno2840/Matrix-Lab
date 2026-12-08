# Matrix-Lab

Laboratório para avaliar e adaptar tecnologias do protocolo Matrix em Flutter, começando por uma base de cliente existente.

## Base de avaliação

O código original do [FluffyChat](https://github.com/krille-chan/fluffychat) é incluído como **Git submodule** em `upstream/fluffychat`, fixado em um commit específico. Isso mantém o código upstream separado e evita copiar arquivos manualmente ou sobrescrever o histórico deste laboratório.

- Projeto upstream: https://github.com/krille-chan/fluffychat
- Licença upstream: AGPL-3.0-or-later
- SDK Matrix: veja o `pubspec.yaml` do submódulo.
- Flutter: versão fixada pela configuração do pipeline.
- Commit upstream atualmente fixado: `ba1956b3015a14913794db3eb9113d3aeafa68e4`

## CI

O GitHub Actions faz checkout do submódulo e tenta:

1. Resolver dependências Flutter.
2. Executar análise estática.
3. Executar testes Flutter.
4. Preparar as dependências Android do upstream.
5. Compilar um APK debug para ARM64.
6. Publicar o APK como artefato, caso todas as etapas passem.

A aprovação da CI ainda precisa ser confirmada após a primeira execução. Uma compilação bem-sucedida não substitui testes reais de login, mensagens, fotos e E2EE com duas contas.

## Escopo desejado para o aplicativo

A avaliação inicial considera um cliente Android para duas pessoas, conectado inicialmente ao Matrix.org, com mensagens de texto, fotos e criptografia ponta a ponta. Chamadas, vídeos e envio de arquivos genéricos ficam fora do escopo inicial.

## Licença

O FluffyChat é licenciado sob AGPL-3.0-or-later. O uso, modificação e distribuição de código derivado devem respeitar a licença e preservar os avisos aplicáveis. Consulte também as licenças das dependências.
