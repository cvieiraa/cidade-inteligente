# 🏙️ Simulador de Cidade Inteligente - Sistema Multi-Agente BDI para Simulação de Tráfego Urbano

Um sistema avançado de simulação de tráfego urbano baseado em agentes multi-inteligentes, desenvolvido com a arquitetura **BDI (Belief-Desire-Intention)** usando o framework **Jadex 4.0**. O projeto demonstra como agentes autônomos podem coordenar dinâmicas urbanas complexas, tomar decisões baseadas em crenças dinâmicas e exibir comportamentos emergentes realistas em um ambiente de cidade inteligente.

## 📋 Sobre o Projeto

O **Simulador de Cidade Inteligente** é um sistema que implementa um ambiente urbano multi-agente inteligente usando a arquitetura BDI (Belief-Desire-Intention) através do framework Jadex 4.0. Cada entidade da cidade (carros, semáforos, pedestres) é modelada como um agente BDI autônomo com suas próprias crenças, objetivos e planos, permitindo simulações realistas de tráfego urbano com comportamentos emergentes naturais.

### 🎯 Objetivos Principais

- Demonstrar a **arquitetura BDI** em um cenário de simulação de tráfego urbano
- Implementar **coordenação multi-agente** sem controle centralizado rígido
- Simular **comportamentos emergentes** baseados em regras de trânsito simples
- Modelar **fluxo de tráfego dinâmico** e seu impacto na tomada de decisão
- Integrar **percepção ambiental** (ruas, cruzamentos, sinais) nas decisões dos agentes

## ✨ Funcionalidades

- **🚗 Agentes de Carro Autônomos**: Veículos que navegam pela cidade seguindo regras de trânsito
- **🚦 Agentes de Semáforo Inteligentes**: Sinais de trânsito que controlam o fluxo de veículos e pedestres  
- **🚶 Agentes de Pedestres**: Indivíduos caminhando pela cidade, atravessando em faixas de pedestres
- **🏙️ Ambiente Dinâmico**: Ruas, cruzamentos e faixas de pedestres interativas
- **⚙️ Múltiplas Configurações**: Cenários pré-configurados desde simulações mínimas até grandes cidades
- **📊 Visualização em Tempo Real**: Mapa ASCII da cidade com agentes em movimento
- **🧠 Comportamentos Emergentes**: Padrões de tráfego naturais surgindo da interação entre agentes

## 🧠 Arquitetura BDI

### O que é BDI?

A arquitetura **BDI (Belief-Desire-Intention)** é um modelo de raciocínio prático para agentes inteligentes que separa:

1. **Beliefs (Crenças)** - Conhecimento sobre o mundo (estado do ambiente)
2. **Desires/Goals (Desejos/Objetivos)** - Objetivos a serem alcançados
3. **Intentions/Plans (Intenções/Planos)** - Ações escolhidas para alcançar objetivos

### Por que BDI?

✅ **Reativo** - Responde imediatamente a mudanças ambientais  
✅ **Proativo** - Agentes tomam iniciativa para alcançar objetivos  
✅ **Modular** - Fácil de adicionar novos comportamentos  
✅ **Declarativo** - Comportamento emerge de regras, não código procedural  
✅ **Escalável** - Funciona com qualquer número de agentes

## 🏗️ Estrutura do Sistema Multi-Agente

### Tipos de Agentes

#### 1. 🚗 **Agente de Carro**

Agente de veículo autônomo que navega pela cidade com comportamento inteligente.

**Principais Crenças:**
```java
@Belief Position currentPosition;              // Localização atual na cidade
@Belief Position destination;                  // Destino alvo
@Belief double speed = 0;                      // Velocidade atual (km/h)
@Belief double maxSpeed = 50;                  // Velocidade máxima permitida
@Belief boolean stoppedAtLight = false;        // Parado no semáforo
@Belief List<Position> nearbyVehicles;         // Veículos próximos a evitar
@Belief List<Position> nearbyPedestrians;      // Pedestres próximos
@Belief TrafficLightState currentLightState;   // Estado do semáforo próximo
@Belief Route plannedRoute;                    // Rota planejada até destino
```

**Objetivos:**
1. **DriveToDestination** - Navegar até localização alvo
2. **StopAtLight** - Parar em semáforos vermelhos  
3. **AvoidCollision** - Prevenir colisões com veículos e pedestres
4. **MaintainSafeDistance** - Manter distância segura de outros veículos
5. **YieldToPedestrians** - Dar preferência a pedestres em faixas
6. **FollowTrafficRules** - Seguir regras de trânsito

**Comportamentos:**
- 🚦 **Seguimento de regras de trânsito** - Para em luzes vermelhas, segue limites de velocidade
- 🎯 **Busca de destino** - Planeja e executa rota até o destino
- 🛡️ **Evitamento de colisão** - Detecta e evita obstáculos dinamicamente
- 🚗 **Controle dinâmico de velocidade** - Ajusta velocidade baseado nas condições
- 🚶 **Consciência de pedestres** - Detecta e respeita pedestres atravessando

#### 2. 🚦 **Agente de Semáforo**

Sinal de trânsito inteligente que controla o fluxo de cruzamentos com lógica adaptativa.

**Principais Crenças:**
```java
@Belief LightState currentState = LightState.RED;  // Estado atual do sinal
@Belief Position position;                          // Localização do cruzamento
@Belief long redDuration = 5000;                    // Duração da luz vermelha (ms)
@Belief long yellowDuration = 2000;                 // Duração da luz amarela (ms)
@Belief long greenDuration = 5000;                  // Duração da luz verde (ms)
@Belief boolean isCycling = false;                  // Atualmente ciclando estados
@Belief int vehiclesWaiting = 0;                    // Veículos esperando
@Belief int pedestriansWaiting = 0;                 // Pedestres esperando
@Belief TrafficDensity currentDensity;              // Densidade de tráfego atual
```

**Objetivos:**
1. **ChangeLight** - Mudar para um estado específico da luz
2. **CycleLight** - Ciclar continuamente VERMELHO → VERDE → AMARELO → VERMELHO
3. **AdaptToTraffic** - Adaptar tempos baseado no tráfego
4. **ManagePedestrianCrossing** - Gerenciar travessia de pedestres
5. **OptimizeFlow** - Otimizar fluxo de tráfego

**Comportamentos:**
- 🔴 **Estado VERMELHO** - Veículos devem parar, pedestres podem atravessar
- 🟡 **Estado AMARELO** - Preparar para parar, limpar cruzamento
- 🟢 **Estado VERDE** - Veículos podem prosseguir
- ♻️ **Ciclagem inteligente** - Ajusta tempos baseado no tráfego detectado
- 📊 **Monitoramento de fluxo** - Conta veículos e pedestres para otimização

#### 3. 🚶 **Agente de Pedestre**

Pedestre individual caminhando pela cidade com comportamento realista de navegação.

