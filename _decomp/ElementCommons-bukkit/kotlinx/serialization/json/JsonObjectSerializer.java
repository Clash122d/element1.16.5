// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json;

import kotlinx.serialization.descriptors.SerialKind;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.encoding.Decoder;
import java.util.Map;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.PublishedApi;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c1\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0010\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012" }, d2 = { "Lkotlinx/serialization/json/JsonObjectSerializer;", "Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/json/JsonObject;", "<init>", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "JsonObjectDescriptor", "kotlinx-serialization-json" })
@PublishedApi
public final class JsonObjectSerializer implements KSerializer<JsonObject>
{
    @NotNull
    public static final JsonObjectSerializer INSTANCE;
    @NotNull
    private static final SerialDescriptor descriptor;
    
    private JsonObjectSerializer() {
    }
    
    @NotNull
    @Override
    public SerialDescriptor getDescriptor() {
        return JsonObjectSerializer.descriptor;
    }
    
    @Override
    public void serialize(@NotNull final Encoder encoder, @NotNull final JsonObject value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        JsonElementSerializersKt.access$verify(encoder);
        BuiltinSerializersKt.MapSerializer(BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE), (KSerializer<Object>)JsonElementSerializer.INSTANCE).serialize(encoder, (Map<String, Object>)value);
    }
    
    @NotNull
    @Override
    public JsonObject deserialize(@NotNull final Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        JsonElementSerializersKt.access$verify(decoder);
        return new JsonObject(BuiltinSerializersKt.MapSerializer(BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE), (KSerializer<Object>)JsonElementSerializer.INSTANCE).deserialize(decoder));
    }
    
    static {
        INSTANCE = new JsonObjectSerializer();
        descriptor = JsonObjectDescriptor.INSTANCE;
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u00c2\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0097\u0001J\u0011\u0010\u000e\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\rH\u0097\u0001J\u0011\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0005H\u0097\u0001J\u0011\u0010\u0011\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH\u0097\u0001J\u0011\u0010\u0012\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\rH\u0097\u0001R\u001c\u0010\u0004\u001a\u00020\u00058\u0016X\u0097D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0016X\u0097\u0005R\u000b\u0010\u0015\u001a\u00020\r8\u0016X\u0097\u0005R\t\u0010\u0016\u001a\u00020\u0013X\u0096\u0005R\u000b\u0010\u0017\u001a\u00020\u00138\u0016X\u0097\u0005R\u000b\u0010\u0018\u001a\u00020\u00198\u0016X\u0097\u0005¨\u0006\u001a" }, d2 = { "Lkotlinx/serialization/json/JsonObjectSerializer$JsonObjectDescriptor;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "<init>", "()V", "serialName", "", "getSerialName$annotations", "getSerialName", "()Ljava/lang/String;", "getElementAnnotations", "", "", "index", "", "getElementDescriptor", "getElementIndex", "name", "getElementName", "isElementOptional", "", "annotations", "elementsCount", "isInline", "isNullable", "kind", "Lkotlinx/serialization/descriptors/SerialKind;", "kotlinx-serialization-json" })
    private static final class JsonObjectDescriptor implements SerialDescriptor
    {
        @NotNull
        public static final JsonObjectDescriptor INSTANCE;
        private final /* synthetic */ SerialDescriptor $$delegate_0;
        @NotNull
        private static final String serialName;
        
        private JsonObjectDescriptor() {
            this.$$delegate_0 = BuiltinSerializersKt.MapSerializer(BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE), (KSerializer<Object>)JsonElementSerializer.INSTANCE).getDescriptor();
        }
        
        @ExperimentalSerializationApi
        @NotNull
        @Override
        public String getElementName(final int index) {
            return this.$$delegate_0.getElementName(index);
        }
        
        @ExperimentalSerializationApi
        @Override
        public int getElementIndex(@NotNull final String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return this.$$delegate_0.getElementIndex(name);
        }
        
        @ExperimentalSerializationApi
        @NotNull
        @Override
        public List<Annotation> getElementAnnotations(final int index) {
            return this.$$delegate_0.getElementAnnotations(index);
        }
        
        @ExperimentalSerializationApi
        @NotNull
        @Override
        public SerialDescriptor getElementDescriptor(final int index) {
            return this.$$delegate_0.getElementDescriptor(index);
        }
        
        @ExperimentalSerializationApi
        @Override
        public boolean isElementOptional(final int index) {
            return this.$$delegate_0.isElementOptional(index);
        }
        
        @NotNull
        @Override
        public SerialKind getKind() {
            return this.$$delegate_0.getKind();
        }
        
        @Override
        public boolean isNullable() {
            return this.$$delegate_0.isNullable();
        }
        
        @Override
        public boolean isInline() {
            return this.$$delegate_0.isInline();
        }
        
        @Override
        public int getElementsCount() {
            return this.$$delegate_0.getElementsCount();
        }
        
        @NotNull
        @Override
        public List<Annotation> getAnnotations() {
            return this.$$delegate_0.getAnnotations();
        }
        
        @NotNull
        @Override
        public String getSerialName() {
            return JsonObjectDescriptor.serialName;
        }
        
        static {
            INSTANCE = new JsonObjectDescriptor();
            serialName = "kotlinx.serialization.json.JsonObject";
        }
    }
}
