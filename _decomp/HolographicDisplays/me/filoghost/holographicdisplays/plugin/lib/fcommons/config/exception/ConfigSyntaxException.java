// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception;

import org.yaml.snakeyaml.error.MarkedYAMLException;
import org.yaml.snakeyaml.error.YAMLException;

public class ConfigSyntaxException extends ConfigLoadException
{
    private final String syntaxErrorDetails;
    
    public ConfigSyntaxException(final String message, final YAMLException cause) {
        super(message, (Throwable)cause);
        this.syntaxErrorDetails = ((cause instanceof MarkedYAMLException) ? cause.toString() : "<could not find syntax error details>");
    }
    
    public ConfigSyntaxException(final String message, final String syntaxErrorDetails) {
        super(message);
        this.syntaxErrorDetails = syntaxErrorDetails;
    }
    
    public String getSyntaxErrorDetails() {
        return this.syntaxErrorDetails;
    }
}