**Principais Crenças:**
```java
@Belief Position currentPosition;               // Localização atual
@Belief Position destination;                   // Destino alvo
@Belief double walkingSpeed = 5;                // Velocidade de caminhada (km/h)
@Belief boolean waitingAtCrosswalk = false;     // Esperando para atravessar
@Belief boolean crossingStreet = false;         // Atualmente atravessando
@Belief List<Position> nearbyVehicles;          // Veículos a evitar
@Belief TrafficLightState nearestLightState;    // Estado do semáforo mais próximo
@Belief Route walkingRoute;                     // Rota de caminhada planejada
@Belief SafetyLevel currentSafetyLevel;         // Nível de segurança percebido
```

**Objetivos:**
1. **WalkToDestination** - Caminhar até localização alvo
2. **CrossStreet** - Atravessar rua com segurança em faixas de pedestres
3. **WaitForSignal** - Esperar por sinal de pedestres em cruzamentos
4. **AvoidVehicles** - Evitar colisões com veículos
5. **FindSafePath** - Encontrar caminho mais seguro
6. **UsesSidewalk** - Permanecer em calçadas quando possível

**Comportamentos:**
- 🚶 **Navegação na calçada** - Caminha preferencialmente nas calçadas
- 🚦 **Consciência de sinais** - Espera por sinais de pedestres apropriados
- 👀 **Evitamento de veículos** - Olha para ambos os lados antes de atravessar
- 🎯 **Busca de destino** - Planeja rota de caminhada eficiente
- ⚡ **Comportamento adaptativo** - Ajusta velocidade baseado na situação

### 💭 Sistema de Fluxo de Tráfego

O fluxo de tráfego é um sistema dinâmico que afeta profundamente o comportamento dos agentes:

| Densidade | Velocidade Média | Comportamento dos Agentes | Adaptações dos Semáforos |
|-----------|------------------|---------------------------|---------------------------|
| **Baixa** | 45-50 km/h | 🟢 Movimento fluido, poucos stops | ⏱️ Ciclos padrão |
| **Média** | 30-40 km/h | 🟡 Algumas paradas, navegação cuidadosa | ⚙️ Tempos ajustados |
| **Alta** | 15-25 km/h | 🔴 Paradas frequentes, filas | 🚦 Ciclos otimizados |
| **Crítica** | 5-10 km/h | 🚨 Congestionamento, rotas alternativas | 🔄 Coordenação entre semáforos |

#### Como o Fluxo Afeta o BDI

```java
// Carros ajustam comportamento baseado na densidade
private boolean shouldChangeRoute() {
    double currentDensity = city.getTrafficDensity(currentPosition);
    return switch(getDensityLevel(currentDensity)) {
        case LOW -> false;           // Continua rota atual
        case MEDIUM -> Math.random() < 0.2;  // 20% chance de rota alternativa
        case HIGH -> Math.random() < 0.5;    // 50% chance
        case CRITICAL -> Math.random() < 0.8; // 80% chance - evita congestionamento
    };
}

// Semáforos adaptam tempos baseado no tráfego
@Goal
public class AdaptToTrafficGoal {
    @GoalTargetCondition(beliefs={"vehiclesWaiting", "currentDensity"})
    public boolean checkTarget() {
        // Ativo quando há tráfego para otimizar
        boolean shouldOptimize = vehiclesWaiting > 3 || currentDensity.isHigh();
        return !shouldOptimize; // false = executa otimização
    }
}
```

#### Mudanças de Fluxo

**Melhora o fluxo:**
- ✅ Semáforos coordenados
- ✅ Carros respeitando distâncias
- ✅ Pedestres usando faixas apropriadas
- ✅ Rotas alternativas em congestionamentos

**Piora o fluxo:**
- ❌ Violações de trânsito
- ❌ Paradas desnecessárias
- ❌ Travessias irregulares de pedestres
- ❌ Semáforos desincronizados

---

## �️ Sistema de Ambiente Urbano

A cidade possui **diferentes tipos de infraestrutura** que afetam o movimento:

| Elemento | Símbolo | Velocidade | Restrições | Características |
|----------|---------|------------|------------|-----------------|
| **Rua Principal** | `═` | 50 km/h | Veículos apenas | 🛣️ Fluxo rápido |
| **Rua Secundária** | `─` | 30 km/h | Veículos + ônibus | 🏘️ Área residencial |
| **Cruzamento** | `┼` | 10 km/h | Todos param | 🚦 Controle de tráfego |
| **Faixa de Pedestres** | `≡` | 5 km/h | Prioridade pedestre | 🚶 Travessia segura |
| **Calçada** | `▓` | Caminhada | Apenas pedestres | 👥 Área exclusiva |

### Objetivos de Navegação Inteligente

```java
// Carros buscam rotas eficientes
@Goal
public class FindOptimalRouteGoal {
    @GoalTargetCondition(beliefs={"currentPosition", "destination", "trafficData"})
    public boolean checkTarget() {
        // Buscar nova rota quando:
        // - Há congestionamento à frente
        // - Rota atual muito lenta
        // - Semáforos problemáticos
        boolean shouldReroute = trafficAhead.isCongested() || 
                               currentSpeed < (maxSpeed * 0.3) ||
                               upcomingLights.allRed();
        return !shouldReroute;
    }
}

// Pedestres buscam travessias seguras
@Goal
public class FindSafeCrossingGoal {
    @GoalTargetCondition(beliefs={"nearbyVehicles", "lightState", "crossingDistance"})
    public boolean checkTarget() {
        double safetyIndex = calculateSafetyIndex();
        // Buscar alternativa quando inseguro
        boolean isSafe = lightState.allowsPedestrians() && 
                        nearbyVehicles.isEmpty() && 
                        safetyIndex > 0.7;
        return isSafe; // true = seguro (para de buscar)
    }
}
```

---

## 🤝 Comunicação Multi-Agente

### Sistema de Mensagens

Os agentes comunicam-se **diretamente** para coordenação:

#### 1. **Traffic Updates** (Atualizações de Tráfego)
```java
// Carro reporta congestionamento
TrafficUpdateMessage message = new TrafficUpdateMessage(
    agent.getId(), 
    position, 
    trafficDensity,
    "Heavy traffic detected"
);
```

#### 2. **Light Coordination** (Coordenação de Semáforos)
```java
// Semáforo coordena com vizinhos
LightCoordinationMessage message = new LightCoordinationMessage(
    agent.getId(),
    currentState,
    nextStateChangeTime,
    vehicleCount
);
```

#### 3. **Pedestrian Alerts** (Alertas de Pedestres)
```java
// Pedestre sinaliza intenção de atravessar
CrossingIntentMessage message = new CrossingIntentMessage(
    agent.getId(),
    crossingPosition,
    estimatedCrossingTime,
    urgencyLevel
);
```

#### 4. **Emergency Signals** (Sinais de Emergência)
```java
// Agente reporta situação de emergência
EmergencyMessage message = new EmergencyMessage(
    agent.getId(), 
    emergencyType, 
    location,
    "Accident blocking lane"
);
```

