// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.immutableset;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.Arrays;
import java.util.Collection;
import java.util.ArrayList;
import com.google.common.collect.ImmutableSet$Builder;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.util.List;
import com.google.common.collect.ImmutableSet;

class ImmutableSet_8 extends ImmutableSetAbstract
{
    private ImmutableSet immutableSet;
    private static final long a;
    
    public ImmutableSet_8() {
        this.immutableSet = ImmutableSet.builder().build();
    }
    
    public ImmutableSet_8(final List list) {
        this.immutableSet = ImmutableSet.builder().addAll((Iterable)list).build();
    }
    
    @SafeVarargs
    public ImmutableSet_8(final Object[] array) {
        final long n = ImmutableSet_8.a ^ 0x53E434DB1AC9L;
        final ImmutableSet$Builder builder = ImmutableSet.builder();
        final boolean vulcan_A = ImmutableSetCustom.Vulcan_A();
        final int length = array.length;
        final boolean b = vulcan_A;
        int i = 0;
        while (i < length) {
            final Object o = array[i];
            try {
                builder.add(o);
                ++i;
                if (b) {
                    return;
                }
                if (!b) {
                    continue;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
            break;
        }
        this.immutableSet = builder.build();
    }
    
    @Override
    public boolean Vulcan_Y(final Object[] array) {
        return this.immutableSet.contains((Object)array[0]);
    }
    
    @Override
    public void Vulcan_V(final Object[] array) {
        this.immutableSet = ImmutableSet.builder().addAll((Iterable)new ArrayList((Collection)this.immutableSet)).add((Object)array[0]).build();
    }
    
    @SafeVarargs
    @Override
    public final void Vulcan_H(final Object[] array) {
        this.immutableSet = ImmutableSet.builder().addAll((Iterable)new ArrayList((Collection)this.immutableSet)).addAll((Iterable)Arrays.asList((Object[])array[0])).build();
    }
    
    static {
        a = Vulcan_a.a(-323395706693815702L, 6082779573627993555L, MethodHandles.lookup().lookupClass()).a(166898760569465L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
