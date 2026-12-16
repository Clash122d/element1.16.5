// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json.internal;

import java.util.Map;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonElement;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlinx.serialization.json.JsonObject;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000eH\u0014J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\fH\u0014J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a" }, d2 = { "Lkotlinx/serialization/json/internal/JsonTreeMapDecoder;", "Lkotlinx/serialization/json/internal/JsonTreeDecoder;", "json", "Lkotlinx/serialization/json/Json;", "value", "Lkotlinx/serialization/json/JsonObject;", "<init>", "(Lkotlinx/serialization/json/Json;Lkotlinx/serialization/json/JsonObject;)V", "getValue", "()Lkotlinx/serialization/json/JsonObject;", "keys", "", "", "size", "", "position", "elementName", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "index", "decodeElementIndex", "currentElement", "Lkotlinx/serialization/json/JsonElement;", "tag", "endStructure", "", "kotlinx-serialization-json" })
final class JsonTreeMapDecoder extends JsonTreeDecoder
{
    @NotNull
    private final JsonObject value;
    @NotNull
    private final List<String> keys;
    private final int size;
    private int position;
    
    public JsonTreeMapDecoder(@NotNull final Json json, @NotNull final JsonObject value) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(value, "value");
        super(json, value, null, null, 12, null);
        this.value = value;
        this.keys = CollectionsKt___CollectionsKt.toList((Iterable<? extends String>)this.getValue().keySet());
        this.size = this.keys.size() * 2;
        this.position = -1;
    }
    
    @NotNull
    @Override
    public JsonObject getValue() {
        return this.value;
    }
    
    @NotNull
    @Override
    protected String elementName(@NotNull final SerialDescriptor descriptor, final int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        final int i = index / 2;
        return this.keys.get(i);
    }
    
    @Override
    public int decodeElementIndex(@NotNull final SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (this.position < this.size - 1) {
            return ++this.position;
        }
        return -1;
    }
    
    @NotNull
    @Override
    protected JsonElement currentElement(@NotNull final String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return (this.position % 2 == 0) ? JsonElementKt.JsonPrimitive(tag) : MapsKt__MapsKt.getValue((Map<String, ? extends JsonElement>)this.getValue(), tag);
    }
    
    @Override
    public void endStructure(@NotNull final SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }
}
