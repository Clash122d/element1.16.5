// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nAttributeArrayOwner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AttributeArrayOwner.kt\norg/jetbrains/kotlin/util/AttributeArrayOwner\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,97:1\n1567#2:98\n1598#2,3:99\n295#2,2:102\n1601#2:104\n*S KotlinDebug\n*F\n+ 1 AttributeArrayOwner.kt\norg/jetbrains/kotlin/util/AttributeArrayOwner\n*L\n70#1:98\n70#1:99,3\n71#1:102,2\n70#1:104\n*E\n" })
public abstract class AttributeArrayOwner<K, T> extends AbstractArrayMapOwner<K, T>
{
    @NotNull
    private ArrayMap<T> arrayMap;
    
    protected AttributeArrayOwner(@NotNull final ArrayMap<T> arrayMap) {
        Intrinsics.checkNotNullParameter(arrayMap, "arrayMap");
        this.arrayMap = arrayMap;
    }
    
    @NotNull
    @Override
    protected final ArrayMap<T> getArrayMap() {
        return this.arrayMap;
    }
    
    public AttributeArrayOwner() {
        final EmptyArrayMap instance = EmptyArrayMap.INSTANCE;
        Intrinsics.checkNotNull(instance, "null cannot be cast to non-null type org.jetbrains.kotlin.util.ArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
        this(instance);
    }
    
    @Override
    protected final void registerComponent(@NotNull final String keyQualifiedName, @NotNull final T value) {
        Intrinsics.checkNotNullParameter(keyQualifiedName, "keyQualifiedName");
        Intrinsics.checkNotNullParameter(value, "value");
        final int id = this.getTypeRegistry().getId(keyQualifiedName);
        switch (this.arrayMap.getSize()) {
            case 0: {
                final ArrayMap map = this.arrayMap;
                if (!(map instanceof EmptyArrayMap)) {
                    throw new IllegalStateException(this.buildDiagnosticMessage(map, 0, "EmptyArrayMap"));
                }
                this.arrayMap = new OneElementArrayMap<T>(value, id);
                return;
            }
            case 1: {
                final ArrayMap mapSnapshot = this.arrayMap;
                OneElementArrayMap oneElementArrayMap;
                try {
                    Intrinsics.checkNotNull(mapSnapshot, "null cannot be cast to non-null type org.jetbrains.kotlin.util.OneElementArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
                    oneElementArrayMap = (OneElementArrayMap)mapSnapshot;
                }
                catch (final ClassCastException e) {
                    throw new IllegalStateException(this.buildDiagnosticMessage(mapSnapshot, 1, "OneElementArrayMap"), e);
                }
                final OneElementArrayMap map2 = oneElementArrayMap;
                if (map2.getIndex() == id) {
                    this.arrayMap = new OneElementArrayMap<T>(value, id);
                    return;
                }
                (this.arrayMap = new ArrayMapImpl<T>()).set(map2.getIndex(), map2.getValue());
                break;
            }
        }
        this.arrayMap.set(id, value);
    }
    
    private final String buildDiagnosticMessage(final ArrayMap<T> map, final int expectedSize, final String expectedImplementation) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: invokespecial   java/lang/StringBuilder.<init>:()V
        //     7: astore          4
        //     9: aload           4
        //    11: astore          $this$buildDiagnosticMessage_u24lambda_u243
        //    13: iconst_0       
        //    14: istore          $i$a$-buildString-AttributeArrayOwner$buildDiagnosticMessage$1
        //    16: aload           $this$buildDiagnosticMessage_u24lambda_u243
        //    18: new             Ljava/lang/StringBuilder;
        //    21: dup            
        //    22: invokespecial   java/lang/StringBuilder.<init>:()V
        //    25: ldc             "Race condition happened, the size of ArrayMap is "
        //    27: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    30: iload_2         /* expectedSize */
        //    31: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //    34: ldc             " but it isn't an `"
        //    36: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    39: aload_3         /* expectedImplementation */
        //    40: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    43: bipush          96
        //    45: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //    48: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    51: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    54: bipush          10
        //    56: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //    59: pop            
        //    60: aload           $this$buildDiagnosticMessage_u24lambda_u243
        //    62: new             Ljava/lang/StringBuilder;
        //    65: dup            
        //    66: invokespecial   java/lang/StringBuilder.<init>:()V
        //    69: ldc             "Type: "
        //    71: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    74: aload_1         /* map */
        //    75: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    78: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    81: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    84: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    87: bipush          10
        //    89: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //    92: pop            
        //    93: new             Ljava/lang/StringBuilder;
        //    96: dup            
        //    97: invokespecial   java/lang/StringBuilder.<init>:()V
        //   100: astore          7
        //   102: aload           7
        //   104: astore          $this$buildDiagnosticMessage_u24lambda_u243_u24lambda_u242
        //   106: iconst_0       
        //   107: istore          $i$a$-buildString-AttributeArrayOwner$buildDiagnosticMessage$1$content$1
        //   109: aload_0         /* this */
        //   110: invokevirtual   kotlin/reflect/jvm/internal/impl/util/AttributeArrayOwner.getTypeRegistry:()Lkotlin/reflect/jvm/internal/impl/util/TypeRegistry;
        //   113: invokevirtual   kotlin/reflect/jvm/internal/impl/util/TypeRegistry.allValuesThreadUnsafeForRendering:()Ljava/util/Map;
        //   116: astore          services
        //   118: aload           $this$buildDiagnosticMessage_u24lambda_u243_u24lambda_u242
        //   120: ldc             "["
        //   122: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   125: bipush          10
        //   127: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   130: pop            
        //   131: aload_1         /* map */
        //   132: checkcast       Ljava/lang/Iterable;
        //   135: astore          $this$mapIndexed$iv
        //   137: iconst_0       
        //   138: istore          $i$f$mapIndexed
        //   140: aload           $this$mapIndexed$iv
        //   142: astore          13
        //   144: new             Ljava/util/ArrayList;
        //   147: dup            
        //   148: aload           $this$mapIndexed$iv
        //   150: bipush          10
        //   152: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   155: invokespecial   java/util/ArrayList.<init>:(I)V
        //   158: checkcast       Ljava/util/Collection;
        //   161: astore          destination$iv$iv
        //   163: iconst_0       
        //   164: istore          $i$f$mapIndexedTo
        //   166: iconst_0       
        //   167: istore          index$iv$iv
        //   169: aload           $this$mapIndexedTo$iv$iv
        //   171: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   176: astore          17
        //   178: aload           17
        //   180: invokeinterface java/util/Iterator.hasNext:()Z
        //   185: ifeq            380
        //   188: aload           17
        //   190: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   195: astore          item$iv$iv
        //   197: aload           destination$iv$iv
        //   199: iload           index$iv$iv
        //   201: iinc            index$iv$iv, 1
        //   204: istore          19
        //   206: iload           19
        //   208: ifge            214
        //   211: invokestatic    kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //   214: iload           19
        //   216: aload           item$iv$iv
        //   218: astore          20
        //   220: istore          21
        //   222: astore          22
        //   224: iconst_0       
        //   225: istore          $i$a$-mapIndexed-AttributeArrayOwner$buildDiagnosticMessage$1$content$1$1
        //   227: aload           services
        //   229: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   234: checkcast       Ljava/lang/Iterable;
        //   237: astore          $this$firstOrNull$iv
        //   239: iconst_0       
        //   240: istore          $i$f$firstOrNull
        //   242: aload           $this$firstOrNull$iv
        //   244: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   249: astore          26
        //   251: aload           26
        //   253: invokeinterface java/util/Iterator.hasNext:()Z
        //   258: ifeq            311
        //   261: aload           26
        //   263: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   268: astore          element$iv
        //   270: aload           element$iv
        //   272: checkcast       Ljava/util/Map$Entry;
        //   275: astore          it
        //   277: iconst_0       
        //   278: istore          $i$a$-firstOrNull-AttributeArrayOwner$buildDiagnosticMessage$1$content$1$1$service$1
        //   280: aload           it
        //   282: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   287: checkcast       Ljava/lang/Number;
        //   290: invokevirtual   java/lang/Number.intValue:()I
        //   293: iload           index
        //   295: if_icmpne       302
        //   298: iconst_1       
        //   299: goto            303
        //   302: iconst_0       
        //   303: ifeq            251
        //   306: aload           element$iv
        //   308: goto            312
        //   311: aconst_null    
        //   312: checkcast       Ljava/util/Map$Entry;
        //   315: astore          service
        //   317: aload           $this$buildDiagnosticMessage_u24lambda_u243_u24lambda_u242
        //   319: new             Ljava/lang/StringBuilder;
        //   322: dup            
        //   323: invokespecial   java/lang/StringBuilder.<init>:()V
        //   326: ldc             "  "
        //   328: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   331: aload           service
        //   333: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   336: bipush          91
        //   338: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   341: iload           index
        //   343: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   346: ldc             "]: "
        //   348: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   351: aload           value
        //   353: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   356: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   359: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   362: bipush          10
        //   364: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   367: nop            
        //   368: aload           22
        //   370: swap           
        //   371: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   376: pop            
        //   377: goto            178
        //   380: aload           destination$iv$iv
        //   382: checkcast       Ljava/util/List;
        //   385: nop            
        //   386: pop            
        //   387: aload           $this$buildDiagnosticMessage_u24lambda_u243_u24lambda_u242
        //   389: ldc             "]"
        //   391: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   394: bipush          10
        //   396: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   399: pop            
        //   400: nop            
        //   401: aload           7
        //   403: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   406: astore          content
        //   408: aload           $this$buildDiagnosticMessage_u24lambda_u243
        //   410: new             Ljava/lang/StringBuilder;
        //   413: dup            
        //   414: invokespecial   java/lang/StringBuilder.<init>:()V
        //   417: ldc             "Content: "
        //   419: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   422: aload           content
        //   424: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   427: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   430: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   433: bipush          10
        //   435: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   438: pop            
        //   439: nop            
        //   440: aload           4
        //   442: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   445: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/util/ArrayMap<TT;>;ILjava/lang/String;)Ljava/lang/String;
        //    StackMapTable: 00 08 FF 00 B2 00 12 00 00 00 00 07 00 80 07 00 80 00 07 00 80 07 00 80 00 07 00 0D 00 00 00 07 00 B1 00 01 07 00 B7 00 00 FF 00 23 00 14 00 00 00 00 07 00 80 07 00 80 00 07 00 80 07 00 80 00 07 00 0D 00 00 00 07 00 B1 00 01 07 00 B7 07 00 4D 01 00 01 07 00 B1 FF 00 24 00 1B 00 00 00 00 07 00 80 07 00 80 00 07 00 80 07 00 80 00 07 00 0D 00 00 00 07 00 B1 00 01 07 00 B7 00 00 07 00 4D 01 07 00 B1 00 00 00 07 00 B7 00 00 FC 00 32 07 00 4D 40 01 FF 00 07 00 17 00 00 00 00 07 00 80 07 00 80 00 07 00 80 07 00 80 00 07 00 0D 00 00 00 07 00 B1 00 01 07 00 B7 00 00 07 00 4D 01 07 00 B1 00 00 40 07 00 4D FF 00 43 00 0F 00 00 00 00 07 00 80 07 00 80 00 07 00 80 07 00 80 00 00 00 00 00 07 00 B1 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
