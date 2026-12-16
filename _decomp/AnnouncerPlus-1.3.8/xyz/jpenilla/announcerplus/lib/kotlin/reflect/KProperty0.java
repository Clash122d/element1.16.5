// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001\u000eJ\r\u0010\n\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u000bJ\n\u0010\f\u001a\u0004\u0018\u00010\rH'R\u001e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X¦\u0004¢\u0006\f\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000f" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KProperty0;", "V", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KProperty;", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function0;", "getter", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KProperty0$Getter;", "getGetter$annotations", "()V", "getGetter", "()Lkotlin/reflect/KProperty0$Getter;", "get", "()Ljava/lang/Object;", "getDelegate", "", "Getter", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
public interface KProperty0<V> extends KProperty<V>, Function0<V>
{
    V get();
    
    @SinceKotlin(version = "1.1")
    @Nullable
    Object getDelegate();
    
    @NotNull
    Getter<V> getGetter();
    
    @Metadata(mv = { 1, 9, 0 }, k = 3, xi = 48)
    public static final class DefaultImpls
    {
    }
    
    @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003¨\u0006\u0004" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KProperty0$Getter;", "V", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KProperty$Getter;", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function0;", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
    public interface Getter<V> extends KProperty.Getter<V>, Function0<V>
    {
    }
}
