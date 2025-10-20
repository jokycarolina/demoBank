# ELK stack for Bank API (local dev)

## How to run
```bash
cd elk
docker compose up -d
```
Kibana: http://localhost:5601  
Elasticsearch: http://localhost:9200  
Logstash TCP input: localhost:5000

## Java app -> Logstash (Logback)
Add to `src/main/resources/logback-spring.xml`:
```xml
<configuration>
  <appender name="LOGSTASH_TCP" class="net.logstash.logback.appender.LogstashTcpSocketAppender">
    <destination>localhost:5000</destination>
    <encoder class="net.logstash.logback.encoder.LogstashEncoder">
      <customFields>{"app":"bank-api","env":"local"}</customFields>
      <includeMdc>true</includeMdc>
    </encoder>
  </appender>
  <root level="INFO">
    <appender-ref ref="LOGSTASH_TCP"/>
  </root>
</configuration>
```

## Create Kibana data view
- Pattern: `bank-api-*`
- Time field: `@timestamp`

## Test manually
```bash
nc localhost 5000 <<<'{"message":"hello","level":"INFO","app":"bank-api"}'
```