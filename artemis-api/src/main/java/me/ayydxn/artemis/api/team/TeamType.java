package me.ayydxn.artemis.api.team;

import me.ayydxn.artemis.api.player.ArtemisTeam;

/**
 * Identifies the built-in team types that are shipped with Artemis.
 * <p>
 * Custom teams implemented via {@link ArtemisTeam} use their own identifiers.
 *
 * @author Ayydxn
 */
public enum TeamType
{
    /**
     * The hunters team.
     */
    HUNTER,

    /**
     * The survivors team.
     */
    SURVIVOR
}
