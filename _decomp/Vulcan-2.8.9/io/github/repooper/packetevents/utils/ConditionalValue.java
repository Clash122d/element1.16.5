// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.util.function.Supplier;
import java.util.function.Function;
import java.util.Optional;

public class ConditionalValue
{
    private final Optional left;
    private final Optional right;
    private static final long a;
    
    private ConditionalValue(final Optional left, final Optional right) {
        this.left = left;
        this.right = right;
    }
    
    public Optional Vulcan_e(final Object[] array) {
        return this.left;
    }
    
    public Optional Vulcan_v(final Object[] array) {
        return this.right;
    }
    
    @Override
    public String toString() {
        final long n = ConditionalValue.a ^ 0x5A3DED93B8DAL;
        SaltSignature.Vulcan_L();
        String s;
        try {
            s = this.left.map(ConditionalValue::lambda$toString$0).orElseGet(this::lambda$toString$1);
            if (AbstractCheck.Vulcan_U() == 0) {
                SaltSignature.Vulcan_D("nJf0Lc");
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return s;
    }
    
    public static ConditionalValue Vulcan_r(final Object[] array) {
        return new ConditionalValue(Optional.of(array[0]), Optional.empty());
    }
    
    public static ConditionalValue Vulcan_Z(final Object[] array) {
        return new ConditionalValue(Optional.empty(), Optional.of(array[0]));
    }
    
    private String lambda$toString$1() {
        return "ConditionalValue {right: " + this.right.get().toString() + "}";
    }
    
    private static String lambda$toString$0(final Object o) {
        return "ConditionalValue {left: " + o.toString() + "}";
    }
    
    static {
        a = Vulcan_a.a(-6244844285466410384L, 8811740864856754093L, MethodHandles.lookup().lookupClass()).a(189131897681712L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
