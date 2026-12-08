# UP2 — Port para Minecraft 1.20.1 Forge

## Alvo
- Minecraft Java 1.20.1
- Forge 47.4.10
- Java 17
- Mod ID: unusual_prehistory
- Pacote Java: net.felipe.unusual_prehistory

## Trabalho realizado nesta versão
- Migração dos registros NeoForge para DeferredRegister / RegistryObject do Forge.
- Migração de imports e eventos para Forge.
- Remoção das referências de pacote antigas `com.barl_inc`.
- Remoção das referências de código à biblioteca Sinew.
- Recriação de controles aquáticos e cálculo de inclinação com classes locais baseadas em APIs vanilla.
- Conversão das entidades base para `TamableAnimal` e adaptação do Leedsichthys como montaria aquática domesticável.
- Remoção do sistema de entidades multipartes da Sinew. O Leedsichthys mantém montaria, movimento aquático e animação, mas ainda não tem as hitboxes independentes de cabeça/cauda que a Sinew fornecia.
- Substituição do helper de partículas por uma implementação local.
- Reimplementação do bloco Matrix com interação de escova e progressão de poeira sem a interface Brushable da Sinew.
- Migração de receitas para a API `Recipe<Container>` / `FriendlyByteBuf` do Minecraft 1.20.1.
- Migração dos métodos de persistência de BlockEntity para a API NBT do 1.20.1.
- Conversão dos data providers para classes Forge.
- Adaptação do provedor Jade para dados NBT e inclusão das APIs opcionais Jade/JEI como `compileOnly`.
- Criação/ajuste de `assets/unusual_prehistory/sounds.json` usando os arquivos OGG do próprio projeto.
- Ajuste do intervalo de versão do Minecraft no `gradle.properties`.

## Verificações estáticas realizadas
- 80 arquivos Java no projeto entregue.
- Nenhuma referência encontrada a `net.neoforged`.
- Nenhuma referência encontrada a `com.platypushasnohat.sinew`.
- Nenhuma referência encontrada a `com.barl_inc`.
- Imports internos `net.felipe.unusual_prehistory` verificados contra os arquivos Java existentes.
- Arquivos JSON de recursos validados sintaticamente.
- Nomes de sons próprios conferidos contra os arquivos OGG existentes.

## Importante: compilação ainda não confirmada
Não consegui executar `compileJava` neste ambiente: o Gradle Wrapper aponta para Gradle 8.8, mas a distribuição não está disponível localmente e o ambiente não conseguiu baixá-la. Portanto, este ZIP é uma conversão de código revisada estaticamente, não uma build comprovadamente compilada.

Abra o projeto no IntelliJ com Java 17 e execute:
`Gradle > Tasks > build > build`

Se aparecerem erros, envie o primeiro bloco de erros da aba Build. Corrija primeiro os erros de compilação antes de testar o mod no jogo.

## Diferenças funcionais conhecidas
- O Leedsichthys não usa mais entidades multipartes independentes; sua hitbox principal é a do EntityType.
- O controle vertical da montaria agora usa a inclinação da visão do jogador, em vez do pacote de teclas customizado da Sinew.
- As animações usam `AnimationState` e `HierarchicalModel` vanilla. O movimento de cauda é uma animação simples local.
- As integrações Jade e JEI continuam opcionais e precisam ser verificadas em runtime com essas versões.
