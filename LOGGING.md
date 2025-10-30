# 🎨 Sistema de Log Colorido - BloodWar

## Visão Geral

O BloodWar agora possui um sistema de logging colorido em **Português Brasileiro (PT-BR)** que torna a experiência de acompanhar as batalhas muito mais visual e intuitiva!

## 🌈 Características

### Mensagens Coloridas
- **🔵 Time 0**: Mensagens em azul brilhante
- **🔴 Time 1**: Mensagens em vermelho brilhante
- **⚔️ Combates**: Destacados em roxo e cores vibrantes
- **➜ Movimentos**: Setas coloridas mostrando deslocamentos
- **💭 Moral**: Cores que refletem o estado moral das tropas
  - Verde brilhante: Exaltada
  - Verde: Alta
  - Branco: Normal
  - Amarelo: Baixa
  - Vermelho brilhante: Despedaçada

### Eventos Importantes
- 🗡️ **Início de Batalha**: Banner destacado
- ⏱️ **Início de Turno**: Contador de turnos
- ⚔️ **Combates**: Resultado detalhado com forças e baixas
- 💀 **Eliminações**: Notificação clara de tropas eliminadas
- 🏆 **Fim de Batalha**: Resultado final com vencedor

## 🐛 Modo Debug

O sistema possui um **modo de depuração** que pode ser ativado para ver mensagens técnicas detalhadas.

### Como Ativar o Modo Debug

#### Opção 1: Via linha de comando
```bash
./gradlew run --args="--debug"
# ou
./gradlew run --args="-d"
```

#### Opção 2: Via variável de ambiente
```bash
export BLOODWAR_SHOW_DEBUG=true
./gradlew run
```

#### Opção 3: Via propriedade do sistema
```bash
./gradlew run -Dbloodwar.showDebug=true
```

#### Opção 4: Programaticamente
```java
// No código Java
GameLogger.setShowDebug(true);
```

### O que o Modo Debug Mostra?

Quando ativado, você verá mensagens técnicas em ciano, como:
- `[DEBUG] Registered troop: ...`
- `[DEBUG] Processing movements for X troops`
- `[DEBUG] Movement request: ...`
- `[DEBUG] Combat validation checks`
- E muito mais!

## 📊 Exemplos de Saída

### Sem Debug (Modo Normal)
```
╔════════════════════════════════════════╗
║     🗡️  BATALHA INICIADA! ⚔️          ║
╚════════════════════════════════════════╝

⚔️  TroopAgent@1 (Time 0) registrado em (5, 15) com 10 soldados | Moral: Normal

┌─────────────────────────────────────┐
│  ⏱️  TURNO 1 COMEÇA
└─────────────────────────────────────┘

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
  📊 STATUS DO CAMPO DE BATALHA
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
▶ Time 0:
  • TroopAgent@1: 10 tropas @ (5, 15) (Moral: Normal)

➜ TroopAgent@1 moveu-se: (5, 15) → (6, 15)

⚔️  COMBATE: TroopAgent@1 vs TroopAgent@2
  Atacante: 25 (Moral: Normal)
  Defensor: 20 (Moral: Normal)
  ✓ TroopAgent@1 VENCEU!
  ✗ TroopAgent@2 perdeu 2 tropas
  Moral do defensor caiu para: Baixa
```

### Com Debug Ativado
```
[DEBUG] Modo de depuração ativado
[DEBUG] startBattle() called! Current battleActive: false
[DEBUG] Starting battle now!

╔════════════════════════════════════════╗
║     🗡️  BATALHA INICIADA! ⚔️          ║
╚════════════════════════════════════════╝

[DEBUG] Registered troop: TroopAgent@1 (Team 0) at (5, 15) with 10 soldiers, morale: Normal
⚔️  TroopAgent@1 (Time 0) registrado em (5, 15) com 10 soldados | Moral: Normal

[DEBUG] Battle thread started!
[DEBUG] Processing Turn 1
[DEBUG] Processing movements for 6 troops
[DEBUG] TroopAgent@1 movement request: (5, 15) -> (6, 15)
```

## 🎯 Mensagens em PT-BR

Todas as mensagens importantes do jogo estão em Português Brasileiro:

- ✅ **Sucesso**: "VENCEU!", "RESISTIU!", "SOBREVIVEU"
- ❌ **Falha**: "perdeu X tropas", "ELIMINADO", "DESERTOU"
- 📋 **Ordens**: "Atacar", "Avançar", "Defender", "Recuar"
- 💭 **Moral**: "Exaltada", "Alta", "Normal", "Baixa", "Despedaçada"
- 👑 **Comandante**: "Comandante Time X ordenou..."
- 🏆 **Vitória**: "TIME X VENCEU!", "EMPATE"

## 🛠️ Para Desenvolvedores

### Usar o GameLogger no Código

```java
import org.bloodwar.util.GameLogger;

// Mensagens de debug (só aparecem se showDebug = true)
GameLogger.debug("Informação técnica detalhada");

// Eventos de batalha
GameLogger.battleStart();
GameLogger.turnStart(turnNumber);
GameLogger.battleEnd(winningTeam, totalTurns);

// Movimentos
GameLogger.troopMovement(troopName, team, fromPos, toPos);

// Combate
GameLogger.combatStart(attacker, defender);
GameLogger.combatWinAttacker(attacker, defender, casualties, newMorale);

// Moral
GameLogger.moraleChanged(troopName, oldMorale, newMorale);

// E muito mais!
```

### Cores Disponíveis

O GameLogger fornece constantes públicas para cores ANSI:
- `GameLogger.RED`, `GameLogger.GREEN`, `GameLogger.BLUE`, etc.
- `GameLogger.BRIGHT_RED`, `GameLogger.BRIGHT_GREEN`, etc.
- `GameLogger.BOLD`, `GameLogger.UNDERLINE`
- `GameLogger.RESET` (sempre use no final!)

## 📝 Notas

- O sistema de cores funciona melhor em terminais que suportam ANSI colors
- No Windows, pode ser necessário ativar suporte a cores ANSI no terminal
- As mensagens de debug são úteis para desenvolvimento e troubleshooting
- O modo normal (sem debug) oferece uma experiência limpa e focada na ação
