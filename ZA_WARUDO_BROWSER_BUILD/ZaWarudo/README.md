# ZA WARUDO — Forge 1.20.1 (protótipo)

**Importante:** isto ainda NÃO é a versão completa pedida e não acompanha um `.jar` pronto. É uma base de projeto + fluxo de compilação pelo navegador. O código atual é experimental e ainda precisa ser corrigido/expandido e testado antes de produzir um mod utilizável. Não instale um JAR de teste em mundos importantes.

## O que está definido para a versão desejada
- Minecraft 1.20.1 / Forge 47.4.29 / Java 17.
- Tecla V para ativar.
- Parada de tempo de pelo menos 30 segundos.
- Jogador que ativou continua livre; mundo ao redor congela.
- Tela em escala de cinza e efeitos sonoros.
- Dano causado durante a parada é acumulado e aplicado na retomada, com knockback.
- Dano recebido durante a parada fica pendente e é aplicado na retomada.
- Blocos podem ser minerados e itens coletados pelo usuário durante a parada.

## Limitações atuais do protótipo
O código-fonte incluído ainda não implementa esse conjunto completo. Em particular, faltam a tecla V e rede, o filtro cinza, áudio, congelamento de blocos/fluidos/redstone/block entities/projéteis/outros jogadores, e o sistema de acumular dano/knockback. O gancho experimental de congelamento de entidades também precisa ser validado contra a API do Forge 1.20.1. Portanto, não considere este protótipo um mod pronto.

## Compilar pelo navegador usando GitHub Actions
Não existe um compilador universal de mods Forge que compile um projeto inteiro só colando o código numa página. O caminho mais simples sem instalar Java/Gradle no PC é usar o GitHub Actions:

1. Entre em https://github.com e crie um repositório novo.
2. Envie todos os arquivos e pastas deste projeto para o repositório (incluindo a pasta `.github`).
3. Abra a aba **Actions** do repositório.
4. Se aparecer um aviso para permitir Actions, autorize os workflows.
5. Selecione **Build ZA WARUDO** e clique em **Run workflow**.
6. Quando terminar, abra a execução e procure **Artifacts**; baixe `ZA-WARUDO-build`.
7. Se a compilação falhar, abra os logs e leia a primeira mensagem `error:`. Isso significa que o código ainda precisa de correção — não renomeie um arquivo qualquer para `.jar`.

O workflow configura Java 17 e Gradle 8.8 automaticamente. O Gradle 9.9.4 instalado separadamente não é usado por esse fluxo.

## Sobre os sons
O projeto não inclui gravação extraída do anime. Para evitar redistribuir áudio protegido por direitos autorais, use um efeito original ou um arquivo de áudio que você tenha autorização para usar.

## Onde o JAR aparece
Quando o código estiver corrigido e a compilação passar, o arquivo será publicado como Artifact do workflow. Em uma compilação local, o caminho normal é `build/libs/`.
