# Simulador de Cidade - Visualização do Mapa ASCII

## 🗺️ Visão Geral

O Simulador de Cidade agora inclui um **mapa ASCII em tempo real** que visualiza todos os agentes na cidade usando emojis!

## 📊 Funcionalidades do Mapa

### Elementos Visuais

| Símbolo | Significado |
|---------|-------------|
| 🚗 | Agente de carro |
| 🚶 | Agente de pedestre |
| 🚦 | Semáforo (posição fixa) |
| ⭐ | Múltiplos agentes na mesma localização |
| `│` | Rua vertical |
| `─` | Rua horizontal |
| `·` | Prédio/espaço vazio |

### Layout do Mapa

```
╔════════════════════════════════════════════════════════════════════╗
║                    🏙️  MAPA DO SIMULADOR DE CIDADE                 ║
╠════════════════════════════════════════════════════════════════════╣
║ │────│────│🚶───│───🚶│────│────│────│────│────│────│────│──── ║
║ │·🚦··│🚶···│·🚗··│····│····│····│····│····│····│····│····│···· ║
║ │····│🚗···│····│····│····│····│····│····│····│····│····│···· ║
║ │····│·🚗··│····│····│····│····│····│····│····│····│····│···· ║
║ │····│····│····│····│·🚶··│····│····│····│····│····│····│···· ║
╚════════════════════════════════════════════════════════════════════╝
```

## ⚙️ Como Funciona

### Arquitetura

1. **CityMap.java** - Renderiza o mapa ASCII com as posições dos agentes
2. **CityMapManager.java** - Singleton que coleta as posições dos agentes
3. **Agentes** - Reportam suas posições conforme se movem

### Frequência de Atualização

- Mapa exibe **a cada 3 segundos** automaticamente
- Agentes reportam posição após cada movimento
- Estatísticas atualizadas em tempo real

### Barra de Estatísticas

```
🚗 Carros: 3  |  🚶 Pedestres: 4  |  🚦 Semáforos: 2
```

Mostra a contagem atual de cada tipo de agente na simulação.

## 🎮 Executando o Simulador

```bash
# Construir
./gradlew clean build

# Executar com visualização
./gradlew run
```

## 📝 Personalização

### Alterar Tamanho do Mapa

Edite `CityMapManager.java`:
```java
map = new CityMap(100, 100);  // Tamanho da cidade
```

Edite a chamada `CityMap.render()`:
```java
map.render(60, 20);  // Largura, altura da visualização
```

### Alterar Frequência de Atualização

Edite `CityMapManager.java`:
```java
private static final long UPDATE_INTERVAL = 3000; // milissegundos
```

### Desabilitar Exibição do Mapa

Comente o reporte de posição nos arquivos dos agentes:
```java
// org.citysimulator.visualization.CityMapManager.getInstance()
//     .updateAgent(agent.getId().getName(), posX, posY, "car");
```

## 🎨 Interpretação do Mapa

### Cenário de Exemplo

```
║ │────│────│🚶───│───🚶│────│────│────│────│────│────│────│──── ║
║ │·🚦··│🚶···│·🚗··│····│····│····│····│····│····│····│····│···· ║
║ │····│🚗···│····│····│····│····│····│····│····│····│····│···· ║
```

**Lendo o mapa:**
- Linha 1: Dois pedestres na rua horizontal
- Linha 2: Semáforo no cruzamento, pedestre e carro nas proximidades
- Linha 3: Carro na rua vertical
- Ruas formam um padrão de grade
- Pontos representam prédios/quarteirões

### Movimento dos Agentes

Observe os agentes se moverem ao longo do tempo:

**Tempo 0:**
```
║ │·🚗··│····│····│
```

**Tempo +3s:**
```
║ │··🚗·│····│····│
```

**Tempo +6s:**
```
║ │···🚗│····│····│
```

Carros e pedestres se movem em direção aos seus destinos!

## 🔧 Detalhes de Implementação

### Reporte dos Agentes

Cada agente reporta sua posição:

**Carros (SimpleCarAgent.java):**
```java
org.citysimulator.visualization.CityMapManager.getInstance()
    .updateAgent(agent.getId().getName(), posX, posY, "car");
```

**Pedestres (SimplePedestrianAgent.java):**
```java
org.citysimulator.visualization.CityMapManager.getInstance()
    .updateAgent(agent.getId().getName(), posX, posY, "pedestrian");
```

**Semáforos (SimpleTrafficLightAgent.java):**
```java
org.citysimulator.visualization.CityMapManager.getInstance()
    .updateAgent(agent.getId().getName(), posX, posY, "trafficlight");
```

### Escalonamento de Coordenadas

A cidade 100x100 é reduzida para caber em uma visualização 60x20:
- Cada célula do mapa representa múltiplas coordenadas da cidade
- Fator de escala calculado automaticamente
- Mantém as proporções

## 🎯 Funcionalidades

✅ **Atualizações em tempo real** - Mapa atualiza a cada 3 segundos
✅ **Rastreamento de agentes** - Todos os agentes visíveis no mapa
✅ **Estatísticas** - Contagem de agentes exibida
✅ **Grade de ruas** - Rede visual de ruas
✅ **Ícones emoji** - Fácil identificação dos tipos de agentes
✅ **Escalonamento automático** - Ajusta a qualquer tamanho de cidade

## 🐛 Solução de Problemas

**Mapa não exibe:**
- Verifique saída do console para erros
- Certifique-se de que os agentes estão inicializando corretamente
- Verifique se UPDATE_INTERVAL é razoável

**Agentes não visíveis:**
- Verifique se as posições estão dentro dos limites do mapa
- Confirme se o reporte dos agentes está habilitado
- Certifique-se de que os agentes estão realmente se movendo

**Mapa atualiza muito rápido/devagar:**
- Ajuste UPDATE_INTERVAL em CityMapManager.java
- Considere a velocidade de movimento dos agentes

## 📚 Arquivos Envolvidos

- `src/main/java/org/citysimulator/visualization/CityMap.java`
- `src/main/java/org/citysimulator/visualization/CityMapManager.java`
- `src/main/java/org/citysimulator/agents/car/SimpleCarAgent.java`
- `src/main/java/org/citysimulator/agents/pedestrian/SimplePedestrianAgent.java`
- `src/main/java/org/citysimulator/agents/trafficlight/SimpleTrafficLightAgent.java`

---

**Aproveite assistindo sua cidade ganhar vida! 🏙️🚗🚶🚦**
