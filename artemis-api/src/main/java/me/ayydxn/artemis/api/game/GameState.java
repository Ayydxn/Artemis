package me.ayydxn.artemis.api.game;

/**
 * Represents the current lifecycle state of a game.
 * <p>
 * Transitions are between game states are strictly ordered. No game state may be skipped.
 *
 * @author Ayydxn
 */
public enum GameState
{
    /**
     * Accepting players, teams being assigned, configuration being set.
     */
    WAITING,

    /**
     * Countdown running, world being prepared, players being teleported.
     */
    STARTING,

    /**
     * Game is live.
     */
    ACTIVE,

    /**
     * Game is paused due to a team timeout. Returns to ACTIVE when done.
     */
    TIMEOUT,

    /**
     * A win condition was met. Results are being displayed.
     */
    ENDED,

    /**
     * World and player state are being cleaned up. Stats are being committed.
     */
    RESETTING
}
