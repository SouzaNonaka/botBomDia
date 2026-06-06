# Bom Dia Bot

Bot Java para enviar uma mensagem aleatoria de bom dia

```powershell
$env:DISCORD_TOKEN=
$env:BOM_DIA_CHANNEL_ID=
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
