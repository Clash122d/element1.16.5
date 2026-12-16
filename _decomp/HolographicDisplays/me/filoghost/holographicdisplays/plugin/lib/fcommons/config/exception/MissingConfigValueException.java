// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigPath;

public class MissingConfigValueException extends ConfigValueException
{
    public MissingConfigValueException(final ConfigPath configPath, final String message) {
        super(configPath, message);
    }
}
