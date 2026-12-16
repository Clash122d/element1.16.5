// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json;

import kotlin.jvm.JvmName;
import java.util.Collection;
import kotlinx.serialization.ExperimentalSerializationApi;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000L\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0004\n\u0002\u0010\u0001\n\u0002\b\u0006\n\u0002\u0010\u001e\n\u0002\b\u0004\u001a2\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\b\u00f8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001\u001a2\u0010\u0007\u001a\u00020\b2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\b\u00f8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001\u001a-\u0010\n\u001a\u0004\u0018\u00010\u000b*\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a-\u0010\u000e\u001a\u0004\u0018\u00010\u000b*\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a#\u0010\u000f\u001a\u0004\u0018\u00010\u000b*\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u0012\u001a\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u000b*\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0013\u001a\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u000b*\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\r\u001a \u0010\u000f\u001a\u0004\u0018\u00010\u000b*\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0014H\u0007\u001a\u0019\u0010\u0015\u001a\u00020\u0011*\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u0016\u001a\u0014\u0010\u0015\u001a\u00020\u0011*\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0013\u001a\u0014\u0010\u0015\u001a\u00020\u0011*\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\r\u001a\u0016\u0010\u0015\u001a\u00020\u0011*\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0014H\u0007\u001a#\u0010\u0017\u001a\u00020\u0011*\u00020\t2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a#\u0010\u0018\u001a\u00020\u0011*\u00020\t2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a!\u0010\u0019\u001a\u00020\u0011*\u00020\t2\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u001bH\u0007¢\u0006\u0002\b\u001c\u001a!\u0010\u0019\u001a\u00020\u0011*\u00020\t2\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u001bH\u0007¢\u0006\u0002\b\u001d\u001a!\u0010\u0019\u001a\u00020\u0011*\u00020\t2\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u001bH\u0007¢\u0006\u0002\b\u001e\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001f" }, d2 = { "buildJsonObject", "Lkotlinx/serialization/json/JsonObject;", "builderAction", "Lkotlin/Function1;", "Lkotlinx/serialization/json/JsonObjectBuilder;", "", "Lkotlin/ExtensionFunctionType;", "buildJsonArray", "Lkotlinx/serialization/json/JsonArray;", "Lkotlinx/serialization/json/JsonArrayBuilder;", "putJsonObject", "Lkotlinx/serialization/json/JsonElement;", "key", "", "putJsonArray", "put", "value", "", "(Lkotlinx/serialization/json/JsonObjectBuilder;Ljava/lang/String;Ljava/lang/Boolean;)Lkotlinx/serialization/json/JsonElement;", "", "", "add", "(Lkotlinx/serialization/json/JsonArrayBuilder;Ljava/lang/Boolean;)Z", "addJsonObject", "addJsonArray", "addAll", "values", "", "addAllStrings", "addAllBooleans", "addAllNumbers", "kotlinx-serialization-json" })
@SourceDebugExtension({ "SMAP\nJsonElementBuilders.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,231:1\n29#1,3:232\n52#1,3:235\n29#1,3:238\n52#1,3:241\n1557#2:244\n1628#2,3:245\n1557#2:248\n1628#2,3:249\n1557#2:252\n1628#2,3:253\n*S KotlinDebug\n*F\n+ 1 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n82#1:232,3\n90#1:235,3\n189#1:238,3\n197#1:241,3\n207#1:244\n207#1:245,3\n217#1:248\n217#1:249,3\n227#1:252\n227#1:253,3\n*E\n" })
public final class JsonElementBuildersKt
{
    @NotNull
    public static final JsonObject buildJsonObject(@NotNull final Function1<? super JsonObjectBuilder, Unit> builderAction) {
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        final int $i$f$buildJsonObject = 0;
        final JsonObjectBuilder builder = new JsonObjectBuilder();
        builderAction.invoke(builder);
        return builder.build();
    }
    
    @NotNull
    public static final JsonArray buildJsonArray(@NotNull final Function1<? super JsonArrayBuilder, Unit> builderAction) {
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        final int $i$f$buildJsonArray = 0;
        final JsonArrayBuilder builder = new JsonArrayBuilder();
        builderAction.invoke(builder);
        return builder.build();
    }
    
