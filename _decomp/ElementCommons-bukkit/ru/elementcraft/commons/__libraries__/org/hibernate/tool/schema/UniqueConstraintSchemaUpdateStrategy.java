// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public enum UniqueConstraintSchemaUpdateStrategy
{
    DROP_RECREATE_QUIETLY, 
    RECREATE_QUIETLY, 
    SKIP;
    
    private static final Logger log;
    
    public static UniqueConstraintSchemaUpdateStrategy byName(final String name) {
        return valueOf(name.toUpperCase(Locale.ROOT));
    }
    
    public static UniqueConstraintSchemaUpdateStrategy interpret(final Object setting) {
        UniqueConstraintSchemaUpdateStrategy.log.tracef("Interpreting UniqueConstraintSchemaUpdateStrategy from setting : %s", setting);
        if (setting == null) {
            return UniqueConstraintSchemaUpdateStrategy.DROP_RECREATE_QUIETLY;
        }
        if (setting instanceof UniqueConstraintSchemaUpdateStrategy) {
            return (UniqueConstraintSchemaUpdateStrategy)setting;
        }
        try {
            final UniqueConstraintSchemaUpdateStrategy byName = byName(setting.toString());
            if (byName != null) {
                return byName;
            }
        }
        catch (final Exception ex) {}
        UniqueConstraintSchemaUpdateStrategy.log.debugf("Unable to interpret given setting [%s] as UniqueConstraintSchemaUpdateStrategy", setting);
        return UniqueConstraintSchemaUpdateStrategy.DROP_RECREATE_QUIETLY;
    }
    
    static {
        log = Logger.getLogger(UniqueConstraintSchemaUpdateStrategy.class);
    }
}