### Comportamentos Emergentes

A comunicação entre agentes gera **comportamentos emergentes** não programados explicitamente:

✨ **Ondas verdes** - Semáforos se sincronizam naturalmente  
✨ **Desvios cooperativos** - Carros compartilham rotas alternativas  
✨ **Agrupamento de pedestres** - Pedestres aguardam em grupos para atravessar  
✨ **Fluxo adaptativo** - Velocidade se ajusta automaticamente ao tráfego

---

## ⚙️ Padrões BDI Implementados

### 1. Padrão de Percepção Contínua (Continuous Perception Pattern)

Inspirado nos melhores padrões BDI para monitoramento ambiental:

```java
@Goal(excludemode=ExcludeMode.Never, recur=true)
public class MonitorTrafficGoal {
    @GoalTargetCondition(beliefs="environment")
    public boolean checkTarget() {
        return false; // NUNCA alcançado - sempre ativo
    }
}

@Plan(trigger=@Trigger(goals=MonitorTrafficGoal.class))
public void monitorTrafficPlan() {
    // Atualiza crenças continuamente
    List<Vehicle> nearbyVehicles = city.getNearbyVehicles(position);
    List<Pedestrian> nearbyPedestrians = city.getNearbyPedestrians(position);
    TrafficLight nearestLight = city.getNearestTrafficLight(position);
    
    setNearbyVehicles(nearbyVehicles);
    setNearbyPedestrians(nearbyPedestrians);
    setNearestLightState(nearestLight.getCurrentState());
    setTrafficDensity(calculateDensity());
}
```

### 2. Padrão de Goal Target Condition

**Regra de Ouro para Simulação Urbana:**
- Retorne `true` quando o objetivo está **ALCANÇADO** (plano deve PARAR)
- Retorne `false` quando o objetivo **NÃO está alcançado** (plano deve EXECUTAR)

```java
@GoalTargetCondition(beliefs={"currentPosition", "destination"})
public boolean checkTarget() {
    // Objetivo alcançado quando chegou ao destino
    boolean hasArrived = currentPosition.equals(destination);
    return hasArrived; // true = parar, false = continuar
}
```

### 3. Padrão de Hierarquia de Objetivos Urbanos

```
SafeNavigationGoal (Prioridade Máxima)
  ├── AvoidCollisionGoal (Segurança crítica)
  │     └── Plan: emergencyBrake(), changeLane(), stop()
  │
  ├── FollowTrafficRulesGoal (Obediência legal)
  │     └── Plan: stopAtLight(), yieldToPedestrians(), followSpeedLimit()
  │
  ├── OptimizeRouteGoal (Eficiência)
  │     └── Plan: findShortestPath(), avoidCongestion()
  │
  └── CooperateWithOthersGoal (Cortesia urbana)
        └── Plan: giveWay(), signalIntentions(), helpPedestrians()
```

### 4. Padrão de Decisão Adaptativa

```java
@Plan(trigger=@Trigger(goals=NavigateCityGoal.class))
public void navigateCityPlan() {
    // Usa CRENÇAS, não consultas diretas
    if (nearbyPedestrians.isAnyCrossing()) {
        // Prioridade para pedestres
        slowDownAndYield();
    } else if (currentTrafficLight.isRed()) {
        stopAtLight();
    } else if (trafficDensity.isHigh()) {
        considerAlternativeRoute();
    } else {
        proceedToDestination();
    }
}
```

---

## 🚦 Regras de Trânsito e Comportamentos

### Navegação de Carros

**Velocidades por Tipo de Via:**
```java
- Rua principal: 50 km/h
- Rua secundária: 30 km/h  
- Próximo a cruzamento: 20 km/h
- Em congestionamento: 5-15 km/h
```

**Prioridades de Decisão:**
```java
1. EMERGÊNCIA: Evitar colisão (sempre)
2. LEGAL: Parar em semáforo vermelho
3. CORTESIA: Dar passagem a pedestres
4. EFICIÊNCIA: Escolher rota mais rápida
```

### Comportamento de Semáforos

**Ciclo Padrão:**
```java
VERMELHO (5s) → VERDE (8s) → AMARELO (2s) → VERMELHO
```

**Adaptação Inteligente:**
```java
// Semáforo detecta tráfego intenso
if (vehiclesWaiting > 5) {
    greenDuration += 3000; // +3s verde
    redDuration -= 1000;   // -1s vermelho
}

// Semáforo detecta pedestres esperando
if (pedestriansWaiting > 3) {
    triggerPedestrianCycle(); // Ciclo especial para pedestres
}
```

### Movimento de Pedestres

**Estratégias de Travessia:**
```java
1. PREFERÊNCIA: Usar faixas de pedestres com semáforo
2. OPORTUNIDADE: Atravessar quando não há veículos próximos
3. PACIÊNCIA: Aguardar até situação segura
4. AGRUPAMENTO: Aguardar outros pedestres para travessia em grupo
```

### Coordenação Multi-Agente Avançada

Quando múltiplos agentes estão próximos, emergem **comportamentos coordenados**:

```java
Tráfego intenso → Carros formam filas organizadas
Pedestres em grupo → Atravessam coordenadamente  
Semáforos próximos → Sincronizam para ondas verdes
Emergência → Todos agentes cooperam para dar passagem
```

---

## 📁 Estrutura do Projeto

```
cidade-inteligente/
├── src/main/java/org/citysimulator/
│   ├── Main.java                          # Ponto de entrada da aplicação
│   ├── agents/
│   │   ├── car/
│   │   │   ├── SimpleCarAgent.java        # Agente BDI de carro
│   │   │   ├── NavigationPlan.java        # Plano de navegação
│   │   │   ├── TrafficRulesPlan.java      # Plano de regras de trânsito
│   │   │   └── CollisionAvoidancePlan.java # Plano de evitamento
│   │   ├── trafficlight/
│   │   │   ├── SimpleTrafficLightAgent.java # Agente BDI de semáforo
│   │   │   ├── LightCyclePlan.java         # Plano de ciclagem
│   │   │   └── TrafficOptimizationPlan.java # Plano de otimização
│   │   └── pedestrian/
│   │       ├── SimplePedestrianAgent.java  # Agente BDI de pedestre
│   │       ├── WalkingPlan.java           # Plano de caminhada
│   │       ├── CrossingPlan.java          # Plano de travessia
│   │       └── SafetyPlan.java            # Plano de segurança
│   ├── environment/
│   │   ├── City.java                      # Modelo do ambiente da cidade
│   │   ├── Street.java                    # Representação de rua
│   │   ├── Intersection.java              # Modelo de cruzamento
│   │   ├── TrafficDensity.java            # Sistema de densidade
│   │   └── UrbanMap.java                  # Mapa urbano completo
│   ├── visualization/
│   │   ├── CityMap.java                   # Visualização ASCII da cidade
│   │   └── CityMapManager.java            # Gerenciador de visualização
│   └── util/
│       ├── Position.java                  # Sistema de coordenadas
│       ├── Route.java                     # Representação de rotas
│       └── TrafficLogger.java             # Sistema de logging

src/main/resources/org/citysimulator/
└── CitySimulator.application.xml          # Configuração da aplicação

docs/
├── CITY_SIMULATOR_REFERENCE.md           # Referência rápida
├── BDI_PATTERNS_GUIDE.md                 # Padrões BDI implementados
├── TRAFFIC_SIMULATION_GUIDE.md           # Guia de simulação
└── AGENT_COMMUNICATION_GUIDE.md          # Comunicação entre agentes

build.gradle.kts                          # Configuração do projeto
settings.gradle.kts                       # Configurações do Gradle
README.md                                 # Esta documentação
```

