// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.core.parameter;

import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.org.koin.core.error.DefinitionParameterException;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.org.koin.core.error.NoParameterFoundException;
import xyz.jpenilla.announcerplus.lib.org.koin.ext.KClassExtKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import xyz.jpenilla.announcerplus.lib.kotlin.PublishedApi;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.org.koin.core.module.KoinDslMarker;

@KoinDslMarker
@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\b\u0017\u0018\u00002\u00020\u0001B#\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0001J\u0016\u0010\u0019\u001a\u0002H\u001a\"\u0006\b\u0000\u0010\u001a\u0018\u0001H\u0086\n¢\u0006\u0002\u0010\u001bJ\u0016\u0010\u001c\u001a\u0002H\u001a\"\u0006\b\u0000\u0010\u001a\u0018\u0001H\u0086\n¢\u0006\u0002\u0010\u001bJ\u0016\u0010\u001d\u001a\u0002H\u001a\"\u0006\b\u0000\u0010\u001a\u0018\u0001H\u0086\n¢\u0006\u0002\u0010\u001bJ\u0016\u0010\u001e\u001a\u0002H\u001a\"\u0006\b\u0000\u0010\u001a\u0018\u0001H\u0086\n¢\u0006\u0002\u0010\u001bJ\u0016\u0010\u001f\u001a\u0002H\u001a\"\u0006\b\u0000\u0010\u001a\u0018\u0001H\u0086\n¢\u0006\u0002\u0010\u001bJ'\u0010 \u001a\u0002H\u001a\"\u0004\b\u0000\u0010\u001a2\u0006\u0010!\u001a\u00020\f2\n\u0010\"\u001a\u0006\u0012\u0002\b\u00030#H\u0016¢\u0006\u0002\u0010$J\u001a\u0010%\u001a\u0002H\u001a\"\n\b\u0000\u0010\u001a\u0018\u0001*\u00020\u0001H\u0086\b¢\u0006\u0002\u0010\u001bJ\u001c\u0010%\u001a\u0002H\u001a\"\u0004\b\u0000\u0010\u001a2\u0006\u0010!\u001a\u00020\fH\u0086\u0002¢\u0006\u0002\u0010&J!\u0010'\u001a\u0004\u0018\u0001H\u001a\"\u0004\b\u0000\u0010\u001a2\n\u0010\"\u001a\u0006\u0012\u0002\b\u00030#H\u0002¢\u0006\u0002\u0010(J!\u0010)\u001a\u0004\u0018\u0001H\u001a\"\u0004\b\u0000\u0010\u001a2\n\u0010\"\u001a\u0006\u0012\u0002\b\u00030#H\u0002¢\u0006\u0002\u0010(J\u001c\u0010*\u001a\u0004\u0018\u0001H\u001a\"\n\b\u0000\u0010\u001a\u0018\u0001*\u00020\u0001H\u0086\b¢\u0006\u0002\u0010\u001bJ!\u0010*\u001a\u0004\u0018\u0001H\u001a\"\u0004\b\u0000\u0010\u001a2\n\u0010\"\u001a\u0006\u0012\u0002\b\u00030#H\u0016¢\u0006\u0002\u0010(J\b\u0010+\u001a\u00020,H\u0001J\u0016\u0010-\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0001J\u0006\u0010.\u001a\u00020\u0005J\u0006\u0010/\u001a\u00020\u0005J!\u00100\u001a\u00020,\"\u0004\b\u0000\u0010\u001a2\u0006\u0010!\u001a\u00020\f2\u0006\u00101\u001a\u0002H\u001a¢\u0006\u0002\u00102J\u0006\u00103\u001a\u00020\fJ\b\u00104\u001a\u000205H\u0016R$\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00038\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\n¨\u00066" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/koin/core/parameter/ParametersHolder;", "", "_values", "", "useIndexedValues", "", "(Ljava/util/List;Ljava/lang/Boolean;)V", "get_values$annotations", "()V", "get_values", "()Ljava/util/List;", "index", "", "getIndex", "()I", "setIndex", "(I)V", "getUseIndexedValues", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "values", "", "getValues", "add", "value", "component1", "T", "()Ljava/lang/Object;", "component2", "component3", "component4", "component5", "elementAt", "i", "clazz", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;", "(ILkotlin/reflect/KClass;)Ljava/lang/Object;", "get", "(I)Ljava/lang/Object;", "getFirstValue", "(Lkotlin/reflect/KClass;)Ljava/lang/Object;", "getIndexedValue", "getOrNull", "increaseIndex", "", "insert", "isEmpty", "isNotEmpty", "set", "t", "(ILjava/lang/Object;)V", "size", "toString", "", "koin-core" })
@SourceDebugExtension({ "SMAP\nParametersHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParametersHolder.kt\norg/koin/core/parameter/ParametersHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,184:1\n288#2,2:185\n1#3:187\n*S KotlinDebug\n*F\n+ 1 ParametersHolder.kt\norg/koin/core/parameter/ParametersHolder\n*L\n123#1:185,2\n*E\n" })
public class ParametersHolder
{
    @NotNull
    private final List<Object> _values;
    @Nullable
    private final Boolean useIndexedValues;
    private int index;
    
