// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.exception;

import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.shadow.jbannotations.NotNull;

public class ConfigMeException extends RuntimeException
{
    private static final long serialVersionUID = -865062331853823084L;
    
    public ConfigMeException(@NotNull final String message) {
        super(message);
    }
    
    public ConfigMeException(@NotNull final String message, @Nullable final Throwable cause) {
        super(message, cause);
    }
}