## 🚀 Construção e Execução

### Pré-requisitos
- **Java 11** ou superior instalado
- **Gradle** (incluído via wrapper - não precisa instalar)
- **Terminal/Console** (Linux, macOS, Windows)

### Instalação

1. **Clone o repositório:**
```bash
git clone https://github.com/EzioPP/Cidade-Inteligente.git
cd cidade-inteligente
```

2. **Verifique a versão do Java:**
```bash
java -version
# Deve mostrar Java 11 ou superior
```

### Execução

#### Método 1: Executar diretamente (Recomendado)

**Linux/macOS:**
```bash
./gradlew run
```

**Windows:**
```cmd
gradlew.bat run
```

#### Método 2: Compilar e executar separadamente

**Linux/macOS:**
```bash
# 1. Compilar o projeto
./gradlew build

# 2. Executar o JAR gerado
java -jar build/libs/cidade-inteligente-1.0.jar
```

**Windows:**
```cmd
# 1. Compilar o projeto
gradlew.bat build

# 2. Executar o JAR gerado
java -jar build\libs\cidade-inteligente-1.0.jar
```

#### Método 3: Com logs detalhados

**Linux/macOS:**
```bash
# Ver apenas logs de tráfego
./gradlew run 2>&1 | grep -E '\[TRAFFIC\]|\[NAVIGATION\]|\[FLOW\]'

# Ver todos os logs de agentes
./gradlew run 2>&1 | grep -E '\[AGENT\]'

# Ver eventos de coordenação
./gradlew run 2>&1 | grep -E 'COORDINATION|EMERGENCY|OPTIMIZATION'
```

**Windows (PowerShell):**
```powershell
# Ver apenas logs específicos
gradlew.bat run 2>&1 | Select-String -Pattern "TRAFFIC|NAVIGATION|FLOW"
```

### Configurações Opcionais

#### Ajustar número de agentes

Edite o arquivo `CitySimulator.application.xml`:

```xml
<configuration name="Cidade Personalizada">
    <components>
        <component type="Car" number="15"/>        <!-- Mais carros -->
        <component type="TrafficLight" number="8"/> <!-- Mais semáforos -->
        <component type="Pedestrian" number="25"/>  <!-- Mais pedestres -->
    </components>
</configuration>
```

#### Alterar tamanho da cidade

Edite `src/main/java/org/citysimulator/Main.java`:

```java
// Linha ~25-30
City city = new City("Metrópole", 150, 150); // Cidade maior (150x150)
```

#### Desabilitar logs de debug

Edite `src/main/resources/simplelogger.properties`:

```properties
# Mudar de DEBUG para INFO
org.slf4j.simpleLogger.defaultLogLevel=INFO
```

### Saída Esperada

```
╔═══════════════════════════════════════════════════════╗
║        🏙️  SIMULADOR DE CIDADE INTELIGENTE 🏙️       ║
╚═══════════════════════════════════════════════════════╝

Tempo: 15:32  │  🚗 Carros: 12  │  🚶 Pedestres: 8  │  🚦 Semáforos: 4

┌─ EVENTOS RECENTES ────────────────────────────────────┐
  🚗 Carro@123 chegou ao destino (Shopping Center)
  🚦 Semáforo@456 otimizou tempo para reduzir fila
  🚶 Pedestre@789 atravessou com segurança na faixa
  🚦 Coordenação: Onda verde na Avenida Principal
└───────────────────────────────────────────────────────┘

┌─ 🗺️  MAPA DA CIDADE ──────────────────────────────────┐
│ ▓ ▓ ▓ ═ ═ ═ ▓ ▓ ▓ ═ ═ ═ ▓ ▓ ▓ ═ ═ ═ ▓ ▓ ▓ ═ ═ ═ ▓ │
│ ▓ ▓ ▓ 🚗 ═ ═ ▓ ▓ ▓ ═ 🚗 ═ ▓ ▓ ▓ ═ ═ ═ ▓ ▓ ▓ ═ ═ ═ ▓ │
│ ▓ ▓ ▓ ═ ═ ═ ▓ 🚶 ▓ ═ ═ ═ ▓ ▓ ▓ 🚗 ═ ═ ▓ ▓ ▓ ═ ═ ═ ▓ │
│ ─ ─ ┼ ─ ─ ┼ ─ ─ ┼ ─ ─ ┼ ─ ─ ┼ ─ ─ ┼ ─ ─ ┼ ─ ─ ┼ ─ │
│ ▓ ▓ ▓ ═ ═ ═ ▓ ▓ ▓ ═ ═ ═ ▓ ▓ ▓ ═ ═ ═ ▓ ▓ ▓ 🚗 ═ ═ ▓ │
│ ▓ 🚶 ▓ ═ ═ ═ ▓ ▓ ▓ ═ ═ ═ ▓ ▓ ▓ ═ ═ ═ ▓ ▓ ▓ ═ ═ ═ ▓ │
│ ▓ ▓ ▓ ═ ═ ═ ▓ ▓ ▓ 🚦 ═ ═ ▓ ▓ ▓ ═ ═ ═ ▓ ▓ ▓ ═ ═ ═ ▓ │
└───────────────────────────────────────────────────────┘

🚗 Carros: 12 | 🚶 Pedestres: 8 | 🚦 Semáforos: 4 | 📊 Densidade: Média
```

## ⚙️ Configurações

O simulador inclui vários cenários pré-configurados:

| Configuração | Carros | Semáforos | Pedestres | Densidade | Uso Recomendado |
|--------------|--------|-----------|-----------|-----------|-----------------|
| **Teste Mínimo** | 1 | 1 | 1 | Muito Baixa | 🧪 Testes e desenvolvimento |
| **Cidade Pequena** | 3 | 2 | 4 | Baixa | 🏘️ Simulação de bairro |
| **Cidade Média** | 5 | 4 | 8 | Média | 🏙️ Centro urbano |
| **Cidade Grande** | 10 | 6 | 15 | Alta | 🌆 Metrópole |
| **Megacidade** | 20 | 12 | 30 | Crítica | 🌃 Estresse-teste |

### Personalizando Configurações

