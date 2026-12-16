// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.util.function.Consumer;
import java.util.HashSet;
import java.util.Set;

public final class Vulcan_Qf
{
    private final Set Vulcan_M;
    private Object Vulcan_A;
    
    public Vulcan_Qf(final Object vulcan_A) {
        this.Vulcan_M = new HashSet();
        this.Vulcan_A = vulcan_A;
    }
    
    public Object Vulcan_L(final Object[] array) {
        return this.Vulcan_A;
    }
    
    public void Vulcan_L(final Object[] array) {
        final Object vulcan_A = array[0];
        final Object vulcan_A2 = this.Vulcan_A;
        this.Vulcan_A = vulcan_A;
        this.Vulcan_M.forEach(Vulcan_Qf::lambda$set$0);
    }
    
    public Vulcan__T Vulcan_L(final Object[] array) {
        final Vulcan__T vulcan__T = (Vulcan__T)array[0];
        this.Vulcan_M.add(vulcan__T);
        return vulcan__T;
    }
    
    public void Vulcan_J(final Object[] array) {
        this.Vulcan_M.remove(array[0]);
    }
    
    private static void lambda$set$0(final Object o, final Object o2, final Vulcan__T vulcan__T) {
        vulcan__T.Vulcan_e(new Object[] { o, o2 });
    }
}
