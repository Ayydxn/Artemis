package me.ayydxn.artemis.api.team;

import me.ayydxn.artemis.api.player.ArtemisPlayer;
import me.ayydxn.artemis.api.player.ArtemisTeam;

import java.util.List;
import java.util.Map;

/**
 * Determines how players are assigned to teams at game start.
 * <p>
 * Implement this interface and register it via the API to use a custom strategy.
 *
 * @author Ayydxn
 */
public interface TeamAssignmentStrategy
{
    /**
     * A unique identifier for this strategy (e.g. "balanced", "configured", "manual").
     *
     * @return The unique identifier for this strategy
     */
    String getID();

    /**
     * Assigns the given players to teams.
     *
     * @param players All players joining the game
     * @param availableTeams The team instances to assign players into
     * @return a map of player → assigned team
     */
    Map<ArtemisPlayer, ArtemisTeam> assign(List<ArtemisPlayer> players, List<ArtemisTeam> availableTeams);
}
