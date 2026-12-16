// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json.internal;

import java.util.Set;
import kotlinx.serialization.json.JsonSchemaCacheKt;
import kotlinx.serialization.internal.JsonInternalDependenciesKt;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.encoding.CompositeDecoder;
import java.util.Iterator;
import kotlinx.serialization.json.JsonNamingStrategy;
import java.util.Map;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.json.JsonNull;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.json.JsonElement;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.Nullable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlinx.serialization.json.JsonObject;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0012\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ \u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0007H\u0002J\u0010\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\tH\u0016J\u0018\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000fH\u0002J\b\u0010\u0018\u001a\u00020\u0011H\u0016J\u0018\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000fH\u0014J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u0007H\u0014J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\tH\u0016J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0013\u001a\u00020\tH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 " }, d2 = { "Lkotlinx/serialization/json/internal/JsonTreeDecoder;", "Lkotlinx/serialization/json/internal/AbstractJsonTreeDecoder;", "json", "Lkotlinx/serialization/json/Json;", "value", "Lkotlinx/serialization/json/JsonObject;", "polymorphicDiscriminator", "", "polyDescriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "<init>", "(Lkotlinx/serialization/json/Json;Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "getValue", "()Lkotlinx/serialization/json/JsonObject;", "position", "", "forceNull", "", "coerceInputValue", "descriptor", "index", "tag", "decodeElementIndex", "absenceIsNull", "decodeNotNullMark", "elementName", "currentElement", "Lkotlinx/serialization/json/JsonElement;", "beginStructure", "Lkotlinx/serialization/encoding/CompositeDecoder;", "endStructure", "", "kotlinx-serialization-json" })
@SourceDebugExtension({ "SMAP\nTreeJsonDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TreeJsonDecoder.kt\nkotlinx/serialization/json/internal/JsonTreeDecoder\n+ 2 JsonNamesMap.kt\nkotlinx/serialization/json/internal/JsonNamesMapKt\n+ 3 JsonNamesMap.kt\nkotlinx/serialization/json/internal/JsonNamesMapKt$tryCoerceValue$1\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 TreeJsonDecoder.kt\nkotlinx/serialization/json/internal/AbstractJsonTreeDecoder\n+ 6 TreeJsonEncoder.kt\nkotlinx/serialization/json/internal/TreeJsonEncoderKt\n*L\n1#1,334:1\n125#2,22:335\n147#2,4:358\n131#3:357\n1#4:362\n74#5:363\n271#6,8:364\n*S KotlinDebug\n*F\n+ 1 TreeJsonDecoder.kt\nkotlinx/serialization/json/internal/JsonTreeDecoder\n*L\n200#1:335,22\n200#1:358,4\n200#1:357\n262#1:363\n262#1:364,8\n*E\n" })
class JsonTreeDecoder extends AbstractJsonTreeDecoder
{
    @NotNull
    private final JsonObject value;
    @Nullable
    private final SerialDescriptor polyDescriptor;
    private int position;
    private boolean forceNull;
    