    @Nullable
    public static final JsonElement putJsonObject(@NotNull final JsonObjectBuilder $this$putJsonObject, @NotNull final String key, @NotNull final Function1<? super JsonObjectBuilder, Unit> builderAction) {
        Intrinsics.checkNotNullParameter($this$putJsonObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        final int $i$f$buildJsonObject = 0;
        final JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        builderAction.invoke(builder$iv);
        return $this$putJsonObject.put(key, builder$iv.build());
    }
    
    @Nullable
    public static final JsonElement putJsonArray(@NotNull final JsonObjectBuilder $this$putJsonArray, @NotNull final String key, @NotNull final Function1<? super JsonArrayBuilder, Unit> builderAction) {
        Intrinsics.checkNotNullParameter($this$putJsonArray, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        final int $i$f$buildJsonArray = 0;
        final JsonArrayBuilder builder$iv = new JsonArrayBuilder();
        builderAction.invoke(builder$iv);
        return $this$putJsonArray.put(key, builder$iv.build());
    }
    
    @Nullable
    public static final JsonElement put(@NotNull final JsonObjectBuilder $this$put, @NotNull final String key, @Nullable final Boolean value) {
        Intrinsics.checkNotNullParameter($this$put, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        return $this$put.put(key, JsonElementKt.JsonPrimitive(value));
    }
    
    @Nullable
    public static final JsonElement put(@NotNull final JsonObjectBuilder $this$put, @NotNull final String key, @Nullable final Number value) {
        Intrinsics.checkNotNullParameter($this$put, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        return $this$put.put(key, JsonElementKt.JsonPrimitive(value));
    }
    
    @Nullable
    public static final JsonElement put(@NotNull final JsonObjectBuilder $this$put, @NotNull final String key, @Nullable final String value) {
        Intrinsics.checkNotNullParameter($this$put, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        return $this$put.put(key, JsonElementKt.JsonPrimitive(value));
    }
    
    @ExperimentalSerializationApi
    @Nullable
    public static final JsonElement put(@NotNull final JsonObjectBuilder $this$put, @NotNull final String key, @Nullable final Void value) {
        Intrinsics.checkNotNullParameter($this$put, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        return $this$put.put(key, JsonNull.INSTANCE);
    }
    
    public static final boolean add(@NotNull final JsonArrayBuilder $this$add, @Nullable final Boolean value) {
        Intrinsics.checkNotNullParameter($this$add, "<this>");
        return $this$add.add(JsonElementKt.JsonPrimitive(value));
    }
    
    public static final boolean add(@NotNull final JsonArrayBuilder $this$add, @Nullable final Number value) {
        Intrinsics.checkNotNullParameter($this$add, "<this>");
        return $this$add.add(JsonElementKt.JsonPrimitive(value));
    }
    
    public static final boolean add(@NotNull final JsonArrayBuilder $this$add, @Nullable final String value) {
        Intrinsics.checkNotNullParameter($this$add, "<this>");
        return $this$add.add(JsonElementKt.JsonPrimitive(value));
    }
    
    @ExperimentalSerializationApi
    public static final boolean add(@NotNull final JsonArrayBuilder $this$add, @Nullable final Void value) {
        Intrinsics.checkNotNullParameter($this$add, "<this>");
        return $this$add.add(JsonNull.INSTANCE);
    }
    
    public static final boolean addJsonObject(@NotNull final JsonArrayBuilder $this$addJsonObject, @NotNull final Function1<? super JsonObjectBuilder, Unit> builderAction) {
        Intrinsics.checkNotNullParameter($this$addJsonObject, "<this>");
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        final int $i$f$buildJsonObject = 0;
        final JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        builderAction.invoke(builder$iv);
        return $this$addJsonObject.add(builder$iv.build());
    }
    
    public static final boolean addJsonArray(@NotNull final JsonArrayBuilder $this$addJsonArray, @NotNull final Function1<? super JsonArrayBuilder, Unit> builderAction) {
        Intrinsics.checkNotNullParameter($this$addJsonArray, "<this>");
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        final int $i$f$buildJsonArray = 0;
        final JsonArrayBuilder builder$iv = new JsonArrayBuilder();
        builderAction.invoke(builder$iv);
        return $this$addJsonArray.add(builder$iv.build());
    }
    
    @ExperimentalSerializationApi
    @JvmName(name = "addAllStrings")
    public static final boolean addAllStrings(@NotNull final JsonArrayBuilder $this$addAll, @NotNull final Collection<String> values) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* values */
        //     7: ldc             "values"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* $this$addAll */
        //    13: aload_1         /* values */
        //    14: checkcast       Ljava/lang/Iterable;
        //    17: astore_2       
        //    18: astore          11
        //    20: iconst_0       
        //    21: istore_3        /* $i$f$map */
        //    22: aload_2         /* $this$map$iv */
        //    23: astore          4
        //    25: new             Ljava/util/ArrayList;
        //    28: dup            
        //    29: aload_2         /* $this$map$iv */
        //    30: bipush          10
        //    32: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    35: invokespecial   java/util/ArrayList.<init>:(I)V
        //    38: checkcast       Ljava/util/Collection;
        //    41: astore          destination$iv$iv
        //    43: iconst_0       
        //    44: istore          $i$f$mapTo
        //    46: aload           $this$mapTo$iv$iv
        //    48: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    53: astore          7
        //    55: aload           7
        //    57: invokeinterface java/util/Iterator.hasNext:()Z
        //    62: ifeq            105
        //    65: aload           7
        //    67: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    72: astore          item$iv$iv
        //    74: aload           destination$iv$iv
        //    76: aload           item$iv$iv
        //    78: checkcast       Ljava/lang/String;
        //    81: astore          9
        //    83: astore          12
        //    85: iconst_0       
        //    86: istore          $i$a$-map-JsonElementBuildersKt$addAll$1
        //    88: aload           p0
        //    90: invokestatic    kotlinx/serialization/json/JsonElementKt.JsonPrimitive:(Ljava/lang/String;)Lkotlinx/serialization/json/JsonPrimitive;
        //    93: aload           12
        //    95: swap           
        //    96: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   101: pop            
        //   102: goto            55
        //   105: aload           destination$iv$iv
        //   107: checkcast       Ljava/util/List;
        //   110: nop            
        //   111: aload           11
        //   113: swap           
        //   114: checkcast       Ljava/util/Collection;
        //   117: invokevirtual   kotlinx/serialization/json/JsonArrayBuilder.addAll:(Ljava/util/Collection;)Z
        //   120: ireturn        
        //    Signature:
        //  (Lkotlinx/serialization/json/JsonArrayBuilder;Ljava/util/Collection<Ljava/lang/String;>;)Z
        //    StackMapTable: 00 02 FF 00 37 00 0C 07 00 4E 07 00 9D 07 00 90 01 07 00 90 07 00 9D 01 07 00 A3 00 00 00 07 00 4E 00 00 31
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @ExperimentalSerializationApi
    @JvmName(name = "addAllBooleans")
    public static final boolean addAllBooleans(@NotNull final JsonArrayBuilder $this$addAll, @NotNull final Collection<Boolean> values) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* values */
        //     7: ldc             "values"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* $this$addAll */
        //    13: aload_1         /* values */
        //    14: checkcast       Ljava/lang/Iterable;
        //    17: astore_2       
        //    18: astore          11
        //    20: iconst_0       
        //    21: istore_3        /* $i$f$map */
        //    22: aload_2         /* $this$map$iv */
        //    23: astore          4
        //    25: new             Ljava/util/ArrayList;
        //    28: dup            
        //    29: aload_2         /* $this$map$iv */
        //    30: bipush          10
        //    32: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    35: invokespecial   java/util/ArrayList.<init>:(I)V
        //    38: checkcast       Ljava/util/Collection;
        //    41: astore          destination$iv$iv
        //    43: iconst_0       
        //    44: istore          $i$f$mapTo
        //    46: aload           $this$mapTo$iv$iv
        //    48: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    53: astore          7
        //    55: aload           7
        //    57: invokeinterface java/util/Iterator.hasNext:()Z
        //    62: ifeq            105
        //    65: aload           7
        //    67: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    72: astore          item$iv$iv
        //    74: aload           destination$iv$iv
        //    76: aload           item$iv$iv
        //    78: checkcast       Ljava/lang/Boolean;
        //    81: astore          9
        //    83: astore          12
        //    85: iconst_0       
        //    86: istore          $i$a$-map-JsonElementBuildersKt$addAll$2
        //    88: aload           p0
        //    90: invokestatic    kotlinx/serialization/json/JsonElementKt.JsonPrimitive:(Ljava/lang/Boolean;)Lkotlinx/serialization/json/JsonPrimitive;
        //    93: aload           12
        //    95: swap           
        //    96: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   101: pop            
        //   102: goto            55
        //   105: aload           destination$iv$iv
        //   107: checkcast       Ljava/util/List;
        //   110: nop            
        //   111: aload           11
        //   113: swap           
        //   114: checkcast       Ljava/util/Collection;
        //   117: invokevirtual   kotlinx/serialization/json/JsonArrayBuilder.addAll:(Ljava/util/Collection;)Z
        //   120: ireturn        
        //    Signature:
        //  (Lkotlinx/serialization/json/JsonArrayBuilder;Ljava/util/Collection<Ljava/lang/Boolean;>;)Z
        //    StackMapTable: 00 02 FF 00 37 00 0C 07 00 4E 07 00 9D 07 00 90 01 07 00 90 07 00 9D 01 07 00 A3 00 00 00 07 00 4E 00 00 31
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @ExperimentalSerializationApi
    @JvmName(name = "addAllNumbers")
    public static final boolean addAllNumbers(@NotNull final JsonArrayBuilder $this$addAll, @NotNull final Collection<? extends Number> values) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* values */
        //     7: ldc             "values"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* $this$addAll */
        //    13: aload_1         /* values */
        //    14: checkcast       Ljava/lang/Iterable;
        //    17: astore_2       
        //    18: astore          11
        //    20: iconst_0       
        //    21: istore_3        /* $i$f$map */
        //    22: aload_2         /* $this$map$iv */
        //    23: astore          4
        //    25: new             Ljava/util/ArrayList;
        //    28: dup            
        //    29: aload_2         /* $this$map$iv */
        //    30: bipush          10
        //    32: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    35: invokespecial   java/util/ArrayList.<init>:(I)V
        //    38: checkcast       Ljava/util/Collection;
        //    41: astore          destination$iv$iv
        //    43: iconst_0       
        //    44: istore          $i$f$mapTo
        //    46: aload           $this$mapTo$iv$iv
        //    48: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    53: astore          7
        //    55: aload           7
        //    57: invokeinterface java/util/Iterator.hasNext:()Z
        //    62: ifeq            105
        //    65: aload           7
        //    67: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    72: astore          item$iv$iv
        //    74: aload           destination$iv$iv
        //    76: aload           item$iv$iv
        //    78: checkcast       Ljava/lang/Number;
        //    81: astore          9
        //    83: astore          12
        //    85: iconst_0       
        //    86: istore          $i$a$-map-JsonElementBuildersKt$addAll$3
        //    88: aload           p0
        //    90: invokestatic    kotlinx/serialization/json/JsonElementKt.JsonPrimitive:(Ljava/lang/Number;)Lkotlinx/serialization/json/JsonPrimitive;
        //    93: aload           12
        //    95: swap           
        //    96: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   101: pop            
        //   102: goto            55
        //   105: aload           destination$iv$iv
        //   107: checkcast       Ljava/util/List;
        //   110: nop            
        //   111: aload           11
        //   113: swap           
        //   114: checkcast       Ljava/util/Collection;
        //   117: invokevirtual   kotlinx/serialization/json/JsonArrayBuilder.addAll:(Ljava/util/Collection;)Z
        //   120: ireturn        
        //    Signature:
        //  (Lkotlinx/serialization/json/JsonArrayBuilder;Ljava/util/Collection<+Ljava/lang/Number;>;)Z
        //    StackMapTable: 00 02 FF 00 37 00 0C 07 00 4E 07 00 9D 07 00 90 01 07 00 90 07 00 9D 01 07 00 A3 00 00 00 07 00 4E 00 00 31
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
