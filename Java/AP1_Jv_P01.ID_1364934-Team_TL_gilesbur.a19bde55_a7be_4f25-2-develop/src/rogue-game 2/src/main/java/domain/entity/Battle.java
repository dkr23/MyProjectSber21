package domain.entity;

import domain.datalayer.GameSessionState;

    public class Battle {
        private Player player;
        private Enemy enemy;
        private boolean battleEnded;
        private GameSessionState sessionState;

        public Battle(Player player, Enemy enemy, GameSessionState sessionState) {
            this.player = player;
            this.enemy = enemy;
            this.sessionState = sessionState;
            this.battleEnded = false;
            this.enemy.startCombat();

            resolveBattle();
        }

        public Battle(Player player, Enemy enemy) {
            this.player = player;
            this.enemy = enemy;
            this.battleEnded = false;
            this.enemy.startCombat();


            resolveBattle();
        }

        private void resolveBattle() {
            // Игрок атакует первым
            if (player.attack(enemy)) {
                if (sessionState != null) {
                    sessionState.incrementAttacksMade();
                }
                if (!enemy.isAlive()) {
                    if (sessionState != null) {
                        sessionState.incrementEnemiesDefeated();
                    }
                    battleEnded = true;
                    return;
                }
            }

            // Враг атакует в ответ
            if (enemy.attack(player)) {
                if (sessionState != null) {
                    sessionState.incrementAttacksReceived();
                }
                if (!player.isAlive()) {
                    battleEnded = true;
                    return;
                }
            }

            battleEnded = true;
        }

        public boolean isBattleEnded() {
            return battleEnded;
        }

        public boolean isPlayerVictory() {
            return !enemy.isAlive();
        }

        public boolean isEnemyVictory() {
            return !player.isAlive();
        }
    }