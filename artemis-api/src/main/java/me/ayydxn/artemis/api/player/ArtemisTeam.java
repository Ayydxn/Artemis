package me.ayydxn.artemis.api.player;

import java.util.Set;
import java.util.UUID;

/**
 * Represents a team in an Artemis game.
 * <p>
 * Implement this interface to define custom team types.
 *
 * @author Ayydxn
 */
public interface ArtemisTeam
{
    /**
     * A unique identifier for this team type (e.g. "hunter", "survivor", "custom_role").
     *
     * @return The unique identifier for this team type.
     */
    String getID();

    /**
     * All players currently on this team, including dead and spectating members.
     *
     * @return A {@link Set} of all members on this team.
     */
    Set<ArtemisPlayer> getMembers();

    /**
     * All members of this team who are currently {@link LifeStatus#ALIVE alive}.
     *
     * @return A {@link Set} of all members on this team who are currently alive.
     */
    Set<ArtemisPlayer> getLivingMembers();

    /**
     * Returns true if the given player UUID belongs to this team.
     *
     * @param playerID The UUID of the player to check
     *
     * @return If the player belongs to this team.
     */
    boolean isMember(UUID playerID);
}
