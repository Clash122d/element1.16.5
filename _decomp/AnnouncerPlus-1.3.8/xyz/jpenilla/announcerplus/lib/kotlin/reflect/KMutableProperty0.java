// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect;

import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001\u000eJ\u0015\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00028\u0000H&¢\u0006\u0002\u0010\rR\u001e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X¦\u0004¢\u0006\f\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000f" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KMutableProperty0;", "V", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KProperty0;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KMutableProperty;", "setter", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KMutableProperty0$Setter;", "getSetter$annotations", "()V", "getSetter", "()Lkotlin/reflect/KMutableProperty0$Setter;", "set", "", "value", "(Ljava/lang/Object;)V", "Setter", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
public interface KMutableProperty0<V> extends KProperty0<V>, KMutableProperty<V>
{
    void set(final V p0);
    
    @NotNull
    Setter<V> getSetter();
    
    @Metadata(mv = { 1, 9, 0 }, k = 3, xi = 48)
    public static final class DefaultImpls
    {
    }
    
    @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u00040\u0003¨\u0006\u0005" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KMutableProperty0$Setter;", "V", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KMutableProperty$Setter;", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
    public interface Setter<V> extends KMutableProperty.Setter<V>, Function1<V, Unit>
    {
    }
}
