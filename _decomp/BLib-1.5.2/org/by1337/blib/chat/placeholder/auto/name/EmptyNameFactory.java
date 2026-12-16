// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.chat.placeholder.auto.name;

import java.lang.reflect.Field;
import org.by1337.blib.chat.placeholder.auto.PlaceholderNameFactory;

public class EmptyNameFactory implements PlaceholderNameFactory
{
    public static final EmptyNameFactory INSTANCE;
    
    @Override
    public String toName(final Field name) {
        return name.getName();
    }
    
    static {
        INSTANCE = new EmptyNameFactory();
    }
}
