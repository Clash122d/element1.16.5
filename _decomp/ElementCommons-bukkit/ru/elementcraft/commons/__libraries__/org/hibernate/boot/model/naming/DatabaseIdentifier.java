// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;

public class DatabaseIdentifier extends Identifier
{
    protected DatabaseIdentifier(final String text) {
        super(text);
    }
    
    public static DatabaseIdentifier toIdentifier(final String text) {
        if (StringHelper.isEmpty(text)) {
            return null;
        }
        if (Identifier.isQuoted(text)) {
            final String unquotedtext = text.substring(1, text.length() - 1);
            return new DatabaseIdentifier(unquotedtext);
        }
        return new DatabaseIdentifier(text);
    }
}
