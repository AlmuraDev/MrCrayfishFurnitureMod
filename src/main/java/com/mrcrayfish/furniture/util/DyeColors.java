package com.mrcrayfish.furniture.util;

import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.material.MapColor;

/**
 * The map and sign text colours each dye had before 26.4 moved colours out of {@link DyeColor}.
 */
public final class DyeColors
{
    private static final MapColor[] MAP_COLORS = {
            MapColor.SNOW, MapColor.COLOR_ORANGE, MapColor.COLOR_MAGENTA, MapColor.COLOR_LIGHT_BLUE,
            MapColor.COLOR_YELLOW, MapColor.COLOR_LIGHT_GREEN, MapColor.COLOR_PINK, MapColor.COLOR_GRAY,
            MapColor.COLOR_LIGHT_GRAY, MapColor.COLOR_CYAN, MapColor.COLOR_PURPLE, MapColor.COLOR_BLUE,
            MapColor.COLOR_BROWN, MapColor.COLOR_GREEN, MapColor.COLOR_RED, MapColor.COLOR_BLACK
    };
    private static final int[] TEXT_COLORS = {
            0xFFFFFF, 0xFF681F, 0xFF00FF, 0x9AC0CD, 0xFFFF00, 0xBFFF00, 0xFF69B4, 0x808080,
            0xD3D3D3, 0x00FFFF, 0xA020F0, 0x0000FF, 0x8B4513, 0x00FF00, 0xFF0000, 0x000000
    };

    private DyeColors() {}

    public static MapColor mapColor(DyeColor color)
    {
        return MAP_COLORS[color.getId()];
    }

    public static int textColor(DyeColor color)
    {
        return TEXT_COLORS[color.getId()];
    }
}
