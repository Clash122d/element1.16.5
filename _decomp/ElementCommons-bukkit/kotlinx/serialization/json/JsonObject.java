// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.internal.StringOpsKt;
import java.util.function.Function;
import java.util.function.BiFunction;
import kotlin.jvm.functions.Function1;
import java.util.Collection;
import java.util.Set;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import kotlinx.serialization.Serializable;
import kotlin.jvm.internal.markers.KMappedMarker;
import java.util.Map;

@Serializable(with = JsonObjectSerializer.class)
@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\"\n\u0002\u0010&\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0002:\u0001\u001bB\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016J\u0011\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0003H\u0096\u0001J\u0011\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0001H\u0096\u0001J\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000f\u001a\u00020\u0003H\u0096\u0003J\t\u0010\u0013\u001a\u00020\bH\u0096\u0001R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00160\u0015X\u0096\u0005R\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0015X\u0096\u0005R\t\u0010\u0018\u001a\u00020\fX\u0096\u0005R\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u001aX\u0096\u0005¨\u0006\u001c" }, d2 = { "Lkotlinx/serialization/json/JsonObject;", "Lkotlinx/serialization/json/JsonElement;", "", "", "content", "<init>", "(Ljava/util/Map;)V", "equals", "", "other", "", "hashCode", "", "toString", "containsKey", "key", "containsValue", "value", "get", "isEmpty", "entries", "", "", "keys", "size", "values", "", "Companion", "kotlinx-serialization-json" })
public final class JsonObject extends JsonElement implements Map<String, JsonElement>, KMappedMarker
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final Map<String, JsonElement> content;
    
    public JsonObject(@NotNull final Map<String, ? extends JsonElement> content) {
        Intrinsics.checkNotNullParameter(content, "content");
        super(null);
        this.content = (Map<String, JsonElement>)content;
    }
    
    public boolean containsKey(@NotNull final String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.content.containsKey(key);
    }
    
    public boolean containsValue(@NotNull final JsonElement value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return this.content.containsValue(value);
    }
    
    @Nullable
    public JsonElement get(@NotNull final String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.content.get(key);
    }
    
    @Override
    public boolean isEmpty() {
        return this.content.isEmpty();
    }
    
    @NotNull
    public Set<Entry<String, JsonElement>> getEntries() {
        return this.content.entrySet();
    }
    
    @NotNull
    public Set<String> getKeys() {
        return this.content.keySet();
    }
    
    public int getSize() {
        return this.content.size();
    }
    
    @NotNull
    public Collection<JsonElement> getValues() {
        return this.content.values();
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return Intrinsics.areEqual(this.content, other);
    }
    
    @Override
    public int hashCode() {
        return this.content.hashCode();
    }
    
    @NotNull
    @Override
    public String toString() {
        return CollectionsKt___CollectionsKt.joinToString$default(this.content.entrySet(), ",", "{", "}", 0, null, JsonObject::toString$lambda$1, 24, null);
    }
    
    @Override
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    @Override
    public JsonElement put(final String key, final JsonElement value) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    @Override
    public void putAll(final Map<? extends String, ? extends JsonElement> from) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    @Override
    public JsonElement remove(final Object key) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    @Override
    public boolean remove(final Object key, final Object value) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    @Override
    public void replaceAll(final BiFunction<? super String, ? super JsonElement, ? extends JsonElement> p0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    @Override
    public JsonElement putIfAbsent(final String p0, final JsonElement p1) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    @Override
    public boolean replace(final String p0, final JsonElement p1, final JsonElement p2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    @Override
    public JsonElement replace(final String p0, final JsonElement p1) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    @Override
    public JsonElement computeIfAbsent(final String p0, final Function<? super String, ? extends JsonElement> p1) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    @Override
    public JsonElement computeIfPresent(final String p0, final BiFunction<? super String, ? super JsonElement, ? extends JsonElement> p1) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    @Override
    public JsonElement compute(final String p0, final BiFunction<? super String, ? super JsonElement, ? extends JsonElement> p1) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    @Override
    public JsonElement merge(final String p0, final JsonElement p1, final BiFunction<? super JsonElement, ? super JsonElement, ? extends JsonElement> p2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    private static final CharSequence toString$lambda$1(final Entry value) {
        Intrinsics.checkNotNullParameter(value, "<destruct>");
        final String k = value.getKey();
        final JsonElement v = value.getValue();
        final StringBuilder $this$toString_u24lambda_u241_u24lambda_u240;
        final StringBuilder sb = $this$toString_u24lambda_u241_u24lambda_u240 = new StringBuilder();
        final int n = 0;
        StringOpsKt.printQuoted($this$toString_u24lambda_u241_u24lambda_u240, k);
        $this$toString_u24lambda_u241_u24lambda_u240.append(':');
        $this$toString_u24lambda_u241_u24lambda_u240.append(v);
        final String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
    
    @Override
    public final /* bridge */ boolean containsKey(final Object key) {
        return key instanceof String && this.containsKey((String)key);
    }
    
    @Override
    public final /* bridge */ boolean containsValue(final Object value) {
        return value instanceof JsonElement && this.containsValue((JsonElement)value);
    }
    
    @Override
    public final /* bridge */ JsonElement get(final Object key) {
        if (!(key instanceof String)) {
            return null;
        }
        return this.get((String)key);
    }
    
    @Override
    public final /* bridge */ Set<Entry<String, JsonElement>> entrySet() {
        return this.getEntries();
    }
    
    @Override
    public final /* bridge */ Set<String> keySet() {
        return this.getKeys();
    }
    
    @Override
    public final /* bridge */ int size() {
        return this.getSize();
    }
    
    @Override
    public final /* bridge */ Collection<JsonElement> values() {
        return this.getValues();
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007" }, d2 = { "Lkotlinx/serialization/json/JsonObject$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/json/JsonObject;", "kotlinx-serialization-json" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final KSerializer<JsonObject> serializer() {
            return JsonObjectSerializer.INSTANCE;
        }
    }
}
