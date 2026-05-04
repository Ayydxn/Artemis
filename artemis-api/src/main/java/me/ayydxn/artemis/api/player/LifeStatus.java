package me.ayydxn.artemis.api.player;

/**
 * The current life status of an {@link ArtemisPlayer} within a game.
 *
 * @author Ayydxn
 */
public enum LifeStatus
{
    /**
     * The player is currently alive.
     */
    ALIVE,

    /**
     * The player is currently dead.
     */
    DEAD,

    /**
     * The player is currently spectating the ongoing match.
     */
    SPECTATING
}
