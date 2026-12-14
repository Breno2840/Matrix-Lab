# Roadmap do Matrix-Lab

O Matrix-Lab é um cliente Android independente para aprender e validar o protocolo Matrix. A implementação nativa usa Kotlin e Jetpack Compose; operações Matrix e E2EE serão delegadas ao Matrix Rust SDK.

## Fundação Android

- [x] Criar o repositório público.
- [x] Analisar referências técnicas e licenças.
- [x] Criar a branch de migração `feature/kotlin-native-foundation`.
- [x] Criar estrutura Android nativa com Kotlin e Jetpack Compose.
- [x] Adicionar a dependência Android do Matrix Rust SDK.
- [x] Substituir o pipeline Flutter por um pipeline Android.
- [ ] Executar a primeira compilação no GitHub Actions e corrigir incompatibilidades.

## Cliente Matrix

- [ ] Inicializar o SDK e validar a API Kotlin disponível na versão fixada.
- [ ] Conectar a um homeserver de teste.
- [ ] Implementar login e restauração segura de sessão.
- [ ] Implementar sincronização e listagem de salas.
- [ ] Enviar e receber mensagens de texto.
- [ ] Testar persistência offline e reconexão.

## Segurança e E2EE

- [ ] Confirmar que salas criptografadas são tratadas pelo SDK.
- [ ] Implementar verificação de dispositivos e confiança entre dispositivos.
- [ ] Validar cross-signing, backup e recuperação de chaves.
- [ ] Testar mensagens com Element e outro cliente Matrix independente.
- [ ] Testar adulteração, dispositivo desconhecido, perda de sessão e restauração.
- [ ] Revisar logs, armazenamento local, dependências e configuração de release.
- [ ] Documentar limitações e resultados; não declarar E2EE segura sem evidências.

## Recursos posteriores

- [ ] Anexos e mídia.
- [ ] Notificações push.
- [ ] Chamadas de voz e vídeo, avaliadas separadamente.
- [ ] Tela Sobre, créditos e licenças.

## Regras do laboratório

- Começar pequeno e validar cada etapa antes da próxima.
- Não implementar criptografia própria nem desativar verificações de segurança para facilitar testes.
- Não incluir tokens, senhas, chaves privadas ou credenciais no repositório.
- Não copiar código do FluffyChat ou Element sem avaliar as respectivas licenças.
- Registrar decisões técnicas, versões e problemas de compatibilidade.
