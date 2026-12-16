// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.holograms.objects;

import lombok.Generated;
import lombok.NonNull;
import java.util.Collection;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import eu.decentsoftware.holograms.api.holograms.enums.EnumFlag;
import java.util.Set;

public abstract class FlagHolder
{
    protected final Set<EnumFlag> flags;
    
    public FlagHolder() {
        this.flags = Collections.synchronizedSet(new HashSet<EnumFlag>());
    }
    
    public void addFlags(final EnumFlag... flags) {
        if (flags == null) {
            throw new NullPointerException("flags is marked non-null but is null");
        }
        this.flags.addAll(Arrays.asList(flags));
    }
    
    public void removeFlags(final EnumFlag... flags) {
        if (flags == null) {
            throw new NullPointerException("flags is marked non-null but is null");
        }
        for (final EnumFlag flag : flags) {
            this.flags.remove(flag);
        }
    }
    
    public boolean hasFlag(@NonNull final EnumFlag flag) {
        if (flag == null) {
            throw new NullPointerException("flag is marked non-null but is null");
        }
        return this.flags.contains(flag);
    }
    
    @Generated
    public Set<EnumFlag> getFlags() {
        return this.flags;
    }
}
