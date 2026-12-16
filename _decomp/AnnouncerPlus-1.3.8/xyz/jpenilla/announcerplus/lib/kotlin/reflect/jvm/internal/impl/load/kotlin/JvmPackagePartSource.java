// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceFile;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerAbiStability;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.IncompatibleVersionErrorData;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;

@SourceDebugExtension({ "SMAP\nJvmPackagePartSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmPackagePartSource.kt\norg/jetbrains/kotlin/load/kotlin/JvmPackagePartSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,67:1\n1#2:68\n*E\n" })
public final class JvmPackagePartSource implements DeserializedContainerSource
{
    @NotNull
    private final JvmClassName className;
    @Nullable
    private final JvmClassName facadeClassName;
    @Nullable
    private final IncompatibleVersionErrorData<JvmMetadataVersion> incompatibility;
    private final boolean isPreReleaseInvisible;
    @NotNull
    private final DeserializedContainerAbiStability abiStability;
    @Nullable
    private final KotlinJvmBinaryClass knownJvmBinaryClass;
    @NotNull
    private final String moduleName;
    
    public JvmPackagePartSource(@NotNull final JvmClassName className, @Nullable final JvmClassName facadeClassName, @NotNull final ProtoBuf.Package packageProto, @NotNull final NameResolver nameResolver, @Nullable final IncompatibleVersionErrorData<JvmMetadataVersion> incompatibility, final boolean isPreReleaseInvisible, @NotNull final DeserializedContainerAbiStability abiStability, @Nullable final KotlinJvmBinaryClass knownJvmBinaryClass) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "className"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_3         /* packageProto */
        //     7: ldc             "packageProto"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload           nameResolver
        //    14: ldc             "nameResolver"
        //    16: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    19: aload           abiStability
        //    21: ldc             "abiStability"
        //    23: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    26: aload_0         /* this */
        //    27: invokespecial   java/lang/Object.<init>:()V
        //    30: aload_0         /* this */
        //    31: aload_1         /* className */
        //    32: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/JvmPackagePartSource.className:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName;
        //    35: aload_0         /* this */
        //    36: aload_2         /* facadeClassName */
        //    37: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/JvmPackagePartSource.facadeClassName:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName;
        //    40: aload_0         /* this */
        //    41: aload           incompatibility
        //    43: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/JvmPackagePartSource.incompatibility:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/IncompatibleVersionErrorData;
        //    46: aload_0         /* this */
        //    47: iload           isPreReleaseInvisible
        //    49: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/JvmPackagePartSource.isPreReleaseInvisible:Z
        //    52: aload_0         /* this */
        //    53: aload           abiStability
        //    55: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/JvmPackagePartSource.abiStability:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedContainerAbiStability;
        //    58: aload_0         /* this */
        //    59: aload           knownJvmBinaryClass
        //    61: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/JvmPackagePartSource.knownJvmBinaryClass:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass;
        //    64: aload_0         /* this */
        //    65: aload_3         /* packageProto */
        //    66: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$ExtendableMessage;
        //    69: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf.packageModuleName:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //    72: dup            
        //    73: ldc             "packageModuleName"
        //    75: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    78: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoBufUtilKt.getExtensionOrNull:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$ExtendableMessage;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;)Ljava/lang/Object;
        //    81: checkcast       Ljava/lang/Integer;
        //    84: dup            
        //    85: ifnull          118
        //    88: checkcast       Ljava/lang/Number;
        //    91: invokevirtual   java/lang/Number.intValue:()I
        //    94: istore          9
        //    96: astore          11
        //    98: iconst_0       
        //    99: istore          $i$a$-let-JvmPackagePartSource$moduleName$1
        //   101: aload           nameResolver
        //   103: iload           p0
        //   105: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver.getString:(I)Ljava/lang/String;
        //   110: aload           11
        //   112: swap           
        //   113: nop            
        //   114: dup            
        //   115: ifnonnull       121
        //   118: pop            
        //   119: ldc             "main"
        //   121: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/JvmPackagePartSource.moduleName:Ljava/lang/String;
        //   124: return         
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/IncompatibleVersionErrorData<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmMetadataVersion;>;ZLxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedContainerAbiStability;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass;)V
        //    StackMapTable: 00 02 FF 00 76 00 00 00 02 07 00 02 07 00 65 FF 00 02 00 00 00 02 07 00 02 07 00 69
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public JvmClassName getClassName() {
        return this.className;
    }
    
    @Nullable
    public JvmClassName getFacadeClassName() {
        return this.facadeClassName;
    }
    
    @Nullable
    public final KotlinJvmBinaryClass getKnownJvmBinaryClass() {
        return this.knownJvmBinaryClass;
    }
    
    public JvmPackagePartSource(@NotNull final KotlinJvmBinaryClass kotlinClass, @NotNull final ProtoBuf.Package packageProto, @NotNull final NameResolver nameResolver, @Nullable final IncompatibleVersionErrorData<JvmMetadataVersion> incompatibility, final boolean isPreReleaseInvisible, @NotNull final DeserializedContainerAbiStability abiStability) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "xyz.jpenilla.announcerplus.lib.kotlinClass"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* packageProto */
        //     7: ldc             "packageProto"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_3         /* nameResolver */
        //    13: ldc             "nameResolver"
        //    15: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload           abiStability
        //    20: ldc             "abiStability"
        //    22: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    25: aload_0         /* this */
        //    26: aload_1         /* kotlinClass */
        //    27: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass.getClassId:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //    32: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName.byClassId:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName;
        //    35: dup            
        //    36: ldc             "byClassId(...)"
        //    38: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    41: aload_1         /* kotlinClass */
        //    42: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass.getClassHeader:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader;
        //    47: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader.getMultifileClassName:()Ljava/lang/String;
        //    50: dup            
        //    51: ifnull          104
        //    54: astore          7
        //    56: astore          10
        //    58: astore          9
        //    60: iconst_0       
        //    61: istore          $i$a$-let-JvmPackagePartSource$1
        //    63: aload           it
        //    65: checkcast       Ljava/lang/CharSequence;
        //    68: invokeinterface java/lang/CharSequence.length:()I
        //    73: ifle            80
        //    76: iconst_1       
        //    77: goto            81
        //    80: iconst_0       
        //    81: ifeq            92
        //    84: aload           it
        //    86: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName.byInternalName:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName;
        //    89: goto            93
        //    92: aconst_null    
        //    93: astore          11
        //    95: aload           9
        //    97: aload           10
        //    99: aload           11
        //   101: goto            106
        //   104: pop            
        //   105: aconst_null    
        //   106: aload_2         /* packageProto */
        //   107: aload_3         /* nameResolver */
        //   108: aload           incompatibility
        //   110: iload           isPreReleaseInvisible
        //   112: aload           abiStability
        //   114: aload_1         /* kotlinClass */
        //   115: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/JvmPackagePartSource.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/IncompatibleVersionErrorData;ZLxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedContainerAbiStability;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass;)V
        //   118: return         
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/IncompatibleVersionErrorData<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmMetadataVersion;>;ZLxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedContainerAbiStability;)V
        //    StackMapTable: 00 06 FF 00 50 00 0B 06 07 00 7D 07 00 0C 07 00 5F 07 00 9A 01 07 00 9C 07 00 69 00 06 07 00 83 00 00 40 01 FF 00 0A 00 0B 06 07 00 7D 07 00 0C 07 00 5F 07 00 9A 01 07 00 9C 00 00 06 07 00 83 00 00 40 07 00 83 FF 00 0A 00 07 06 07 00 7D 07 00 0C 07 00 5F 07 00 9A 01 07 00 9C 00 03 06 07 00 83 07 00 69 FF 00 01 00 07 06 07 00 7D 07 00 0C 07 00 5F 07 00 9A 01 07 00 9C 00 03 06 07 00 83 07 00 83
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public String getPresentableString() {
        return "Class '" + this.getClassId().asSingleFqName().asString() + '\'';
    }
    
    @NotNull
    public final Name getSimpleName() {
        final String internalName = this.getClassName().getInternalName();
        Intrinsics.checkNotNullExpressionValue(internalName, "getInternalName(...)");
        final Name identifier = Name.identifier(StringsKt__StringsKt.substringAfterLast$default(internalName, '/', null, 2, null));
        Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
        return identifier;
    }
    
    @NotNull
    public final ClassId getClassId() {
        final FqName packageFqName = this.getClassName().getPackageFqName();
        Intrinsics.checkNotNullExpressionValue(packageFqName, "getPackageFqName(...)");
        return new ClassId(packageFqName, this.getSimpleName());
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + ": " + this.getClassName();
    }
    
    @NotNull
    @Override
    public SourceFile getContainingFile() {
        final SourceFile no_SOURCE_FILE = SourceFile.NO_SOURCE_FILE;
        Intrinsics.checkNotNullExpressionValue(no_SOURCE_FILE, "NO_SOURCE_FILE");
        return no_SOURCE_FILE;
    }
}