Edite `CitySimulator.application.xml` para criar suas próprias configurações:

```xml
<configurations>
    <configuration name="Minha Cidade">
        <components>
            <component type="Car" number="8"/>
            <component type="TrafficLight" number="6"/>
            <component type="Pedestrian" number="12"/>
        </components>
        <parameters>
            <parameter name="cityWidth" value="100"/>
            <parameter name="cityHeight" value="100"/>
            <parameter name="maxSpeed" value="50"/>
            <parameter name="trafficDensityThreshold" value="0.3"/>
        </parameters>
    </configuration>
</configurations>
```

### Configurações Avançadas

#### Ajustar Comportamento dos Agentes

**Velocidade dos Carros**: Edite `SimpleCarAgent.java`
```java
@Belief private double maxSpeed = 50.0;        // km/h máxima
@Belief private double safeFollowingDistance = 10.0; // metros
@Belief private double reactionTime = 1.5;     // segundos
```

**Timing dos Semáforos**: Edite `SimpleTrafficLightAgent.java`
```java
@Belief private long redDuration = 8000;       // 8 segundos vermelho
@Belief private long greenDuration = 12000;    // 12 segundos verde
@Belief private long yellowDuration = 3000;    // 3 segundos amarelo
@Belief private boolean adaptiveMode = true;   // Modo adaptativo ativo
```

**Comportamento dos Pedestres**: Edite `SimplePedestrianAgent.java`
```java
@Belief private double walkingSpeed = 5.0;     // km/h de caminhada
@Belief private double patienceLevel = 30.0;   // segundos de espera máxima
@Belief private double riskTolerance = 0.2;    // tolerância a risco (0-1)
```

#### Configurar Densidade de Tráfego

```java
// Em City.java
public enum TrafficDensity {
    VERY_LOW(0.0, 0.1),    // 0-10% da capacidade
    LOW(0.1, 0.3),         // 10-30% da capacidade  
    MEDIUM(0.3, 0.6),      // 30-60% da capacidade
    HIGH(0.6, 0.8),        // 60-80% da capacidade
    CRITICAL(0.8, 1.0);    // 80-100% da capacidade
}
```

## 🛠️ Tecnologias

- **Jadex 4.0.250**: Plataforma multi-agente com suporte BDI robusto
- **Java 11**: Linguagem de programação principal
- **Gradle**: Sistema de automação de construção
- **SLF4J**: Framework de logging para debugging e monitoramento

### Dependências Principais

```kotlin
dependencies {
    implementation("org.activecomponents.jadex:jadex-distribution-standard:4.0.250")
    implementation("org.activecomponents.jadex:jadex-kernel-bdiv3:4.0.250")
    implementation("org.slf4j:slf4j-simple:2.0.16")
    
    // Dependências de teste
    testImplementation("org.junit.jupiter:junit-jupiter:5.9.2")
    testImplementation("org.mockito:mockito-core:5.1.1")
}
```

### Arquitetura Técnica

```mermaid
graph TB
    A[Jadex Platform] --> B[BDI Agent Engine]
    B --> C[City Simulator Application]
    C --> D[Car Agents]
    C --> E[Traffic Light Agents] 
    C --> F[Pedestrian Agents]
    D --> G[City Environment]
    E --> G
    F --> G
    G --> H[ASCII Visualization]
```

## 📚 Conceitos-Chave de BDI

O sistema segue rigorosamente a arquitetura de agente BDI (Belief-Desire-Intention):

### 1. Beliefs (Crenças)
Representam o **conhecimento do agente sobre o mundo**:
- Posição atual e destino na cidade
- Estados dos semáforos próximos  
- Veículos e pedestres nas proximidades
- Densidade de tráfego atual
- Restrições de velocidade e movimento
- Condições de segurança percebidas

### 2. Goals/Desires (Objetivos/Desejos)
Representam **o que o agente quer alcançar**:
- Alcançar destino com segurança
- Seguir regras de trânsito rigorosamente
- Evitar colisões a todo custo
- Atravessar ruas com segurança
- Otimizar fluxo de tráfego
- Cooperar com outros agentes

### 3. Plans/Intentions (Planos/Intenções)
Representam **como alcançar os objetivos**:
- Dirigir em direção ao destino
- Parar em semáforos vermelhos
- Aguardar travessia segura
- Evitar obstáculos dinamicamente
- Ajustar velocidade baseado no tráfego
- Comunicar intenções a outros agentes

Cada agente percebe autonomamente seu ambiente urbano, toma decisões baseadas em suas crenças atualizadas e executa planos para alcançar seus objetivos de forma segura e eficiente.

### 4. Goal Target Conditions (Condições de Alcance de Objetivos)

Determinam **quando um objetivo está ativo ou alcançado**:

```java
// Exemplo: Objetivo de parar no semáforo
@GoalTargetCondition(beliefs={"nearestTrafficLight", "currentPosition"})
public boolean checkStopAtLightTarget() {
    TrafficLight light = nearestTrafficLight;
    boolean shouldStop = light != null && 
                        light.isRed() && 
                        distanceTo(light) < STOPPING_DISTANCE;
    
    // Retorna true quando objetivo alcançado (já parou)
    // Retorna false quando objetivo ativo (precisa parar)
    return !shouldStop;
}

// Exemplo: Objetivo de chegar ao destino
@GoalTargetCondition(beliefs={"currentPosition", "destination"})
public boolean checkArrivalTarget() {
    // true = alcançou destino (para de navegar)
    return currentPosition.isNear(destination, ARRIVAL_THRESHOLD);
}
```

### 5. Padrões BDI para Simulação Urbana

#### Padrão de Monitoramento Contínuo
```java
@Goal(excludemode=ExcludeMode.Never, recur=true)
public class ContinuousMonitoringGoal {
    // Sempre ativo - nunca alcançado
    @GoalTargetCondition
    public boolean checkTarget() {
        return false; // Monitoramento perpétuo
    }
}
```

#### Padrão de Segurança Prioritária
```java
@Goal(priority=1000) // Prioridade máxima
public class SafetyFirstGoal {
    @GoalTargetCondition(beliefs="dangerLevel")
    public boolean checkTarget() {
        // Ativo apenas quando há perigo
        return dangerLevel == DangerLevel.SAFE;
    }
}
```

#### Padrão de Coordenação Multi-Agente
```java
@Goal
public class CoordinateWithOthersGoal {
    @GoalTargetCondition(beliefs={"nearbyAgents", "communicationNeeded"})
    public boolean checkTarget() {
        boolean needsCoordination = !nearbyAgents.isEmpty() && 
                                   communicationNeeded;
        return !needsCoordination;
    }
}
```

## 🎯 Melhorias Futuras

Potenciais aprimoramentos para expandir o simulador:

