// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.color;

import net.kyori.adventure.util.HSVLike;
import net.kyori.adventure.text.format.TextColor;

public class ColoredScheme implements ColorGenerationStrategy
{
    private final TextColor main;
    private final TextColor argument;
    private final TextColor optional;
    private final TextColor subcommand;
    private final TextColor written;
    private final TextColor permissions;
    private final TextColor accent;
    private final TextColor argumentWithNoPermissions;
    private final TextColor optionalWithNoPermissions;
    private final TextColor subcommandWithNoPermissions;
    private final TextColor writtenWithNoPermissions;
    private final TextColor permissionsWithNoPermissions;
    private final TextColor accentWithNoPermissions;
    
    public ColoredScheme(final TextColor baseColor, final TextColor baseNoPermissionColor) {
        this.main = this.generateColor(baseColor, DefaultColorGenerationStrategy.main);
        this.argument = this.generateColor(baseColor, DefaultColorGenerationStrategy.argument);
        this.optional = this.generateColor(baseColor, DefaultColorGenerationStrategy.optional);
        this.subcommand = this.generateColor(baseColor, DefaultColorGenerationStrategy.subcommand);
        this.written = this.generateColor(baseColor, DefaultColorGenerationStrategy.written);
        this.permissions = this.generateColor(baseColor, DefaultColorGenerationStrategy.permissions);
        this.accent = this.generateColor(baseColor, DefaultColorGenerationStrategy.accent);
        this.argumentWithNoPermissions = this.generateColor(baseNoPermissionColor, DefaultColorGenerationStrategy.argumentWithNoPermissions);
        this.optionalWithNoPermissions = this.generateColor(baseNoPermissionColor, DefaultColorGenerationStrategy.optionalWithNoPermissions);
        this.subcommandWithNoPermissions = this.generateColor(baseNoPermissionColor, DefaultColorGenerationStrategy.subcommandWithNoPermissions);
        this.writtenWithNoPermissions = this.generateColor(baseNoPermissionColor, DefaultColorGenerationStrategy.writtenWithNoPermissions);
        this.permissionsWithNoPermissions = this.generateColor(baseNoPermissionColor, DefaultColorGenerationStrategy.permissionsWithNoPermissions);
        this.accentWithNoPermissions = this.generateColor(baseNoPermissionColor, DefaultColorGenerationStrategy.accentWithNoPermissions);
    }
    
    public ColoredScheme(final TextColor baseColor) {
        this(baseColor, baseColor);
    }
    
    private TextColor generateColor(final TextColor h, final TextColor sv) {
        final HSVLike hsvH = h.asHSV();
        final HSVLike hsvSV = sv.asHSV();
        final HSVLike combined = HSVLike.of(hsvH.h(), hsvSV.s(), hsvSV.v());
        return TextColor.color(combined);
    }
    
    @Override
    public TextColor main() {
        return this.main;
    }
    
    @Override
    public TextColor argument(final boolean canPerformedBy) {
        return canPerformedBy ? this.argument : this.argumentWithNoPermissions;
    }
    
    @Override
    public TextColor optional(final boolean canPerformedBy) {
        return canPerformedBy ? this.optional : this.optionalWithNoPermissions;
    }
    
    @Override
    public TextColor subcommand(final boolean canPerformedBy) {
        return canPerformedBy ? this.subcommand : this.subcommandWithNoPermissions;
    }
    
    @Override
    public TextColor written(final boolean canPerformedBy) {
        return canPerformedBy ? this.written : this.writtenWithNoPermissions;
    }
    
    @Override
    public TextColor permissions(final boolean canPerformedBy) {
        return canPerformedBy ? this.permissions : this.permissionsWithNoPermissions;
    }
    
    @Override
    public TextColor accent(final boolean canPerformedBy) {
        return canPerformedBy ? this.accent : this.accentWithNoPermissions;
    }
}
