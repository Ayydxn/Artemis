package me.ayydxn.artemis.api;

import me.ayydxn.artemis.api.game.GameState;
import me.ayydxn.artemis.api.game.WinResult;
import me.ayydxn.artemis.api.team.TeamType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class GameStateTest
{
    @Test
    void gameStateHasExpectedValues()
    {
        assertNotNull(GameState.valueOf("WAITING"));
        assertNotNull(GameState.valueOf("STARTING"));
        assertNotNull(GameState.valueOf("ACTIVE"));
        assertNotNull(GameState.valueOf("TIMEOUT"));
        assertNotNull(GameState.valueOf("ENDED"));
        assertNotNull(GameState.valueOf("RESETTING"));
        assertEquals(6, GameState.values().length);
    }

    @Test
    void winResultCarriesTeamTypeAndReason()
    {
        WinResult winResult = new WinResult(TeamType.SURVIVOR, "Ender Dragon Slain");

        assertEquals(TeamType.SURVIVOR, winResult.winningTeam());
        assertEquals("Ender Dragon Slain", winResult.reason());
    }

    @Test
    void winResultEquality()
    {
        WinResult a = new WinResult(TeamType.HUNTER, "All Survivors Dead");
        WinResult b = new WinResult(TeamType.HUNTER, "All Survivors Dead");

        assertEquals(a, b);
    }
}
