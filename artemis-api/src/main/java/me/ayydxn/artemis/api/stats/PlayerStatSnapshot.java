package me.ayydxn.artemis.api.stats;

import java.util.UUID;

/**
 * An immutable snapshot of a player's historical stats across all completed games.
 *
 * @param playerID The UUID of the tracked player
 * @param playerName The player's display name
 * @param gamesPlayed The total number of games the player has played
 * @param wins The number of games the player has won
 * @param losses The number of games the player has lost
 * @param kills The number of kills the player has gotten
 * @param deaths The number of times the player has died
 * @param totalTimePlayedMillis The total amount of the time the player has spent playing in milliseconds
 * @param totalTimeAsHunterMillis The total amount of the time the player has spent playing as a hunter in milliseconds
 * @param totalTimeAsSurvivorMillis The total amount of the time the player has spent playing as a survivor in milliseconds
 *
 * @author Ayydxn
 */
public record PlayerStatSnapshot(UUID playerID, String playerName, int gamesPlayed, int wins, int losses, int kills, int deaths, long totalTimePlayedMillis,
                                 long totalTimeAsHunterMillis, long totalTimeAsSurvivorMillis)
{
}
