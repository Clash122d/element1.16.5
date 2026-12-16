// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.PublishedApi;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;
import java.util.Map;
import kotlin.Metadata;

@JsonDslMarker
@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0001¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0007J\b\u0010\u000b\u001a\u00020\fH\u0001R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r" }, d2 = { "Lkotlinx/serialization/json/JsonObjectBuilder;", "", "<init>", "()V", "content", "", "", "Lkotlinx/serialization/json/JsonElement;", "put", "key", "element", "build", "Lkotlinx/serialization/json/JsonObject;", "kotlinx-serialization-json" })
public final class JsonObjectBuilder
{
    @NotNull
    private final Map<String, JsonElement> content;
    
    @PublishedApi
    public JsonObjectBuilder() {
        this.content = new LinkedHashMap<String, JsonElement>();
    }
    
    @Nullable
    public final JsonElement put(@NotNull final String key, @NotNull final JsonElement element) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(element, "element");
        return this.content.put(key, element);
    }
    
    @PublishedApi
    @NotNull
    public final JsonObject build() {
        return new JsonObject(this.content);
    }
}
