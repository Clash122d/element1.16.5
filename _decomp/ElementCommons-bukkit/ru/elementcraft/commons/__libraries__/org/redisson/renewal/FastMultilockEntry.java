// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.renewal;

import java.util.Collection;

public class FastMultilockEntry extends LockEntry
{
    private final Collection<String> fields;
    
    public FastMultilockEntry(final Collection<String> fields) {
        this.fields = fields;
    }
    
    public Collection<String> getFields() {
        return this.fields;
    }
}