### 🚀 Funcionalidades Técnicas
- **📊 Interface Gráfica Avançada** - Visualização 2D/3D da cidade e agentes
- **🗺️ Redes de Ruas Complexas** - Algoritmos de roteamento mais sofisticados
- **🚑 Veículos de Emergência** - Agentes com regras de prioridade especiais
- **🚌 Transporte Público** - Ônibus, metrô e bondes com paradas programadas
- **🅿️ Gestão de Estacionamento** - Comportamento de busca e ocupação de vagas
- **⚡ Veículos Elétricos** - Agentes com necessidade de recarga
- **📱 Aplicativo de Trânsito** - Interface para monitoramento em tempo real

### 🌍 Condições Ambientais
- **🌧️ Condições Climáticas** - Chuva, neve e vento afetando velocidade
- **🌙 Ciclos Dia/Noite** - Padrões de tráfego diferentes por horário
- **🚧 Obras e Bloqueios** - Obstáculos temporários requerendo desvios
- **📅 Eventos Especiais** - Jogos, shows e festivais alterando tráfego
- **🌊 Situações de Emergência** - Enchentes, acidentes e evacuações

### 🧠 Inteligência Avançada
- **💥 Simulação de Acidentes** - Resposta coordenada e gestão de incidentes
- **📈 Análise Preditiva** - Previsão de congestionamentos e otimização
- **🎨 Dashboard Analítico** - Métricas de performance e visualização de dados
- **🔄 Aprendizado Adaptativo** - Agentes que aprendem com experiências passadas
- **🤖 IA Generativa** - Criação automática de cenários de teste
- **🎮 Gamificação** - Elementos de jogo para engajamento dos usuários

### 🏗️ Arquitetura e Performance
- **☁️ Simulação Distribuída** - Execução em múltiplos servidores
- **⚡ Otimização de Performance** - Algoritmos mais eficientes para grandes escalas
- **📊 Métricas Avançadas** - Coleta e análise de dados de tráfego
- **🔌 APIs e Integração** - Conexão com sistemas reais de tráfego
- **🐳 Containerização** - Deploy com Docker e Kubernetes
- **📱 Aplicação Mobile** - Monitoramento via smartphone

### 🧪 Cenários de Pesquisa
- **🚗 Veículos Autônomos** - Simulação de carros sem motorista
- **🌱 Sustentabilidade** - Análise de emissões e eficiência energética
- **👥 Inclusão Social** - Acessibilidade para pessoas com deficiência
- **🏛️ Políticas Públicas** - Teste de regulamentações de trânsito
- **📊 Big Data** - Análise de padrões em grandes volumes de dados
- **🔗 IoT Integration** - Conectividade com sensores urbanos reais

## 🐛 Solução de Problemas

### Problemas de Construção

**❌ Falha na construção:**
```bash
# Limpar e reconstruir
./gradlew clean build
```

**❌ Dependências não encontradas:**
```bash
# Forçar download de dependências
./gradlew build --refresh-dependencies
```

### Problemas de Execução

**❌ Não consegue encontrar classe principal:**
- Verifique se `build.gradle.kts` tem: `mainClass.set("org.citysimulator.Main")`
- Confirme que o arquivo `Main.java` existe em `src/main/java/org/citysimulator/`

**❌ Agentes não iniciam:**
- Verifique se os caminhos em `CitySimulator.application.xml` estão corretos
- Certifique-se de que agentes têm `@Agent(type=BDIAgentFactory.TYPE)`
- Confirme que a plataforma Jadex inicializou corretamente

**❌ Sem saída visual:**
- Agentes podem ter completado objetivos muito rapidamente
- Adicione mais `System.out.println()` nos agentes para debugging
- Aumente tempos de sleep para desacelerar execução
- Verifique se a visualização ASCII está sendo renderizada

### Problemas de Permissão (Linux/macOS)

**❌ Erro: "Permission denied: ./gradlew"**
```bash
chmod +x gradlew
./gradlew build
```

### Problemas de Versão Java

**❌ Versão incompatível do Java:**
```bash
# Verificar versão atual
java -version

# Linux/macOS: Instalar Java 11
sudo apt install openjdk-11-jdk  # Ubuntu/Debian
brew install openjdk@11          # macOS

# Windows: Baixar do site oficial da Oracle ou OpenJDK
```

**❌ Definir JAVA_HOME:**

**Linux/macOS:**
```bash
# Encontrar caminho do Java
which java
/usr/libexec/java_home -V  # macOS apenas

# Definir JAVA_HOME
export JAVA_HOME=/usr/lib/jvm/java-11-openjdk-amd64
export PATH=$JAVA_HOME/bin:$PATH
```

**Windows:**
```cmd
# Abrir "Variáveis de Ambiente" e adicionar:
# JAVA_HOME = C:\Program Files\Java\jdk-11
# Adicionar %JAVA_HOME%\bin ao PATH
```

### Problemas de Performance

**🐌 Simulação muito lenta:**
- Reduza número de agentes em `CitySimulator.application.xml`
- Aumente intervalos de sleep nos agentes
- Desabilite logs de debug excessivos
- Considere usar configuração "Teste Mínimo"

**💻 Alto uso de memória:**
```bash
# Executar com mais memória
java -Xmx2G -jar build/libs/cidade-inteligente-1.0.jar
```

### Problemas de Logging

**❌ Logs excessivos:**
```properties
# Editar src/main/resources/simplelogger.properties
org.slf4j.simpleLogger.defaultLogLevel=WARN
org.slf4j.simpleLogger.log.org.citysimulator=INFO
```

**❌ Sem logs suficientes:**
```properties
# Ativar logs detalhados
org.slf4j.simpleLogger.defaultLogLevel=DEBUG
org.slf4j.simpleLogger.showDateTime=true
org.slf4j.simpleLogger.dateTimeFormat=HH:mm:ss.SSS
```

### Atalhos Úteis para Debugging

```bash
# Limpar build anterior
./gradlew clean

# Compilar sem executar
./gradlew build

# Ver tarefas disponíveis
./gradlew tasks

# Executar testes (se houver)
./gradlew test

# Gerar JAR executável standalone
./gradlew jar

# Verificar dependências
./gradlew dependencies

# Executar com profile de debug
./gradlew run --debug-jvm
```

### Checklist de Verificação

Quando a simulação não funciona como esperado:

- [ ] ✅ Java 11+ instalado e configurado
- [ ] ✅ Gradle wrapper executável (`chmod +x gradlew`)
- [ ] ✅ Projeto compila sem erros (`./gradlew build`)
- [ ] ✅ Arquivo `CitySimulator.application.xml` válido
- [ ] ✅ Agentes têm anotações BDI corretas
- [ ] ✅ Plataforma Jadex inicializa (logs mostram startup)
- [ ] ✅ Agentes são criados e instanciados
- [ ] ✅ Visualização da cidade aparece no console
- [ ] ✅ Agentes se movem e interagem

### Logs Importantes para Diagnóstico

