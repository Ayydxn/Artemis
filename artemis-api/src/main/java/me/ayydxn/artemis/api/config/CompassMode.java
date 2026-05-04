package me.ayydxn.artemis.api.config;

/**
 * Controls how hunter compasses track survivors across dimensions.
 *
 * @author Ayydxn
 */
public enum CompassMode
{
    /**
     * Tracks within current dimension only. Shows last known position if target is in another dimension.
     */
    DIMENSION_AWARE,

    /**
     * Always tracks regardless of dimension. Shows a dimension indicator on the compass item.
     */
    CROSS_DIMENSION
}
