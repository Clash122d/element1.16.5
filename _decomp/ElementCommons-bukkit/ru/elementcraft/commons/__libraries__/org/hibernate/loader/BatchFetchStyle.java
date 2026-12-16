// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

@Deprecated(since = "6.0")
public enum BatchFetchStyle
{
    LEGACY, 
    PADDED, 
    DYNAMIC;
    
    private static final Logger log;
    
    public static BatchFetchStyle byName(final String name) {
        return valueOf(name.toUpperCase(Locale.ROOT));
    }
    
    public static BatchFetchStyle interpret(final Object setting) {
        BatchFetchStyle.log.tracef("Interpreting BatchFetchStyle from setting : %s", setting);
        if (setting == null) {
            return BatchFetchStyle.LEGACY;
        }
        if (setting instanceof BatchFetchStyle) {
            return (BatchFetchStyle)setting;
        }
        try {
            final BatchFetchStyle byName = byName(setting.toString());
            if (byName != null) {
                return byName;
            }
        }
        catch (final Exception ex) {}
        BatchFetchStyle.log.debugf("Unable to interpret given setting [%s] as BatchFetchStyle", setting);
        return BatchFetchStyle.LEGACY;
    }
    
    static {
        log = Logger.getLogger(BatchFetchStyle.class);
    }
}
