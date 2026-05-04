package me.ayydxn.artemis.api.game;

import me.ayydxn.artemis.api.team.TeamType;

/**
 * Carries the result of a concluded game.
 *
 * @param winningTeam The team which won
 * @param reason      A human-readable message detailing why that team won
 * @author Ayydxn
 */
public record WinResult(TeamType winningTeam, String reason)
{
}
