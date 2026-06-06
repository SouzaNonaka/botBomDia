# Bom Dia Bot

Bot Java para enviar uma mensagem aleatoria de bom dia em um canal do Discord.

## Requisitos

- JDK 17 ou superior
- Maven 3.9 ou superior
- Token de bot do Discord

Confira tambem o `java -version` antes de rodar o jar diretamente. Se ele mostrar Java 8, ajuste o `PATH`/`JAVA_HOME` para um JDK 17+ ou rode pelo Maven.

## Configuracao

Variaveis de ambiente:

```powershell
$env:DISCORD_TOKEN="seu-token-do-discord"
$env:BOM_DIA_CHANNEL_ID="204354805307670539"
```

Variaveis opcionais:

```powershell
$env:BOM_DIA_TIMEZONE="America/Sao_Paulo"
$env:BOM_DIA_HOUR="7"
$env:BOM_DIA_MAX_RANDOM_MINUTE="30"
```

Com a configuracao padrao, o bot envia uma mensagem todos os dias entre 07:00 e 07:30 no horario de Sao Paulo.

## Testes

```powershell
mvn test
```

## Rodar em desenvolvimento

```powershell
mvn exec:java
```

## Verificar sem enviar mensagem

```powershell
mvn exec:java '-Dexec.args=--dry-run'
```

## Gerar jar executavel

```powershell
mvn package
java -jar target\bom-dia-bot-1.0.0.jar
```