    public JsonTreeDecoder(@NotNull final Json json, @NotNull final JsonObject value, @Nullable final String polymorphicDiscriminator, @Nullable final SerialDescriptor polyDescriptor) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(value, "value");
        super(json, value, polymorphicDiscriminator, null);
        this.value = value;
        this.polyDescriptor = polyDescriptor;
    }
    
    @NotNull
    @Override
    public JsonObject getValue() {
        return this.value;
    }
    
    private final boolean coerceInputValue(final SerialDescriptor descriptor, final int index, final String tag) {
        final Json $this$tryCoerceValue_u24default$iv = this.getJson();
        final int $i$f$tryCoerceValue = 0;
        final boolean isOptional$iv = descriptor.isElementOptional(index);
        final SerialDescriptor elementDescriptor$iv = descriptor.getElementDescriptor(index);
        if (isOptional$iv && !elementDescriptor$iv.isNullable()) {
            final boolean it = true;
            final int n = 0;
            if (this.currentElement(tag) instanceof JsonNull) {
                return true;
            }
        }
        if (Intrinsics.areEqual(elementDescriptor$iv.getKind(), SerialKind.ENUM.INSTANCE)) {
            if (elementDescriptor$iv.isNullable()) {
                final boolean it = false;
                final int n = 0;
                if (this.currentElement(tag) instanceof JsonNull) {
                    return false;
                }
            }
            final int n2 = 0;
            final JsonElement currentElement = this.currentElement(tag);
            final JsonPrimitive $this$contentOrNull = (currentElement instanceof JsonPrimitive) ? ((JsonPrimitive)currentElement) : null;
            final String s = ($this$contentOrNull != null) ? JsonElementKt.getContentOrNull($this$contentOrNull) : null;
            if (s == null) {
                return false;
            }
            final String enumValue$iv = s;
            final int enumIndex$iv = JsonNamesMapKt.getJsonNameIndex(elementDescriptor$iv, $this$tryCoerceValue_u24default$iv, enumValue$iv);
            final boolean coerceToNull$iv = !$this$tryCoerceValue_u24default$iv.getConfiguration().getExplicitNulls() && elementDescriptor$iv.isNullable();
            if (enumIndex$iv == -3 && (isOptional$iv || coerceToNull$iv)) {
                final int n3 = 0;
                return true;
            }
        }
        return false;
    }
    
    @Override
    public int decodeElementIndex(@NotNull final SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        while (this.position < descriptor.getElementsCount()) {
            final String name = this.getTag(descriptor, this.position++);
            final int index = this.position - 1;
            this.forceNull = false;
            if ((this.getValue().containsKey(name) || this.absenceIsNull(descriptor, index)) && (!this.configuration.getCoerceInputValues() || !this.coerceInputValue(descriptor, index, name))) {
                return index;
            }
        }
        return -1;
    }
    
    private final boolean absenceIsNull(final SerialDescriptor descriptor, final int index) {
        return this.forceNull = (!this.getJson().getConfiguration().getExplicitNulls() && !descriptor.isElementOptional(index) && descriptor.getElementDescriptor(index).isNullable());
    }
    
    @Override
    public boolean decodeNotNullMark() {
        return !this.forceNull && super.decodeNotNullMark();
    }
    
    @NotNull
    @Override
    protected String elementName(@NotNull final SerialDescriptor descriptor, final int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        final JsonNamingStrategy strategy = JsonNamesMapKt.namingStrategy(descriptor, this.getJson());
        final String baseName = descriptor.getElementName(index);
        if (strategy == null) {
            if (!this.configuration.getUseAlternativeNames()) {
                return baseName;
            }
            if (this.getValue().keySet().contains(baseName)) {
                return baseName;
            }
        }
        final Map deserializationNamesMap = JsonNamesMapKt.deserializationNamesMap(this.getJson(), descriptor);
        while (true) {
            for (final Object next : this.getValue().keySet()) {
                final String it = (String)next;
                final int n = 0;
                final Integer n2 = deserializationNamesMap.get(it);
                boolean b = false;
                Label_0157: {
                    if (n2 != null) {
                        if (n2 == index) {
                            b = true;
                            break Label_0157;
                        }
                    }
                    b = false;
                }
                if (b) {
                    final String s = (String)next;
                    final String s2 = s;
                    if (s2 != null) {
                        final String it2 = s2;
                        final int n3 = 0;
                        return it2;
                    }
                    final JsonNamingStrategy jsonNamingStrategy = strategy;
                    final String fallbackName = (jsonNamingStrategy != null) ? jsonNamingStrategy.serialNameForJson(descriptor, index, baseName) : null;
                    String s3;
                    if ((s3 = fallbackName) == null) {
                        s3 = baseName;
                    }
                    return s3;
                }
            }
            final String s = null;
            continue;
        }
    }
    
    @NotNull
    @Override
    protected JsonElement currentElement(@NotNull final String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return MapsKt__MapsKt.getValue((Map<String, ? extends JsonElement>)this.getValue(), tag);
    }
    
    @NotNull
    @Override
    public CompositeDecoder beginStructure(@NotNull final SerialDescriptor descriptor) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "descriptor"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* descriptor */
        //     7: aload_0         /* this */
        //     8: getfield        kotlinx/serialization/json/internal/JsonTreeDecoder.polyDescriptor:Lkotlinx/serialization/descriptors/SerialDescriptor;
        //    11: if_acmpne       181
        //    14: new             Lkotlinx/serialization/json/internal/JsonTreeDecoder;
        //    17: dup            
        //    18: aload_0         /* this */
        //    19: invokevirtual   kotlinx/serialization/json/internal/JsonTreeDecoder.getJson:()Lkotlinx/serialization/json/Json;
        //    22: aload_0         /* this */
        //    23: checkcast       Lkotlinx/serialization/json/internal/AbstractJsonTreeDecoder;
        //    26: astore_2       
        //    27: aload_0         /* this */
        //    28: invokevirtual   kotlinx/serialization/json/internal/JsonTreeDecoder.currentObject:()Lkotlinx/serialization/json/JsonElement;
        //    31: astore_3       
        //    32: aload_0         /* this */
        //    33: getfield        kotlinx/serialization/json/internal/JsonTreeDecoder.polyDescriptor:Lkotlinx/serialization/descriptors/SerialDescriptor;
        //    36: astore          descriptor$iv
        //    38: iconst_0       
        //    39: istore          $i$f$cast
        //    41: aload           descriptor$iv
        //    43: invokeinterface kotlinx/serialization/descriptors/SerialDescriptor.getSerialName:()Ljava/lang/String;
        //    48: astore          serialName$iv$iv
        //    50: iconst_0       
        //    51: istore          $i$f$cast
        //    53: aload_3         /* value$iv */
        //    54: instanceof      Lkotlinx/serialization/json/JsonObject;
        //    57: ifne            161
        //    60: iconst_m1      
        //    61: new             Ljava/lang/StringBuilder;
        //    64: dup            
        //    65: invokespecial   java/lang/StringBuilder.<init>:()V
        //    68: ldc_w           "Expected "
        //    71: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    74: ldc             Lkotlinx/serialization/json/JsonObject;.class
        //    76: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    79: invokeinterface kotlin/reflect/KClass.getSimpleName:()Ljava/lang/String;
        //    84: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    87: ldc_w           ", but had "
        //    90: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    93: aload_3         /* value$iv */
        //    94: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    97: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //   100: invokeinterface kotlin/reflect/KClass.getSimpleName:()Ljava/lang/String;
        //   105: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   108: ldc_w           " as the serialized body of "
        //   111: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   114: aload           serialName$iv$iv
        //   116: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   119: ldc_w           " at element: "
        //   122: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   125: astore          8
        //   127: istore          9
        //   129: iconst_0       
        //   130: istore          $i$a$-cast-AbstractJsonTreeDecoder$cast$1$iv
        //   132: aload_2         /* this_$iv */
        //   133: invokestatic    kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.access$renderTagStack:(Lkotlinx/serialization/json/internal/AbstractJsonTreeDecoder;)Ljava/lang/String;
        //   136: astore          11
        //   138: iload           9
        //   140: aload           8
        //   142: aload           11
        //   144: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   147: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   150: aload_3         /* value$iv */
        //   151: invokevirtual   kotlinx/serialization/json/JsonElement.toString:()Ljava/lang/String;
        //   154: checkcast       Ljava/lang/CharSequence;
        //   157: invokestatic    kotlinx/serialization/json/internal/JsonExceptionsKt.JsonDecodingException:(ILjava/lang/String;Ljava/lang/CharSequence;)Lkotlinx/serialization/json/internal/JsonDecodingException;
        //   160: athrow         
        //   161: aload_3         /* value$iv */
        //   162: nop            
        //   163: checkcast       Lkotlinx/serialization/json/JsonObject;
        //   166: aload_0         /* this */
        //   167: invokevirtual   kotlinx/serialization/json/internal/JsonTreeDecoder.getPolymorphicDiscriminator:()Ljava/lang/String;
        //   170: aload_0         /* this */
        //   171: getfield        kotlinx/serialization/json/internal/JsonTreeDecoder.polyDescriptor:Lkotlinx/serialization/descriptors/SerialDescriptor;
        //   174: invokespecial   kotlinx/serialization/json/internal/JsonTreeDecoder.<init>:(Lkotlinx/serialization/json/Json;Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;Lkotlinx/serialization/descriptors/SerialDescriptor;)V
        //   177: checkcast       Lkotlinx/serialization/encoding/CompositeDecoder;
        //   180: areturn        
        //   181: aload_0         /* this */
        //   182: aload_1         /* descriptor */
        //   183: invokespecial   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.beginStructure:(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/CompositeDecoder;
        //   186: areturn        
        //    StackMapTable: 00 02 FF 00 A1 00 08 07 00 02 07 00 56 07 00 04 07 00 43 07 00 56 01 07 00 69 01 00 03 08 00 0E 08 00 0E 07 00 6B FF 00 13 00 02 07 00 02 07 00 56 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public void endStructure(@NotNull final SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (this.configuration.getIgnoreUnknownKeys() || descriptor.getKind() instanceof PolymorphicKind) {
            return;
        }
        final JsonNamingStrategy strategy = JsonNamesMapKt.namingStrategy(descriptor, this.getJson());
        Object o;
        if (strategy == null && !this.configuration.getUseAlternativeNames()) {
            o = JsonInternalDependenciesKt.jsonCachedSerialNames(descriptor);
        }
        else if (strategy != null) {
            o = JsonNamesMapKt.deserializationNamesMap(this.getJson(), descriptor).keySet();
        }
        else {
            final Set<String> jsonCachedSerialNames = JsonInternalDependenciesKt.jsonCachedSerialNames(descriptor);
            final Map<String, Integer> map = JsonSchemaCacheKt.getSchemaCache(this.getJson()).get(descriptor, JsonNamesMapKt.getJsonDeserializationNamesKey());
            Object emptySet = (map != null) ? map.keySet() : null;
            if (emptySet == null) {
                emptySet = SetsKt__SetsKt.emptySet();
            }
            o = SetsKt___SetsKt.plus((Set<?>)jsonCachedSerialNames, (Iterable<?>)emptySet);
        }
        final Set names = (Set)o;
        for (final String key : this.getValue().keySet()) {
            if (!names.contains(key) && !Intrinsics.areEqual(key, this.getPolymorphicDiscriminator())) {
                throw JsonExceptionsKt.UnknownKeyException(key, this.getValue().toString());
            }
        }
    }
}
