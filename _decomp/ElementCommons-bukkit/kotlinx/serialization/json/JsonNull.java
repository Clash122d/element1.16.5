// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json;

import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlin.Lazy;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import kotlinx.serialization.Serializable;

@Serializable(with = JsonNullSerializer.class)
@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00000\fR\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\r" }, d2 = { "Lkotlinx/serialization/json/JsonNull;", "Lkotlinx/serialization/json/JsonPrimitive;", "<init>", "()V", "isString", "", "()Z", "content", "", "getContent", "()Ljava/lang/String;", "serializer", "Lkotlinx/serialization/KSerializer;", "kotlinx-serialization-json" })
public final class JsonNull extends JsonPrimitive
{
    @NotNull
    public static final JsonNull INSTANCE;
    @NotNull
    private static final String content;
    private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate;
    
    private JsonNull() {
        super(null);
    }
    
    @Override
    public boolean isString() {
        return false;
    }
    
    @NotNull
    @Override
    public String getContent() {
        return JsonNull.content;
    }
    
    @NotNull
    public final KSerializer<JsonNull> serializer() {
        return this.get$cachedSerializer();
    }
    
    private final /* synthetic */ KSerializer get$cachedSerializer() {
        return JsonNull.$cachedSerializer$delegate.getValue();
    }
    
    static {
        INSTANCE = new JsonNull();
        content = "null";
        $cachedSerializer$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> JsonNullSerializer.INSTANCE);
    }
}
