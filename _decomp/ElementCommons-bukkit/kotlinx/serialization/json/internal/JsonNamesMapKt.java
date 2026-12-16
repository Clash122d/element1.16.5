// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.SerializationException;
import java.util.Locale;
import kotlinx.serialization.descriptors.SerialKind;
import org.jetbrains.annotations.Nullable;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.json.JsonNamingStrategy;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.json.JsonSchemaCacheKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.jetbrains.annotations.NotNull;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000T\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u001a \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002*\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002\u001a \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000bH\u0000\u001a'\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\b*\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0000¢\u0006\u0002\u0010\u0013\u001a\u001c\u0010\u0014\u001a\u00020\u0003*\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0004H\u0000\u001a\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u0012*\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0000\u001a\u001c\u0010\u0017\u001a\u00020\u0004*\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0003H\u0002\u001a\u0014\u0010\u0019\u001a\u00020\u001a*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002\u001a\u001c\u0010\u001b\u001a\u00020\u0004*\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0003H\u0000\u001a&\u0010\u001c\u001a\u00020\u0004*\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u0003H\u0000\u001ac\u0010\u001e\u001a\u00020\u001a*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00042!\u0010\u001f\u001a\u001d\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b!\u0012\b\b\u0018\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\u001a0 2\u000e\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030$2\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020&0$H\u0080\b\u00f8\u0001\u0000\"&\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\" \u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b0\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0006\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006'" }, d2 = { "JsonDeserializationNamesKey", "Lkotlinx/serialization/json/internal/DescriptorSchemaCache$Key;", "", "", "", "getJsonDeserializationNamesKey", "()Lkotlinx/serialization/json/internal/DescriptorSchemaCache$Key;", "JsonSerializationNamesKey", "", "getJsonSerializationNamesKey", "buildDeserializationNamesMap", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "json", "Lkotlinx/serialization/json/Json;", "deserializationNamesMap", "descriptor", "serializationNamesIndices", "strategy", "Lkotlinx/serialization/json/JsonNamingStrategy;", "(Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlinx/serialization/json/Json;Lkotlinx/serialization/json/JsonNamingStrategy;)[Ljava/lang/String;", "getJsonElementName", "index", "namingStrategy", "getJsonNameIndexSlowPath", "name", "decodeCaseInsensitive", "", "getJsonNameIndex", "getJsonNameIndexOrThrow", "suffix", "tryCoerceValue", "peekNull", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "consume", "peekString", "Lkotlin/Function0;", "onEnumCoercing", "", "kotlinx-serialization-json" })
@SourceDebugExtension({ "SMAP\nJsonNamesMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsonNamesMap.kt\nkotlinx/serialization/json/internal/JsonNamesMapKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,152:1\n808#2,11:153\n13346#3,2:164\n1#4:166\n*S KotlinDebug\n*F\n+ 1 JsonNamesMap.kt\nkotlinx/serialization/json/internal/JsonNamesMapKt\n*L\n35#1:153,11\n35#1:164,2\n*E\n" })
public final class JsonNamesMapKt
{
    @NotNull
    private static final DescriptorSchemaCache.Key<Map<String, Integer>> JsonDeserializationNamesKey;
    @NotNull
    private static final DescriptorSchemaCache.Key<String[]> JsonSerializationNamesKey;
    
    @NotNull
    public static final DescriptorSchemaCache.Key<Map<String, Integer>> getJsonDeserializationNamesKey() {
        return JsonNamesMapKt.JsonDeserializationNamesKey;
    }
    
    @NotNull
    public static final DescriptorSchemaCache.Key<String[]> getJsonSerializationNamesKey() {
        return JsonNamesMapKt.JsonSerializationNamesKey;
    }
    
    private static final Map<String, Integer> buildDeserializationNamesMap(final SerialDescriptor $this$buildDeserializationNamesMap, final Json json) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: invokespecial   java/util/LinkedHashMap.<init>:()V
        //     7: checkcast       Ljava/util/Map;
        //    10: astore_2        /* builder */
        //    11: aload_1         /* json */
        //    12: aload_0         /* $this$buildDeserializationNamesMap */
        //    13: invokestatic    kotlinx/serialization/json/internal/JsonNamesMapKt.decodeCaseInsensitive:(Lkotlinx/serialization/json/Json;Lkotlinx/serialization/descriptors/SerialDescriptor;)Z
        //    16: istore_3        /* useLowercaseEnums */
        //    17: aload_0         /* $this$buildDeserializationNamesMap */
        //    18: aload_1         /* json */
        //    19: invokestatic    kotlinx/serialization/json/internal/JsonNamesMapKt.namingStrategy:(Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlinx/serialization/json/Json;)Lkotlinx/serialization/json/JsonNamingStrategy;
        //    22: astore          strategyForClasses
        //    24: iconst_0       
        //    25: istore          i
        //    27: aload_0         /* $this$buildDeserializationNamesMap */
        //    28: invokeinterface kotlinx/serialization/descriptors/SerialDescriptor.getElementsCount:()I
        //    33: istore          6
        //    35: iload           i
        //    37: iload           6
        //    39: if_icmpge       317
        //    42: aload_0         /* $this$buildDeserializationNamesMap */
        //    43: iload           i
        //    45: invokeinterface kotlinx/serialization/descriptors/SerialDescriptor.getElementAnnotations:(I)Ljava/util/List;
        //    50: checkcast       Ljava/lang/Iterable;
        //    53: astore          $this$filterIsInstance$iv
        //    55: iconst_0       
        //    56: istore          $i$f$filterIsInstance
        //    58: aload           $this$filterIsInstance$iv
        //    60: astore          10
        //    62: new             Ljava/util/ArrayList;
        //    65: dup            
        //    66: invokespecial   java/util/ArrayList.<init>:()V
        //    69: checkcast       Ljava/util/Collection;
        //    72: astore          destination$iv$iv
        //    74: iconst_0       
        //    75: istore          $i$f$filterIsInstanceTo
        //    77: aload           $this$filterIsInstanceTo$iv$iv
        //    79: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    84: astore          13
        //    86: aload           13
        //    88: invokeinterface java/util/Iterator.hasNext:()Z
        //    93: ifeq            126
        //    96: aload           13
        //    98: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   103: astore          element$iv$iv
        //   105: aload           element$iv$iv
        //   107: instanceof      Lkotlinx/serialization/json/JsonNames;
        //   110: ifeq            86
        //   113: aload           destination$iv$iv
        //   115: aload           element$iv$iv
        //   117: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   122: pop            
        //   123: goto            86
        //   126: aload           destination$iv$iv
        //   128: checkcast       Ljava/util/List;
        //   131: nop            
        //   132: invokestatic    kotlin/collections/CollectionsKt.singleOrNull:(Ljava/util/List;)Ljava/lang/Object;
        //   135: checkcast       Lkotlinx/serialization/json/JsonNames;
        //   138: dup            
        //   139: ifnull          227
        //   142: invokeinterface kotlinx/serialization/json/JsonNames.names:()[Ljava/lang/String;
        //   147: dup            
        //   148: ifnull          227
        //   151: astore          $this$forEach$iv
        //   153: iconst_0       
        //   154: istore          $i$f$forEach
        //   156: iconst_0       
        //   157: istore          11
        //   159: aload           $this$forEach$iv
        //   161: arraylength    
        //   162: istore          12
        //   164: iload           11
        //   166: iload           12
        //   168: if_icmpge       223
        //   171: aload           $this$forEach$iv
        //   173: iload           11
        //   175: aaload         
        //   176: astore          element$iv
        //   178: aload           element$iv
        //   180: astore          name
        //   182: iconst_0       
        //   183: istore          $i$a$-forEach-JsonNamesMapKt$buildDeserializationNamesMap$1
        //   185: aload_2         /* builder */
        //   186: aload_0         /* $this$buildDeserializationNamesMap */
        //   187: iload_3         /* useLowercaseEnums */
        //   188: ifeq            208
        //   191: aload           name
        //   193: getstatic       java/util/Locale.ROOT:Ljava/util/Locale;
        //   196: invokevirtual   java/lang/String.toLowerCase:(Ljava/util/Locale;)Ljava/lang/String;
        //   199: dup            
        //   200: ldc             "toLowerCase(...)"
        //   202: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   205: goto            210
        //   208: aload           name
        //   210: iload           i
        //   212: invokestatic    kotlinx/serialization/json/internal/JsonNamesMapKt.buildDeserializationNamesMap$putOrThrow:(Ljava/util/Map;Lkotlinx/serialization/descriptors/SerialDescriptor;Ljava/lang/String;I)V
        //   215: nop            
        //   216: nop            
        //   217: iinc            11, 1
        //   220: goto            164
        //   223: nop            
        //   224: goto            229
        //   227: pop            
        //   228: nop            
        //   229: nop            
        //   230: iload_3         /* useLowercaseEnums */
        //   231: ifeq            257
        //   234: aload_0         /* $this$buildDeserializationNamesMap */
        //   235: iload           i
        //   237: invokeinterface kotlinx/serialization/descriptors/SerialDescriptor.getElementName:(I)Ljava/lang/String;
        //   242: getstatic       java/util/Locale.ROOT:Ljava/util/Locale;
        //   245: invokevirtual   java/lang/String.toLowerCase:(Ljava/util/Locale;)Ljava/lang/String;
        //   248: dup            
        //   249: ldc             "toLowerCase(...)"
        //   251: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   254: goto            284
        //   257: aload           strategyForClasses
        //   259: dup            
        //   260: ifnull          282
        //   263: aload_0         /* $this$buildDeserializationNamesMap */
        //   264: iload           i
        //   266: aload_0         /* $this$buildDeserializationNamesMap */
        //   267: iload           i
        //   269: invokeinterface kotlinx/serialization/descriptors/SerialDescriptor.getElementName:(I)Ljava/lang/String;
        //   274: invokeinterface kotlinx/serialization/json/JsonNamingStrategy.serialNameForJson:(Lkotlinx/serialization/descriptors/SerialDescriptor;ILjava/lang/String;)Ljava/lang/String;
        //   279: goto            284
        //   282: pop            
        //   283: aconst_null    
        //   284: astore          nameToPut
        //   286: aload           nameToPut
        //   288: dup            
        //   289: ifnull          309
        //   292: astore          it
        //   294: iconst_0       
        //   295: istore          $i$a$-let-JsonNamesMapKt$buildDeserializationNamesMap$2
        //   297: aload_2         /* builder */
        //   298: aload_0         /* $this$buildDeserializationNamesMap */
        //   299: aload           it
        //   301: iload           i
        //   303: invokestatic    kotlinx/serialization/json/internal/JsonNamesMapKt.buildDeserializationNamesMap$putOrThrow:(Ljava/util/Map;Lkotlinx/serialization/descriptors/SerialDescriptor;Ljava/lang/String;I)V
        //   306: goto            311
        //   309: pop            
        //   310: nop            
        //   311: iinc            i, 1
        //   314: goto            35
        //   317: aload_2         /* builder */
        //   318: astore          5
        //   320: aload           5
        //   322: invokeinterface java/util/Map.isEmpty:()Z
        //   327: ifeq            339
        //   330: iconst_0       
        //   331: istore          $i$a$-ifEmpty-JsonNamesMapKt$buildDeserializationNamesMap$3
        //   333: invokestatic    kotlin/collections/MapsKt.emptyMap:()Ljava/util/Map;
        //   336: goto            341
        //   339: aload           5
        //   341: areturn        
        //    Signature:
        //  (Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlinx/serialization/json/Json;)Ljava/util/Map<Ljava/lang/String;Ljava/lang/Integer;>;
        //    StackMapTable: 00 11 FF 00 23 00 07 07 00 61 07 00 67 07 00 59 01 07 00 69 01 01 00 00 FF 00 32 00 0E 07 00 61 07 00 67 07 00 59 01 07 00 69 01 01 00 07 00 6F 01 07 00 6F 07 00 74 01 07 00 7A 00 00 27 FF 00 25 00 0E 07 00 61 07 00 67 07 00 59 01 07 00 69 01 01 00 07 00 6F 07 00 96 01 01 01 07 00 04 00 00 FF 00 2B 00 10 07 00 61 07 00 67 07 00 59 01 07 00 69 01 01 00 07 00 6F 07 00 96 01 01 01 07 00 9E 07 00 9E 01 00 02 07 00 59 07 00 61 FF 00 01 00 10 07 00 61 07 00 67 07 00 59 01 07 00 69 01 01 00 07 00 6F 07 00 96 01 01 01 07 00 9E 07 00 9E 01 00 03 07 00 59 07 00 61 07 00 9E FF 00 0C 00 0E 07 00 61 07 00 67 07 00 59 01 07 00 69 01 01 00 07 00 6F 07 00 96 01 01 01 07 00 04 00 00 FF 00 03 00 0E 07 00 61 07 00 67 07 00 59 01 07 00 69 01 01 00 07 00 6F 01 07 00 6F 07 00 74 01 07 00 7A 00 01 07 00 04 FF 00 01 00 0E 07 00 61 07 00 67 07 00 59 01 07 00 69 01 01 00 07 00 6F 00 00 00 01 07 00 04 00 00 1B 58 07 00 69 41 07 00 9E FF 00 18 00 0E 07 00 61 07 00 67 07 00 59 01 07 00 69 01 01 07 00 9E 07 00 6F 00 00 00 01 07 00 04 00 01 07 00 9E 01 FF 00 05 00 07 07 00 61 07 00 67 07 00 59 01 07 00 69 01 01 00 00 FF 00 15 00 07 07 00 61 07 00 67 07 00 59 01 07 00 69 07 00 59 01 00 00 41 07 00 59
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final Map<String, Integer> deserializationNamesMap(@NotNull final Json $this$deserializationNamesMap, @NotNull final SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter($this$deserializationNamesMap, "<this>");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return JsonSchemaCacheKt.getSchemaCache($this$deserializationNamesMap).getOrPut(descriptor, JsonNamesMapKt.JsonDeserializationNamesKey, JsonNamesMapKt::deserializationNamesMap$lambda$3);
    }
    
    @NotNull
    public static final String[] serializationNamesIndices(@NotNull final SerialDescriptor $this$serializationNamesIndices, @NotNull final Json json, @NotNull final JsonNamingStrategy strategy) {
        Intrinsics.checkNotNullParameter($this$serializationNamesIndices, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        return JsonSchemaCacheKt.getSchemaCache(json).getOrPut($this$serializationNamesIndices, JsonNamesMapKt.JsonSerializationNamesKey, JsonNamesMapKt::serializationNamesIndices$lambda$4);
    }
    
    @NotNull
    public static final String getJsonElementName(@NotNull final SerialDescriptor $this$getJsonElementName, @NotNull final Json json, final int index) {
        Intrinsics.checkNotNullParameter($this$getJsonElementName, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        final JsonNamingStrategy strategy = namingStrategy($this$getJsonElementName, json);
        return (strategy == null) ? $this$getJsonElementName.getElementName(index) : serializationNamesIndices($this$getJsonElementName, json, strategy)[index];
    }
    
    @Nullable
    public static final JsonNamingStrategy namingStrategy(@NotNull final SerialDescriptor $this$namingStrategy, @NotNull final Json json) {
        Intrinsics.checkNotNullParameter($this$namingStrategy, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        return Intrinsics.areEqual($this$namingStrategy.getKind(), StructureKind.CLASS.INSTANCE) ? json.getConfiguration().getNamingStrategy() : null;
    }
    
    private static final int getJsonNameIndexSlowPath(final SerialDescriptor $this$getJsonNameIndexSlowPath, final Json json, final String name) {
        final Integer n = deserializationNamesMap(json, $this$getJsonNameIndexSlowPath).get(name);
        return (n != null) ? n : -3;
    }
    
    private static final boolean decodeCaseInsensitive(final Json $this$decodeCaseInsensitive, final SerialDescriptor descriptor) {
        return $this$decodeCaseInsensitive.getConfiguration().getDecodeEnumsCaseInsensitive() && Intrinsics.areEqual(descriptor.getKind(), SerialKind.ENUM.INSTANCE);
    }
    
    public static final int getJsonNameIndex(@NotNull final SerialDescriptor $this$getJsonNameIndex, @NotNull final Json json, @NotNull final String name) {
        Intrinsics.checkNotNullParameter($this$getJsonNameIndex, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(name, "name");
        if (decodeCaseInsensitive(json, $this$getJsonNameIndex)) {
            final String lowerCase = name.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return getJsonNameIndexSlowPath($this$getJsonNameIndex, json, lowerCase);
        }
        final JsonNamingStrategy strategy = namingStrategy($this$getJsonNameIndex, json);
        if (strategy != null) {
            return getJsonNameIndexSlowPath($this$getJsonNameIndex, json, name);
        }
        final int index = $this$getJsonNameIndex.getElementIndex(name);
        if (index != -3) {
            return index;
        }
        if (!json.getConfiguration().getUseAlternativeNames()) {
            return index;
        }
        return getJsonNameIndexSlowPath($this$getJsonNameIndex, json, name);
    }
    
    public static final int getJsonNameIndexOrThrow(@NotNull final SerialDescriptor $this$getJsonNameIndexOrThrow, @NotNull final Json json, @NotNull final String name, @NotNull final String suffix) {
        Intrinsics.checkNotNullParameter($this$getJsonNameIndexOrThrow, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        final int index = getJsonNameIndex($this$getJsonNameIndexOrThrow, json, name);
        if (index == -3) {
            throw new SerializationException($this$getJsonNameIndexOrThrow.getSerialName() + " does not contain element with name '" + name + '\'' + suffix);
        }
        return index;
    }
    
    public static final boolean tryCoerceValue(@NotNull final Json $this$tryCoerceValue, @NotNull final SerialDescriptor descriptor, final int index, @NotNull final Function1<? super Boolean, Boolean> peekNull, @NotNull final Function0<String> peekString, @NotNull final Function0<Unit> onEnumCoercing) {
        Intrinsics.checkNotNullParameter($this$tryCoerceValue, "<this>");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(peekNull, "peekNull");
        Intrinsics.checkNotNullParameter(peekString, "peekString");
        Intrinsics.checkNotNullParameter(onEnumCoercing, "onEnumCoercing");
        final int $i$f$tryCoerceValue = 0;
        final boolean isOptional = descriptor.isElementOptional(index);
        final SerialDescriptor elementDescriptor = descriptor.getElementDescriptor(index);
        if (isOptional && !elementDescriptor.isNullable() && peekNull.invoke(true)) {
            return true;
        }
        if (Intrinsics.areEqual(elementDescriptor.getKind(), SerialKind.ENUM.INSTANCE)) {
            if (elementDescriptor.isNullable() && peekNull.invoke(false)) {
                return false;
            }
            final String s = peekString.invoke();
            if (s == null) {
                return false;
            }
            final String enumValue = s;
            final int enumIndex = getJsonNameIndex(elementDescriptor, $this$tryCoerceValue, enumValue);
            final boolean coerceToNull = !$this$tryCoerceValue.getConfiguration().getExplicitNulls() && elementDescriptor.isNullable();
            if (enumIndex == -3 && (isOptional || coerceToNull)) {
                onEnumCoercing.invoke();
                return true;
            }
        }
        return false;
    }
    
    private static final void buildDeserializationNamesMap$putOrThrow(final Map<String, Integer> $this$buildDeserializationNamesMap_u24putOrThrow, final SerialDescriptor $this_buildDeserializationNamesMap, final String name, final int index) {
        final String entity = Intrinsics.areEqual($this_buildDeserializationNamesMap.getKind(), SerialKind.ENUM.INSTANCE) ? "enum value" : "property";
        if ($this$buildDeserializationNamesMap_u24putOrThrow.containsKey(name)) {
            throw new JsonException("The suggested name '" + name + "' for " + entity + ' ' + $this_buildDeserializationNamesMap.getElementName(index) + " is already one of the names for " + entity + ' ' + $this_buildDeserializationNamesMap.getElementName(MapsKt__MapsKt.getValue((Map<String, ? extends Number>)$this$buildDeserializationNamesMap_u24putOrThrow, name).intValue()) + " in " + $this_buildDeserializationNamesMap);
        }
        $this$buildDeserializationNamesMap_u24putOrThrow.put(name, index);
    }
    
    private static final Map deserializationNamesMap$lambda$3(final SerialDescriptor $descriptor, final Json $this_deserializationNamesMap) {
        Intrinsics.checkNotNullParameter($descriptor, "$descriptor");
        Intrinsics.checkNotNullParameter($this_deserializationNamesMap, "$this_deserializationNamesMap");
        return buildDeserializationNamesMap($descriptor, $this_deserializationNamesMap);
    }
    
    private static final String[] serializationNamesIndices$lambda$4(final SerialDescriptor $this_serializationNamesIndices, final JsonNamingStrategy $strategy) {
        Intrinsics.checkNotNullParameter($this_serializationNamesIndices, "$this_serializationNamesIndices");
        Intrinsics.checkNotNullParameter($strategy, "$strategy");
        int i = 0;
        final int elementsCount = $this_serializationNamesIndices.getElementsCount();
        final String[] array = new String[elementsCount];
        while (i < elementsCount) {
            final int n = i;
            final String[] array2 = array;
            final int n2 = n;
            final String baseName = $this_serializationNamesIndices.getElementName(n);
            array2[n2] = $strategy.serialNameForJson($this_serializationNamesIndices, n, baseName);
            ++i;
        }
        return array;
    }
    
    static {
        JsonDeserializationNamesKey = new DescriptorSchemaCache.Key<Map<String, Integer>>();
        JsonSerializationNamesKey = new DescriptorSchemaCache.Key<String[]>();
    }
}
