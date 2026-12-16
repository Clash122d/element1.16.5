// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.serialization.SerializerExtensionProtocol;

@SourceDebugExtension({ "SMAP\nBuiltInSerializerProtocol.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BuiltInSerializerProtocol.kt\norg/jetbrains/kotlin/serialization/deserialization/builtins/BuiltInSerializerProtocol\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,46:1\n1#2:47\n*E\n" })
public final class BuiltInSerializerProtocol extends SerializerExtensionProtocol
{
    @NotNull
    public static final BuiltInSerializerProtocol INSTANCE;
    
    private BuiltInSerializerProtocol() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokestatic    kotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite.newInstance:()Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;
        //     4: astore_1       
        //     5: aload_1        
        //     6: astore_2       
        //     7: astore          4
        //     9: iconst_0       
        //    10: istore_3       
        //    11: aload_2         /* p0 */
        //    12: invokestatic    kotlin/reflect/jvm/internal/impl/metadata/builtins/BuiltInsProtoBuf.registerAllExtensions:(Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)V
        //    15: aload           4
        //    17: aload_1        
        //    18: dup            
        //    19: ldc             "apply(...)"
        //    21: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    24: getstatic       kotlin/reflect/jvm/internal/impl/metadata/builtins/BuiltInsProtoBuf.packageFqName:Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //    27: dup            
        //    28: ldc             "packageFqName"
        //    30: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    33: getstatic       kotlin/reflect/jvm/internal/impl/metadata/builtins/BuiltInsProtoBuf.constructorAnnotation:Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //    36: dup            
        //    37: ldc             "constructorAnnotation"
        //    39: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    42: getstatic       kotlin/reflect/jvm/internal/impl/metadata/builtins/BuiltInsProtoBuf.classAnnotation:Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //    45: dup            
        //    46: ldc             "classAnnotation"
        //    48: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    51: getstatic       kotlin/reflect/jvm/internal/impl/metadata/builtins/BuiltInsProtoBuf.functionAnnotation:Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //    54: dup            
        //    55: ldc             "functionAnnotation"
        //    57: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    60: aconst_null    
        //    61: getstatic       kotlin/reflect/jvm/internal/impl/metadata/builtins/BuiltInsProtoBuf.propertyAnnotation:Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //    64: dup            
        //    65: ldc             "propertyAnnotation"
        //    67: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    70: getstatic       kotlin/reflect/jvm/internal/impl/metadata/builtins/BuiltInsProtoBuf.propertyGetterAnnotation:Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //    73: dup            
        //    74: ldc             "propertyGetterAnnotation"
        //    76: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    79: getstatic       kotlin/reflect/jvm/internal/impl/metadata/builtins/BuiltInsProtoBuf.propertySetterAnnotation:Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //    82: dup            
        //    83: ldc             "propertySetterAnnotation"
        //    85: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    88: aconst_null    
        //    89: aconst_null    
        //    90: aconst_null    
        //    91: getstatic       kotlin/reflect/jvm/internal/impl/metadata/builtins/BuiltInsProtoBuf.enumEntryAnnotation:Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //    94: dup            
        //    95: ldc             "enumEntryAnnotation"
        //    97: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   100: getstatic       kotlin/reflect/jvm/internal/impl/metadata/builtins/BuiltInsProtoBuf.compileTimeValue:Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //   103: dup            
        //   104: ldc             "compileTimeValue"
        //   106: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   109: getstatic       kotlin/reflect/jvm/internal/impl/metadata/builtins/BuiltInsProtoBuf.parameterAnnotation:Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //   112: dup            
        //   113: ldc             "parameterAnnotation"
        //   115: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   118: getstatic       kotlin/reflect/jvm/internal/impl/metadata/builtins/BuiltInsProtoBuf.typeAnnotation:Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //   121: dup            
        //   122: ldc             "typeAnnotation"
        //   124: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   127: getstatic       kotlin/reflect/jvm/internal/impl/metadata/builtins/BuiltInsProtoBuf.typeParameterAnnotation:Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //   130: dup            
        //   131: ldc             "typeParameterAnnotation"
        //   133: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   136: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol.<init>:(Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;Lkotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;)V
        //   139: return         
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final String getBuiltInsFilePath(@NotNull final FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return StringsKt__StringsJVMKt.replace$default(fqName.asString(), '.', '/', false, 4, null) + '/' + this.getBuiltInsFileName(fqName);
    }
    
    @NotNull
    public final String getBuiltInsFileName(@NotNull final FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return this.shortName(fqName) + ".kotlin_builtins";
    }
    
    private final String shortName(final FqName fqName) {
        String string;
        if (fqName.isRoot()) {
            string = "default-package";
        }
        else {
            Intrinsics.checkNotNullExpressionValue(string = fqName.shortName().asString(), "asString(...)");
        }
        return string;
    }
    
    static {
        INSTANCE = new BuiltInSerializerProtocol();
    }
}
