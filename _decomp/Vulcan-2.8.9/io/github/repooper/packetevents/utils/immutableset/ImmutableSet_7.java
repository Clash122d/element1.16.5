// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.immutableset;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.Arrays;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.util.com.google.common.collect.ImmutableSet$Builder;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.util.List;
import net.minecraft.util.com.google.common.collect.ImmutableSet;

class ImmutableSet_7 extends ImmutableSetAbstract
{
    private ImmutableSet immutableSet;
    private static final long a;
    
    public ImmutableSet_7() {
        this.immutableSet = ImmutableSet.builder().build();
    }
    
    public ImmutableSet_7(final List list) {
        this.immutableSet = ImmutableSet.builder().addAll((Iterable)list).build();
    }
    
    @SafeVarargs
    public ImmutableSet_7(final Object[] array) {
        final long n = ImmutableSet_7.a ^ 0x496D9BCDF0D3L;
        final ImmutableSet$Builder builder = ImmutableSet.builder();
        final boolean vulcan_A = ImmutableSetCustom.Vulcan_A();
        final int length = array.length;
        final boolean b = vulcan_A;
        int i = 0;
        while (true) {
            while (i < length) {
                final Object o = array[i];
                boolean b3 = false;
                Label_0111: {
                    Label_0102: {
                        Label_0084: {
                            try {
                                builder.add(o);
                                ++i;
                                if (b) {
                                    break Label_0084;
                                }
                                if (!b) {
                                    continue;
                                }
                            }
                            catch (final RuntimeException ex) {
                                throw a(ex);
                            }
                            break;
                            try {
                                if (AbstractCheck.Vulcan_K() == 0) {
                                    return;
                                }
                                final boolean b2 = b;
                                if (b2) {
                                    break Label_0102;
                                }
                                break Label_0102;
                            }
                            catch (final RuntimeException ex2) {
                                throw a(ex2);
                            }
                        }
                        try {
                            final boolean b2 = b;
                            if (b2) {
                                b3 = false;
                                break Label_0111;
                            }
                        }
                        catch (final RuntimeException ex3) {
                            throw a(ex3);
                        }
                    }
                    b3 = true;
                }
                ImmutableSetCustom.Vulcan_A(b3);
                return;
            }
            this.immutableSet = builder.build();
            continue;
        }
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
        a = Vulcan_a.a(-8612035332711884288L, 8932113532884952971L, MethodHandles.lookup().lookupClass()).a(15463425724470L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
