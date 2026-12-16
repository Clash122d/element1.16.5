// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.chat.placeholder;

import org.by1337.blib.chat.Placeholderable;

public class BiPlaceholder implements Placeholderable
{
    private final Placeholderable first;
    private final Placeholderable second;
    
    public BiPlaceholder(final Placeholderable first, final Placeholderable second) {
        this.first = first;
        this.second = second;
    }
    
    @Override
    public String replace(final String string) {
        return this.first.replace(this.second.replace(string));
    }
}
