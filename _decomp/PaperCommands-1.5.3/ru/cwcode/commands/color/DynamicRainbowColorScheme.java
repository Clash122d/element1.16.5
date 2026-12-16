// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.color;

import net.kyori.adventure.util.HSVLike;
import net.kyori.adventure.text.format.TextColor;

public class DynamicRainbowColorScheme implements ColorGenerationStrategy
{
    private static final TextColor main;
    private static final TextColor argument;
    private static final TextColor optional;
    private static final TextColor subcommand;
    private static final TextColor written;
    private static final TextColor permissions;
    private static final TextColor accent;
    private static final TextColor argumentWithNoPermissions;
    private static final TextColor optionalWithNoPermissions;
    private static final TextColor subcommandWithNoPermissions;
    private static final TextColor writtenWithNoPermissions;
    private static final TextColor permissionsWithNoPermissions;
    private static final TextColor accentWithNoPermissions;
    public static DynamicRainbowColorScheme INSTANCE;
    
    @Override
    public TextColor main() {
        return this.wrap(DynamicRainbowColorScheme.main);
    }
    
    @Override
    public TextColor argument(final boolean canPerformedBy) {
        return this.wrap(canPerformedBy ? DynamicRainbowColorScheme.argument : DynamicRainbowColorScheme.argumentWithNoPermissions);
    }
    
    @Override
    public TextColor optional(final boolean canPerformedBy) {
        return this.wrap(canPerformedBy ? DynamicRainbowColorScheme.optional : DynamicRainbowColorScheme.optionalWithNoPermissions);
    }
    
    @Override
    public TextColor subcommand(final boolean canPerformedBy) {
        return this.wrap(canPerformedBy ? DynamicRainbowColorScheme.subcommand : DynamicRainbowColorScheme.subcommandWithNoPermissions);
    }
    
    @Override
    public TextColor written(final boolean canPerformedBy) {
        return this.wrap(canPerformedBy ? DynamicRainbowColorScheme.written : DynamicRainbowColorScheme.writtenWithNoPermissions);
    }
    
    @Override
    public TextColor permissions(final boolean canPerformedBy) {
        return this.wrap(canPerformedBy ? DynamicRainbowColorScheme.permissions : DynamicRainbowColorScheme.permissionsWithNoPermissions);
    }
    
    @Override
    public TextColor accent(final boolean canPerformedBy) {
        return this.wrap(canPerformedBy ? DynamicRainbowColorScheme.accent : DynamicRainbowColorScheme.accentWithNoPermissions);
    }
    
    public TextColor wrap(final TextColor color) {
        final HSVLike hsvLike = color.asHSV();
        final long time = System.nanoTime() % 3600000L;
        final float h = time / 3600000.0f;
        final float sOffset = (h > 0.6 && h < 0.8) ? -0.3f : 0.0f;
        final HSVLike of = HSVLike.of(h, hsvLike.s() + sOffset, Math.min(1.0f, hsvLike.v() - sOffset));
        return TextColor.color(of);
    }
    
    static {
        main = TextColor.fromHexString("#00a6f0");
        argument = TextColor.fromHexString("#00baff");
        optional = TextColor.fromHexString("#02d7ff");
        subcommand = TextColor.fromHexString("#0098dc");
        written = TextColor.fromHexString("#007ab5");
        permissions = TextColor.fromHexString("#055080");
        accent = TextColor.fromHexString("#8adaff");
        argumentWithNoPermissions = TextColor.fromHexString("#FF2C00");
        optionalWithNoPermissions = TextColor.fromHexString("#FF1800");
        subcommandWithNoPermissions = TextColor.fromHexString("#FF2C00");
        writtenWithNoPermissions = TextColor.fromHexString("#FF3100");
        permissionsWithNoPermissions = TextColor.fromHexString("#C83000");
        accentWithNoPermissions = TextColor.fromHexString("#FF9C84");
        DynamicRainbowColorScheme.INSTANCE = new DynamicRainbowColorScheme();
    }
}
