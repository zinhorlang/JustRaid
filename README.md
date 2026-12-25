# JustRaid — Fabric 1.21.11

Projeto inicial do cliente JustRaid para Minecraft Java 1.21.11 / Fabric / Java 21.

## O que já está nesta base
- Mod Fabric client-side com metadados próprios.
- Tecla **Right Shift** para abrir o menu JustRaid.
- Interface escura inicial com botões de módulos demonstrativos.
- Tela de créditos: **Neves — Owner**.
- GitHub Actions para compilar e publicar o JAR como Artifact.
- Catálogo JSON inicial para organizar futuros cosméticos.

## Estado real
Esta é a fundação compilável do projeto, não a versão completa de todos os recursos pedidos. Os botões de módulos são protótipos visuais; cosméticos renderizados, animações, HUD completo e tela inicial estilo PS5 ainda precisam ser implementados e testados em etapas.

## Compilar localmente
Requer JDK 21 e Gradle 9.x:
```bash
gradle build
```
O JAR remapeado fica em `build/libs/`.

## Compilar no GitHub
Envie o projeto para um repositório GitHub. O workflow em `.github/workflows/build.yml` compila em cada push e disponibiliza o JAR em Actions → workflow → Artifacts.

## Controles
- `Right Shift`: abrir/fechar o menu.

## Sobre a referência JackalClient
O ZIP fornecido contém um projeto C++/Windows e o README informa que não é um cliente Minecraft Ghost Client e que o repositório disponibiliza apenas parte do código. Por isso, esta base não copia nem converte os fontes do JackalClient; usa apenas a ideia geral de interface modular. Consulte a licença e os avisos de terceiros antes de reutilizar qualquer código ou recurso de outro projeto.
