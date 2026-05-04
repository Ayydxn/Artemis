package me.ayydxn.artemis.api.config;

/**
 * Controls what communication is permitted during a team timeout.
 *
 * @author Ayydxn
 */
public enum TimeoutCommunication
{
    /**
     * Chat and all interaction disabled.
     */
    FULL_BLACKOUT,
    /**
     * Players may communicate with their own team only.
     */
    TEAM_ONLY,
    /**
     * Normal chat is available. Movement and interaction are still frozen.
     */
    ALL_CHAT
}
