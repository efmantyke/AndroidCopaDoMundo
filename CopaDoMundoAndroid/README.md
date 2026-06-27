# Copa do Mundo Android

Aplicativo Android em Java baseado no trabalho prático "Sistema de informações para a Copa do Mundo".

## O que foi implementado

- Tela inicial com as opções **Cidades** e **Jogos**.
- Tela de **Cidades** com: Mostrar, Adicionar, Atualizar, Remover, Aeroporto, Hotel e Estádio.
- Telas de **Aeroportos**, **Hotéis** e **Estádios** com: Mostrar, Adicionar e Remover.
- Tela de **Jogos** com: Mostrar, Adicionar, Atualizar e Remover.
- Banco de dados local usando **SQLite**, com tabelas equivalentes às do slide:
  - `cidades`
  - `estadios`
  - `aeroportos`
  - `hoteis`
  - `jogos`

## Como abrir no Android Studio

1. Descompacte o arquivo `CopaDoMundoAndroid.zip`.
2. Abra o Android Studio.
3. Clique em **File > Open**.
4. Selecione a pasta `CopaDoMundoAndroid`.
5. Aguarde a sincronização do Gradle.
6. Clique em **Run** para executar em um emulador ou celular Android.

## Observação importante

O projeto original descrito nos slides usava MySQL local. No Android, a forma mais simples de tornar o aplicativo executável diretamente no Android Studio é usar SQLite local no próprio aparelho/emulador. Por isso, o banco foi convertido para SQLite, mantendo a lógica das tabelas e das operações do sistema original.

Caso o Android Studio solicite instalar o SDK 35 ou atualizar o Gradle, aceite a instalação automática sugerida pela IDE.
