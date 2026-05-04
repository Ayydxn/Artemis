package me.ayydxn.artemis.api.player;

import java.util.Locale;
import java.util.UUID;

/**
 * A game-scoped wrapper around a server player carrying all Artemis state.
 * <p>
 * Developers always interact with players through this wrapper.
 *
 * @author Ayydxn
 */
public interface ArtemisPlayer
{
    /**
     * The player's UUID. Always available, even when the player is offline.
     *
     * @return The player's UUID.
     */
    UUID getUniqueId();

    /**
     * The player's current display name.
     *
     * @return The player's display name.
     */
    String getName();

    /**
     * The player's current life status in the game.
     *
     * @return The current life status of the player.
     */
    LifeStatus getLifeStatus();

    /**
     * The team this player belongs to.
     *
     * @return The instance of the team that the player belongs to.
     */
    ArtemisTeam getTeam();

    /**
     * The resolved locale for this player, used for all i18n message delivery.
     * Resolution order: manual override → client locale → server default → en_US.
     *
     * @return The local to use for this player.
     */
    Locale getLocale();

    /**
     * Returns true if the player is currently online and connected to this server.
     *
     * @return If the player is currently online.
     */
    boolean isOnline();
}
