package me.ayydxn.artemis.api.config;

/**
 * Controls how Artemis manages worlds for each game.
 *
 * @author Ayydxn
 */
public enum WorldMode
{
    /**
     * Plugin generates and deletes a fresh world set per game.
     */
    AUTO,

    /**
     * Plugin uses a pre-configured world set, resetting from a template on each game.
     */
    MANUAL
}