```bash
# Inicialização da plataforma
[PLATFORM] Jadex platform startup successful

# Criação de agentes
[AGENT CREATION] Creating car agent: CarAgent@123
[AGENT CREATION] Creating traffic light: TrafficLightAgent@456

# Atividade dos agentes
[CAR AGENT] Driving to destination: (50, 75)
[TRAFFIC LIGHT] Cycling to GREEN state
[PEDESTRIAN] Waiting at crosswalk for safe crossing

# Coordenação
[COORDINATION] Car@123 yielding to pedestrian@789
[TRAFFIC FLOW] Optimizing light timing: +2s green duration
```

Se ainda houver problemas, consulte a documentação do Jadex ou abra uma issue no repositório.

## � Comportamentos Emergentes Observados

A interação entre agentes BDI gera **comportamentos emergentes** fascinantes não programados explicitamente:

### 1. 🚦 Ondas Verdes Espontâneas
Semáforos sem coordenação central acabam se sincronizando naturalmente devido a:
- Detecção de densidade de tráfego similar
- Adaptação temporal baseada em padrões de fluxo
- Comunicação indireta através do comportamento dos carros
- Otimização local que converge para solução global

**Exemplo observado:**
```
Cruzamento A: Verde 10s → Vermelho 5s
Cruzamento B: (3s depois) Verde 10s → Vermelho 5s  
Cruzamento C: (3s depois) Verde 10s → Vermelho 5s
Resultado: Onda verde natural sem programação central!
```

### 2. 🚗 Filas Auto-Organizadas
Carros formam filas ordenadas espontaneamente através de:
- Objetivo individual de evitar colisões
- Manutenção de distância segura
- Respeito mútuo às regras de trânsito
- Ajuste automático de velocidade

### 3. 🚶 Agrupamento de Pedestres
Pedestres se coordenam naturalmente para:
- Atravessar em grupos maiores (segurança em números)
- Aguardar timing ótimo coletivamente
- Compartilhar "conhecimento" sobre padrões de semáforos
- Criar pressão social para atravessias mais seguras

### 4. 🔄 Adaptação Dinâmica de Rotas
Carros descobrem rotas alternativas através de:
- Detecção individual de congestionamentos
- Exploração de caminhos menos utilizados
- Balanceamento natural da carga de tráfego
- Emergência de padrões de fluxo otimizados

### 5. 🤝 Cortesia Urbana Emergente
Comportamentos corteses surgem de regras simples:
- Carros dão preferência a pedestres além do exigido por lei
- Motoristas "abrem espaço" para veículos em situação difícil
- Sincronização não-verbal entre agentes
- Cooperação espontânea em cruzamentos complexos

### 6. 📊 Padrões de Rush Hour
Mesmo sem programação de horários, emergem:
- Concentração natural de tráfego em certas "horas"
- Adaptação coletiva a padrões de densidade
- Auto-regulação de velocidades em períodos críticos
- Distribuição temporal espontânea de viagens

---

## 🎓 Recursos de Aprendizado

### Documentação Interna
1. **CITY_SIMULATOR_REFERENCE.md** - Referência rápida em português
2. **BDI_PATTERNS_GUIDE.md** - Padrões BDI implementados 
3. **TRAFFIC_SIMULATION_GUIDE.md** - Guia de simulação de tráfego
4. **AGENT_COMMUNICATION_GUIDE.md** - Sistema de mensagens entre agentes

### Conceitos Demonstrados no Projeto
- ✅ **Arquitetura BDI com Jadex** - Implementação completa de agentes BDI
- ✅ **Coordenação multi-agente** - Múltiplos agentes trabalhando juntos
- ✅ **Comportamentos emergentes** - Padrões que surgem da interação
- ✅ **Sistemas dinâmicos de crenças** - Crenças que mudam com o ambiente
- ✅ **Hierarquia de objetivos** - Priorização inteligente de goals
- ✅ **Comunicação inter-agente** - Troca de informações entre agentes
- ✅ **Percepção ambiental** - Sensores e atualização de beliefs
- ✅ **Tomada de decisão baseada em estado** - Plans ativados por condições
- ✅ **Simulação de sistemas complexos** - Cidade como sistema adaptativo
- ✅ **Visualização em tempo real** - Monitoramento da simulação

### Aplicações Práticas dos Conceitos

#### 🏢 **Sistemas Empresariais**
- **Logística:** Otimização de rotas de entrega
- **Manufatura:** Coordenação de robôs em fábricas
- **Financeiro:** Agentes de trading automático
- **Atendimento:** Chatbots cooperativos

#### 🏛️ **Políticas Públicas**
- **Planejamento Urbano:** Teste de mudanças no trânsito
- **Emergências:** Simulação de evacuações
- **Sustentabilidade:** Análise de emissões de carbono
- **Transporte:** Otimização de transporte público

#### 🔬 **Pesquisa Acadêmica**
- **Inteligência Artificial:** Comportamentos emergentes
- **Sociologia:** Dinâmicas de grupo em ambientes urbanos
- **Engenharia:** Sistemas adaptativos complexos
- **Psicologia:** Tomada de decisão em multidões

### Recursos Externos Recomendados

#### 📚 **Livros Essenciais**
- "Programming Multi-Agent Systems in AgentSpeak using Jason" - Bordini et al.
- "An Introduction to MultiAgent Systems" - Michael Wooldridge  
- "Multi-Agent Systems: Algorithmic, Game-Theoretic and Logical Foundations" - Shoham & Leyton-Brown

#### 🌐 **Links Úteis**
- **Jadex Documentation:** https://www.activecomponents.org/
- **BDI Architecture Papers:** https://en.wikipedia.org/wiki/Belief%E2%80%93desire%E2%80%93intention_software_model
- **Multi-Agent Systems Community:** https://www.ifaamas.org/
- **Traffic Simulation Research:** https://sumo.dlr.de/docs/

#### 🎥 **Tutoriais e Cursos**
- Curso online: "Multi-Agent Systems" (Coursera/edX)
- Workshop: "Jadex BDI Agent Programming"
- Seminários: Conferências AAMAS (Autonomous Agents and MultiAgent Systems)

---

## 👥 Contribuindo

Este projeto é um **exemplo acadêmico** de sistemas multi-agente BDI. Contribuições são muito bem-vindas!

### 💡 Ideias para Contribuição

#### 🆕 **Novos Tipos de Agente**
- **🚲 Ciclista** - Agente com comportamento de bicicleta
- **🚌 Ônibus** - Transporte público com paradas programadas
- **🚑 Ambulância** - Veículo de emergência com prioridade
- **🚓 Policial** - Agente de controle de tráfego
- **🛴 Patinete** - Micro-mobilidade urbana
- **🚛 Caminhão** - Veículo de carga com restrições especiais

#### 🏗️ **Melhorias de Infraestrutura**
- **🚇 Sistema de Metrô** - Transporte subterrâneo
- **🌉 Pontes e Túneis** - Infraestrutura especial
- **🅿️ Estacionamentos** - Gestão de vagas
- **🚧 Obras** - Obstáculos temporários
- **📍 Pontos de Interesse** - Destinos específicos (hospital, escola, shopping)