    public ParametersHolder(@NotNull final List<Object> _values, @Nullable final Boolean useIndexedValues) {
        Intrinsics.checkNotNullParameter(_values, "_values");
        this._values = _values;
        this.useIndexedValues = useIndexedValues;
    }
    
    @NotNull
    public final List<Object> get_values() {
        return this._values;
    }
    
    @Nullable
    public final Boolean getUseIndexedValues() {
        return this.useIndexedValues;
    }
    
    @NotNull
    public final List<Object> getValues() {
        return this._values;
    }
    
    public <T> T elementAt(final int i, @NotNull final KClass<?> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (this._values.size() > i) {
            return (T)this._values.get(i);
        }
        throw new NoParameterFoundException("Can't get injected parameter #" + i + " from " + this + " for type '" + KClassExtKt.getFullName(clazz) + '\'');
    }
    
    public final int getIndex() {
        return this.index;
    }
    
    public final void setIndex(final int <set-?>) {
        this.index = <set-?>;
    }
    
    public final <T> T get(final int i) {
        return (T)this._values.get(i);
    }
    
    public final <T> void set(final int i, final T t) {
        final List<Object> values = this._values;
        Intrinsics.checkNotNull(t, "null cannot be cast to non-null type kotlin.Any");
        values.set(i, t);
    }
    
    public final int size() {
        return this._values.size();
    }
    
    public final boolean isEmpty() {
        return this.size() == 0;
    }
    
    public final boolean isNotEmpty() {
        return !this.isEmpty();
    }
    
    @NotNull
    public final ParametersHolder insert(final int index, @NotNull final Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._values.add(index, value);
        return this;
    }
    
    @NotNull
    public final ParametersHolder add(@NotNull final Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._values.add(value);
        return this;
    }
    
    @Nullable
    public <T> T getOrNull(@NotNull final KClass<?> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Object o;
        if (this._values.isEmpty()) {
            o = null;
        }
        else {
            final Boolean useIndexedValues = this.useIndexedValues;
            if (useIndexedValues == null) {
                if ((o = this.getIndexedValue(clazz)) == null) {
                    o = this.getFirstValue(clazz);
                }
            }
            else {
                o = (Intrinsics.areEqual(useIndexedValues, true) ? this.getIndexedValue(clazz) : this.getFirstValue(clazz));
            }
        }
        return (T)o;
    }
    
    private final <T> T getFirstValue(final KClass<?> clazz) {
        final Iterable $this$firstOrNull$iv = this._values;
        final int $i$f$firstOrNull = 0;
        while (true) {
            for (final Object it : $this$firstOrNull$iv) {
                final Object element$iv = it;
                final int n = 0;
                if (clazz.isInstance(it)) {
                    final Object o = element$iv;
                    final Object o2 = o;
                    Object o3;
                    if (o2 != null) {
                        final Object it2 = o2;
                        final int n2 = 0;
                        o3 = it2;
                    }
                    else {
                        o3 = null;
                    }
                    return (T)o3;
                }
            }
            final Object o = null;
            continue;
        }
    }
    
    private final <T> T getIndexedValue(final KClass<?> clazz) {
        Object it = this._values.get(this.index);
        final int n = 0;
        final Object o = clazz.isInstance(it) ? it : null;
        Object o2;
        if (o != null) {
            it = o;
            final int n2 = 0;
            o2 = it;
        }
        else {
            o2 = null;
        }
        final Object currentValue = o2;
        if (currentValue != null) {
            this.increaseIndex();
        }
        return (T)currentValue;
    }
    
    @PublishedApi
    public final void increaseIndex() {
        if (this.index < CollectionsKt__CollectionsKt.getLastIndex((List<?>)this._values)) {
            ++this.index;
        }
    }
    
    @NotNull
    @Override
    public String toString() {
        return "DefinitionParameters" + CollectionsKt___CollectionsKt.toList((Iterable<?>)this._values);
    }
    
    public ParametersHolder() {
        this(null, null, 3, null);
    }
}
