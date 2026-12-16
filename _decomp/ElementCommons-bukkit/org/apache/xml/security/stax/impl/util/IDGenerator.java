// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.util;

import java.util.UUID;

public class IDGenerator
{
    public static String generateID(final String prefix) {
        final String id = UUID.randomUUID().toString();
        if (prefix != null) {
            return prefix + id;
        }
        return "G" + id;
    }
}
