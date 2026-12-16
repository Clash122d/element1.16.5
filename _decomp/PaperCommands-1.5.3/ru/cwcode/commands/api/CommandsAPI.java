// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.api;

import ru.cwcode.cwutils.config.SimpleConfig;
import ru.cwcode.cwutils.l10n.L10n;

public class CommandsAPI
{
    public static L10n l10n;
    static Platform registeredPlatform;
    static SimpleConfig config;
    
    public static Platform getPlatform() {
        return CommandsAPI.registeredPlatform;
    }
    
    public static void setConfig(final SimpleConfig config) {
        CommandsAPI.config = config;
    }
    
    public static SimpleConfig getConfig() {
        return CommandsAPI.config;
    }
    
    public static void setL10n(final L10n l10n) {
        CommandsAPI.l10n = l10n;
    }
    
    public static void setPlatform(final Platform platform) {
        if (CommandsAPI.registeredPlatform == null) {
            CommandsAPI.registeredPlatform = platform;
        }
    }
}
