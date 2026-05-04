package me.ayydxn.artemis.api.world;

import me.ayydxn.artemis.api.config.WorldMode;

/**
 * The set of worlds assigned to a single Artemis game.
 * <p>
 * All three dimensions are always present. However, the worlds that are stored depend on the set {@link WorldMode}:
 * <ul>
 *     <li>{@link WorldMode#AUTO} - Worlds are freshly generated.</li>
 *     <li>{@link WorldMode#MANUAL} - Worlds are assigned from pre-configured world sets.</li>
 * </ul>
 *
 * @author Ayydxn
 */
public interface WorldSet
{
    /**
     * The Overworld world name.
     *
     * @return The name of the Overworld world.
     */
    String getOverworldName();

    /**
     * The Nether world name.
     *
     * @return The name of the Nether world.
     */
    String getNetherName();

    /**
     * The End world name.
     *
     * @return The name of the End world.
     */
    String getEndName();

    /**
     * A unique identifier for this world set, typically the game ID.
     *
     * @return The unique identifier for this world set.
     */
    String getGameID();
}
