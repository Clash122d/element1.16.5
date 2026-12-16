// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.color;

import ru.cwcode.commands.api.CommandsAPI;
import net.kyori.adventure.text.format.TextColor;

public class DefaultColorGenerationStrategy implements ColorGenerationStrategy
{
    static final TextColor main;
    static final TextColor argument;
    static final TextColor optional;
    static final TextColor subcommand;
    static final TextColor written;
    static final TextColor permissions;
    static final TextColor accent;
    static final TextColor argumentWithNoPermissions;
    static final TextColor optionalWithNoPermissions;
    static final TextColor subcommandWithNoPermissions;
    static final TextColor writtenWithNoPermissions;
    static final TextColor permissionsWithNoPermissions;
    static final TextColor accentWithNoPermissions;
    public static DefaultColorGenerationStrategy INSTANCE;
    
    @Override
    public TextColor main() {
        return DefaultColorGenerationStrategy.main;
    }
    
    @Override
    public TextColor argument(final boolean canPerformedBy) {
        return canPerformedBy ? DefaultColorGenerationStrategy.argument : DefaultColorGenerationStrategy.argumentWithNoPermissions;
    }
    
    @Override
    public TextColor optional(final boolean canPerformedBy) {
        return canPerformedBy ? DefaultColorGenerationStrategy.optional : DefaultColorGenerationStrategy.optionalWithNoPermissions;
    }
    
    @Override
    public TextColor subcommand(final boolean canPerformedBy) {
        return canPerformedBy ? DefaultColorGenerationStrategy.subcommand : DefaultColorGenerationStrategy.subcommandWithNoPermissions;
    }
    
    @Override
    public TextColor written(final boolean canPerformedBy) {
        return canPerformedBy ? DefaultColorGenerationStrategy.written : DefaultColorGenerationStrategy.writtenWithNoPermissions;
    }
    
    @Override
    public TextColor permissions(final boolean canPerformedBy) {
        return canPerformedBy ? DefaultColorGenerationStrategy.permissions : DefaultColorGenerationStrategy.permissionsWithNoPermissions;
    }
    
    @Override
    public TextColor accent(final boolean canPerformedBy) {
        return canPerformedBy ? DefaultColorGenerationStrategy.accent : DefaultColorGenerationStrategy.accentWithNoPermissions;
    }
    
    static {
        main = TextColor.fromHexString(CommandsAPI.getConfig().get("color.default.main"));
        argument = TextColor.fromHexString(CommandsAPI.getConfig().get("color.default.argument"));
        optional = TextColor.fromHexString(CommandsAPI.getConfig().get("color.default.optional"));
        subcommand = TextColor.fromHexString(CommandsAPI.getConfig().get("color.default.subcommand"));
        written = TextColor.fromHexString(CommandsAPI.getConfig().get("color.default.written"));
        permissions = TextColor.fromHexString(CommandsAPI.getConfig().get("color.default.permissions"));
        accent = TextColor.fromHexString(CommandsAPI.getConfig().get("color.default.accent"));
        argumentWithNoPermissions = TextColor.fromHexString(CommandsAPI.getConfig().get("color.default.argumentWithNoPermissions"));
        optionalWithNoPermissions = TextColor.fromHexString(CommandsAPI.getConfig().get("color.default.optionalWithNoPermissions"));
        subcommandWithNoPermissions = TextColor.fromHexString(CommandsAPI.getConfig().get("color.default.subcommandWithNoPermissions"));
        writtenWithNoPermissions = TextColor.fromHexString(CommandsAPI.getConfig().get("color.default.writtenWithNoPermissions"));
        permissionsWithNoPermissions = TextColor.fromHexString(CommandsAPI.getConfig().get("color.default.permissionsWithNoPermissions"));
        accentWithNoPermissions = TextColor.fromHexString(CommandsAPI.getConfig().get("color.default.accentWithNoPermissions"));
        DefaultColorGenerationStrategy.INSTANCE = new DefaultColorGenerationStrategy();
    }
}
