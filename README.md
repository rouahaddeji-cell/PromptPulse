# TP3 PromptPulse

Version Java : JDK 21

## Lancement
1. Démarrer MySQL et Ollama (`ollama pull qwen3:0.6b`). Mettre le mot de passe MySQL dans les deux application.properties.
2. `cd PromptPulse && mvn spring-boot:run` une première fois pour créer les tables (si le client MCP échoue, faire d'abord l'étape 4).
3. Exécuter `data.sql`.
4. `cd PromptPulseMcpServer && mvn spring-boot:run` (port 8081).
5. (Re)lancer PromptPulse (port 8080).

## Tests
```
curl localhost:8080/api/engineers
curl localhost:8080/api/models
curl localhost:8080/api/usages
curl -i -X POST localhost:8080/api/usages -H "Content-Type: application/json" -d '{"engineerId":1,"modelId":1,"inputTokens":1000,"outputTokens":500,"purpose":"Test"}'
curl localhost:8080/api/engineers/1/quota      # 8500 / 10000, NEAR_LIMIT
curl -i localhost:8080/api/engineers/99/quota  # 404
curl -i -X POST localhost:8080/api/usages -H "Content-Type: application/json" -d '{"engineerId":1,"modelId":1,"inputTokens":-1,"outputTokens":0,"purpose":"x"}'  # 400
curl -X POST localhost:8080/api/ai/ask -H "Content-Type: application/json" -d '{"question":"How many tokens has Nour Ben Salem used this month?","conversationId":"c1"}'
curl -N "localhost:8080/api/ai/stream?question=And%20Meriem%20Jlassi%3F&conversationId=c1"
```

## Structure
pom.xml : dépendances. application.properties : configuration. Classe @SpringBootApplication : point d'entrée.