#### 📊 **Análise e Métricas**
- **⏱️ Tempo Médio de Viagem** - Performance de rotas
- **🚦 Eficiência de Semáforos** - Otimização temporal
- **💨 Emissões de CO₂** - Impacto ambiental
- **🔥 Mapas de Calor** - Visualização de densidade
- **📈 Relatórios Automáticos** - Estatísticas da simulação

### 🛠️ Como Contribuir

1. **Fork** o repositório
2. **Clone** sua cópia local
3. **Crie** uma branch para sua feature: `git checkout -b feature/nova-funcionalidade`
4. **Implemente** suas mudanças
5. **Teste** thoroughly sua implementação
6. **Commit** com mensagens descritivas
7. **Push** para sua branch: `git push origin feature/nova-funcionalidade`  
8. **Abra** um Pull Request

### 📋 **Guidelines de Contribuição**

#### ✅ **Boas Práticas**
- Siga os padrões BDI existentes
- Mantenha compatibilidade com Jadex 4.0.250
- Adicione documentação para novos agentes
- Inclua testes quando possível
- Use nomenclatura em português para manter consistência

#### 🧪 **Testing**
- Teste com diferentes configurações de cidade
- Verifique performance com muitos agentes  
- Confirme que novos agentes não quebram existentes
- Teste comportamentos emergentes

#### 📖 **Documentação**
- Atualize README.md se necessário
- Adicione JavaDoc para classes públicas
- Documente novos padrões BDI implementados
- Inclua exemplos de uso

### 🏆 **Reconhecimento**

Contribuidores serão reconhecidos em:
- Seção de Contributors no README
- Histórico de commits do projeto
- Changelog de releases
- Apresentações acadêmicas (quando aplicável)

---

## 📄 Licença

Este projeto é fornecido como **material educacional** para estudo de sistemas multi-agente e arquitetura BDI. 

### ⚖️ Termos de Uso
- ✅ **Uso Educacional** - Permitido para aprendizado e pesquisa
- ✅ **Modificação** - Permitido adaptar e estender o código
- ✅ **Distribuição** - Permitido compartilhar com fins acadêmicos
- ✅ **Contribuição** - Encorajado contribuir melhorias de volta

### 🚫 Restrições
- ❌ **Uso Comercial** - Não permitido sem autorização expressa
- ❌ **Redistribuição Comercial** - Não vender ou licenciar comercialmente
- ❌ **Remoção de Créditos** - Manter atribuições originais

## 🙏 Agradecimentos

### 🏆 **Principais Contribuidores**
- **Jadex Team** - Framework BDI excepcional que torna este projeto possível
- **Comunidade BDI** - Pesquisadores e desenvolvedores que avançam a área
- **Comunidade Open Source** - Por compartilhar conhecimento e ferramentas

### 📚 **Inspirações Acadêmicas**
- **CleanerWorld Example** - Padrões BDI fundamentais do Jadex
- **SUMO Traffic Simulator** - Inspiração para simulação de tráfego
- **NetLogo Models** - Modelos de comportamento emergente
- **AgentSpeak Research** - Fundamentos teóricos de BDI

### 🔧 **Ferramentas e Tecnologias**
- **Oracle/OpenJDK** - Plataforma Java robusta
- **Gradle** - Sistema de build poderoso e flexível  
- **SLF4J** - Logging estruturado e configurável
- **Git & GitHub** - Controle de versão e colaboração

### 🌟 **Comunidade Científica**
- **AAMAS Community** - Conferência líder em sistemas multi-agente
- **IFAAMAS** - Fundação internacional para pesquisa em agentes autônomos
- **IEEE Intelligent Systems** - Publicações de referência
- **ACM Computing Surveys** - Revisões abrangentes da área

## 📞 Contato e Suporte

### 💬 **Para Dúvidas Técnicas**
- **Documentação:** Consulte primeiro os arquivos em `/docs`
- **Código:** Veja exemplos comentados nos agentes implementados
- **Issues:** Use o sistema de issues do GitHub para problemas específicos
- **Discussions:** Use GitHub Discussions para questões conceituais

### 🎓 **Para Fins Acadêmicos**
- **Citação:** Se usar em pesquisa, por favor cite este projeto
- **Apresentações:** Permitido usar em aulas e seminários
- **Extensões:** Encorajado usar como base para trabalhos acadêmicos
- **Colaboração:** Aberto a parcerias de pesquisa

### 🏢 **Para Uso Institucional**
- **Cursos:** Permitido usar em disciplinas de IA/Sistemas Multi-Agente
- **Workshops:** Bem-vindo como material de treinamento
- **Demonstrações:** Adequado para feiras de ciência e tecnologia
- **Benchmarking:** Pode servir como baseline para comparações

### 📧 **Contatos Diretos**
- **GitHub Issues:** Para bugs e melhorias
- **GitHub Discussions:** Para discussões conceituais
- **Pull Requests:** Para contribuições de código
- **Documentation:** Para melhorias na documentação

---

## 🎯 Objetivos de Aprendizado

### 🧠 **Conceitos de IA Aplicados**
- [x] **Agentes Autônomos** - Entidades que agem independentemente
- [x] **Arquitetura BDI** - Beliefs, Desires, Intentions
- [x] **Sistemas Multi-Agente** - Coordenação entre múltiplos agentes
- [x] **Comportamentos Emergentes** - Padrões que surgem da interação
- [x] **Tomada de Decisão Distribuída** - Decisões sem controle central
- [x] **Percepção e Ação** - Ciclo sensoriamento-decisão-ação

### 🏙️ **Modelagem de Sistemas Urbanos**
- [x] **Simulação de Tráfego** - Dinâmicas de veículos e pedestres
- [x] **Infraestrutura Urbana** - Ruas, semáforos, cruzamentos
- [x] **Regras de Trânsito** - Implementação de leis e normas
- [x] **Otimização de Fluxo** - Melhorar eficiência do tráfego
- [x] **Análise de Densidade** - Compreender padrões de ocupação
- [x] **Planejamento Urbano** - Impacto de mudanças na infraestrutura

### 💻 **Habilidades Técnicas Desenvolvidas**
- [x] **Programação Java** - Orientação a objetos avançada
- [x] **Framework Jadex** - Desenvolvimento BDI profissional
- [x] **Gradle Build System** - Gestão de projetos e dependências
- [x] **Logging e Debug** - Monitoramento e troubleshooting
- [x] **Documentação Técnica** - README e documentação de código
- [x] **Controle de Versão** - Git e GitHub para colaboração

---

**Desenvolvido com 🏙️ para demonstrar o poder da arquitetura BDI em simulações urbanas inteligentes**

> *"A inteligência não está em prever o futuro, mas em construir sistemas que se adaptem a qualquer futuro."*  
> — Inspirado nos princípios de sistemas adaptativos complexos
