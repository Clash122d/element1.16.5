// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.beanmapper;

import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.configme.exception.ConfigMeException;

public class ConfigMeMapperException extends ConfigMeException
{
    private static final long serialVersionUID = 5439842847683269906L;
    
    public ConfigMeMapperException(@NotNull final String message) {
        super(message);
    }
    
    public ConfigMeMapperException(@NotNull final String message, @Nullable final Throwable cause) {
        super(message, cause);
    }
    
    public ConfigMeMapperException(@NotNull final MappingContext mappingContext, @NotNull final String message) {
        super(constructMessage(mappingContext, message));
    }
    
    public ConfigMeMapperException(@NotNull final MappingContext mappingContext, @NotNull final String message, @Nullable final Throwable cause) {
        super(constructMessage(mappingContext, message), cause);
    }
    
    @NotNull
    private static String constructMessage(@NotNull final MappingContext mappingContext, @NotNull final String message) {
        return message + ", for mapping of: [" + mappingContext.createDescription() + "]";
    }
}
