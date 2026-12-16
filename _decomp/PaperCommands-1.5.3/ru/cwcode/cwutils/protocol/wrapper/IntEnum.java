// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.protocol.wrapper;

import java.lang.reflect.Field;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import com.google.common.collect.HashBiMap;
import com.google.common.collect.BiMap;

public class IntEnum
{
    protected BiMap<Integer, String> members;
    
    public IntEnum() {
        this.members = (BiMap<Integer, String>)HashBiMap.create();
        this.registerAll();
    }
    
    public boolean hasMember(final int id) {
        return this.members.containsKey((Object)id);
    }
    
    public Integer valueOf(final String name) {
        return (Integer)this.members.inverse().get((Object)name);
    }
    
    public String getDeclaredName(final Integer id) {
        return (String)this.members.get((Object)id);
    }
    
    public Set<Integer> values() {
        return new HashSet<Integer>(this.members.keySet());
    }
    
    protected void registerAll() {
        try {
            final Field[] fields2;
            final Field[] fields = fields2 = this.getClass().getFields();
            for (final Field entry : fields2) {
                if (entry.getType().equals(Integer.TYPE)) {
                    this.registerMember(entry.getInt(this), entry.getName());
                }
            }
        }
        catch (final IllegalArgumentException | IllegalAccessException var5) {
            var5.printStackTrace();
        }
    }
    
    protected void registerMember(final int id, final String name) {
        this.members.put((Object)id, (Object)name);
    }
}
