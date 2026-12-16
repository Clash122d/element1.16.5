// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.util.Locale;

public enum ConnectionReleaseMode
{
    AFTER_STATEMENT, 
    BEFORE_TRANSACTION_COMPLETION, 
    AFTER_TRANSACTION, 
    ON_CLOSE;
    
    public static ConnectionReleaseMode parse(final String name) {
        return valueOf(name.toUpperCase(Locale.ROOT));
    }
    
    public static ConnectionReleaseMode interpret(final Object setting) {
        if (setting == null) {
            return null;
        }
        if (setting instanceof ConnectionReleaseMode) {
            return (ConnectionReleaseMode)setting;
        }
        final String value = setting.toString();
        if (StringHelper.isEmpty(value)) {
            return null;
        }
        if (value.equalsIgnoreCase("auto")) {
            return null;
        }
        return parse(value);
    }
}
