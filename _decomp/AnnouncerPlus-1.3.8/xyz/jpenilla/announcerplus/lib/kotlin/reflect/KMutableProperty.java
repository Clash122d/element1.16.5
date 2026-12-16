// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect;

import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001\u0007R\u0018\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KMutableProperty;", "V", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KProperty;", "setter", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KMutableProperty$Setter;", "getSetter", "()Lkotlin/reflect/KMutableProperty$Setter;", "Setter", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
public interface KMutableProperty<V> extends KProperty<V>
{
    @NotNull
    Setter<V> getSetter();
    
    @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003¨\u0006\u0005" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KMutableProperty$Setter;", "V", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KProperty$Accessor;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KFunction;", "", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
    public interface Setter<V> extends Accessor<V>, KFunction<Unit>
    {
    }
}
