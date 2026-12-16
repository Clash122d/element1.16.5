// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.InlineClassRepresentation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModalityUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.Variance;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContextKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.NotNullTypeParameter;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.DefinitelyNotNullType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.DefinitelyNotNullTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleTypeWithEnhancement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.RawType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.DynamicType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.DynamicTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeVariableTypeConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.FlexibleTypeMarker;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeSystemInferenceExtensionContext;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext;

public interface ClassicTypeSystemContext extends TypeSystemCommonBackendContext, TypeSystemInferenceExtensionContext
{
    @NotNull
    SimpleTypeMarker withNullability(@NotNull final SimpleTypeMarker p0, final boolean p1);
    
    @Nullable
    SimpleTypeMarker asSimpleType(@NotNull final KotlinTypeMarker p0);
    
    @NotNull
    SimpleTypeMarker upperBound(@NotNull final FlexibleTypeMarker p0);
    
    @NotNull
    SimpleTypeMarker lowerBound(@NotNull final FlexibleTypeMarker p0);
    
    @Nullable
    CapturedTypeMarker asCapturedType(@NotNull final SimpleTypeMarker p0);
    
    @NotNull
    TypeConstructorMarker typeConstructor(@NotNull final SimpleTypeMarker p0);
    
    boolean isSingleClassifierType(@NotNull final SimpleTypeMarker p0);
    
    @NotNull
    KotlinTypeMarker createFlexibleType(@NotNull final SimpleTypeMarker p0, @NotNull final SimpleTypeMarker p1);
    
    @SourceDebugExtension({ "SMAP\nClassicTypeSystemContext.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassicTypeSystemContext.kt\norg/jetbrains/kotlin/types/checker/ClassicTypeSystemContext$DefaultImpls\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ClassicTypeSystemContext.kt\norg/jetbrains/kotlin/types/checker/ClassicTypeSystemContextKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 addToStdlib.kt\norg/jetbrains/kotlin/utils/addToStdlib/AddToStdlibKt\n+ 6 TypeUtils.kt\norg/jetbrains/kotlin/types/typeUtil/TypeUtilsKt\n*L\n1#1,975:1\n1#2:976\n969#3:977\n969#3:978\n969#3:979\n969#3:980\n969#3:981\n969#3:982\n969#3:983\n969#3:984\n969#3:985\n969#3:986\n969#3:987\n969#3:988\n969#3:989\n969#3:990\n969#3:991\n969#3:992\n969#3:993\n969#3:994\n969#3:995\n969#3:996\n969#3:997\n969#3:998\n969#3:999\n969#3:1000\n969#3:1001\n969#3:1002\n969#3:1003\n969#3:1004\n969#3:1005\n969#3:1006\n969#3:1007\n969#3:1008\n969#3:1009\n969#3:1010\n969#3:1011\n969#3:1012\n969#3:1013\n969#3:1014\n969#3:1015\n969#3:1016\n969#3:1017\n969#3:1018\n969#3:1019\n969#3:1020\n969#3:1021\n969#3:1022\n969#3:1023\n969#3:1024\n969#3:1025\n969#3:1026\n969#3:1027\n969#3:1028\n969#3:1029\n969#3:1030\n969#3:1031\n969#3:1032\n969#3:1033\n969#3:1034\n969#3:1035\n969#3:1036\n969#3:1037\n969#3:1038\n969#3:1039\n969#3:1040\n969#3:1041\n969#3:1042\n969#3:1043\n969#3:1044\n969#3:1045\n969#3:1046\n969#3:1047\n969#3:1048\n969#3:1049\n969#3:1050\n969#3:1054\n969#3:1055\n969#3:1056\n969#3:1057\n969#3:1058\n969#3:1059\n969#3:1060\n969#3:1061\n969#3:1067\n969#3:1068\n969#3:1069\n969#3:1070\n969#3:1071\n969#3:1072\n969#3:1079\n969#3:1080\n969#3:1081\n969#3:1096\n969#3:1097\n969#3:1098\n969#3:1099\n969#3:1100\n969#3:1101\n969#3:1115\n969#3:1116\n969#3:1117\n969#3:1118\n969#3:1119\n969#3:1120\n969#3:1121\n969#3:1122\n969#3:1123\n969#3:1124\n969#3:1125\n969#3:1126\n969#3:1127\n969#3:1128\n969#3:1129\n969#3:1130\n969#3:1131\n969#3:1132\n969#3:1133\n969#3:1134\n969#3:1135\n969#3:1136\n969#3:1137\n969#3:1138\n969#3:1139\n969#3:1140\n827#4:1051\n855#4,2:1052\n774#4:1064\n865#4,2:1065\n1557#4:1075\n1628#4,3:1076\n1557#4:1082\n1628#4,3:1083\n2669#4,7:1086\n827#4:1093\n855#4,2:1094\n827#4:1102\n855#4,2:1103\n1557#4:1105\n1628#4,3:1106\n1279#4,2:1109\n1293#4,4:1111\n20#5,2:1062\n280#6,2:1073\n*S KotlinDebug\n*F\n+ 1 ClassicTypeSystemContext.kt\norg/jetbrains/kotlin/types/checker/ClassicTypeSystemContext$DefaultImpls\n*L\n41#1:977\n46#1:978\n59#1:979\n64#1:980\n70#1:981\n76#1:982\n81#1:983\n86#1:984\n91#1:985\n96#1:986\n101#1:987\n106#1:988\n111#1:989\n120#1:990\n126#1:991\n131#1:992\n136#1:993\n137#1:994\n142#1:995\n147#1:996\n152#1:997\n157#1:998\n166#1:999\n171#1:1000\n176#1:1001\n181#1:1002\n189#1:1003\n194#1:1004\n199#1:1005\n204#1:1006\n209#1:1007\n214#1:1008\n219#1:1009\n224#1:1010\n229#1:1011\n234#1:1012\n235#1:1013\n240#1:1014\n246#1:1015\n251#1:1016\n256#1:1017\n261#1:1018\n266#1:1019\n271#1:1020\n276#1:1021\n281#1:1022\n286#1:1023\n291#1:1024\n292#1:1025\n298#1:1026\n299#1:1027\n304#1:1028\n309#1:1029\n314#1:1030\n320#1:1031\n328#1:1032\n334#1:1033\n339#1:1034\n344#1:1035\n349#1:1036\n354#1:1037\n359#1:1038\n364#1:1039\n378#1:1040\n388#1:1041\n393#1:1042\n419#1:1043\n424#1:1044\n429#1:1045\n430#1:1046\n470#1:1047\n476#1:1048\n481#1:1049\n486#1:1050\n492#1:1054\n497#1:1055\n514#1:1056\n520#1:1057\n525#1:1058\n530#1:1059\n541#1:1060\n552#1:1061\n575#1:1067\n580#1:1068\n585#1:1069\n592#1:1070\n597#1:1071\n603#1:1072\n608#1:1079\n635#1:1080\n636#1:1081\n692#1:1096\n697#1:1097\n702#1:1098\n707#1:1099\n712#1:1100\n717#1:1101\n755#1:1115\n760#1:1116\n765#1:1117\n770#1:1118\n775#1:1119\n780#1:1120\n785#1:1121\n790#1:1122\n795#1:1123\n800#1:1124\n805#1:1125\n810#1:1126\n815#1:1127\n820#1:1128\n825#1:1129\n830#1:1130\n835#1:1131\n840#1:1132\n845#1:1133\n854#1:1134\n855#1:1135\n866#1:1136\n871#1:1137\n876#1:1138\n907#1:1139\n914#1:1140\n487#1:1051\n487#1:1052,2\n560#1:1064\n560#1:1065,2\n604#1:1075\n604#1:1076,3\n678#1:1082\n678#1:1083,3\n678#1:1086,7\n684#1:1093\n684#1:1094,2\n718#1:1102\n718#1:1103,2\n743#1:1105\n743#1:1106,3\n744#1:1109,2\n744#1:1111,4\n554#1:1062,2\n604#1:1073,2\n*E\n" })
    public static final class DefaultImpls
    {
        public static boolean isDenotable(@NotNull final ClassicTypeSystemContext $this, @NotNull final TypeConstructorMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof TypeConstructor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ((TypeConstructor)$receiver).isDenotable();
        }
        
        public static boolean isIntegerLiteralTypeConstructor(@NotNull final ClassicTypeSystemContext $this, @NotNull final TypeConstructorMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof TypeConstructor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return $receiver instanceof IntegerLiteralTypeConstructor;
        }
        
        @Nullable
        public static TypeParameterMarker getTypeParameter(@NotNull final ClassicTypeSystemContext $this, @NotNull final TypeVariableTypeConstructorMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof NewTypeVariableConstructor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ((NewTypeVariableConstructor)$receiver).getOriginalTypeParameter();
        }
        
        @NotNull
        public static Collection<KotlinTypeMarker> possibleIntegerTypes(@NotNull final ClassicTypeSystemContext $this, @NotNull final SimpleTypeMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            final TypeConstructorMarker typeConstructor = $this.typeConstructor($receiver);
            if (!(typeConstructor instanceof IntegerLiteralTypeConstructor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return (Collection)((IntegerLiteralTypeConstructor)typeConstructor).getPossibleTypes();
        }
        
        @NotNull
        public static SimpleTypeMarker withNullability(@NotNull final ClassicTypeSystemContext $this, @NotNull final SimpleTypeMarker $receiver, final boolean nullable) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof SimpleType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ((SimpleType)$receiver).makeNullableAsSpecified(nullable);
        }
        
        public static boolean isError(@NotNull final ClassicTypeSystemContext $this, @NotNull final KotlinTypeMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof KotlinType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return KotlinTypeKt.isError((KotlinType)$receiver);
        }
        
        public static boolean isStubType(@NotNull final ClassicTypeSystemContext $this, @NotNull final SimpleTypeMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof SimpleType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return TypeUtilsKt.isStubType((KotlinType)$receiver);
        }
        
        public static boolean isStubTypeForBuilderInference(@NotNull final ClassicTypeSystemContext $this, @NotNull final SimpleTypeMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof SimpleType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return TypeUtilsKt.isStubTypeForBuilderInference((KotlinType)$receiver);
        }
        
        @Nullable
        public static KotlinTypeMarker lowerType(@NotNull final ClassicTypeSystemContext $this, @NotNull final CapturedTypeMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof NewCapturedType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ((NewCapturedType)$receiver).getLowerType();
        }
        
        public static boolean isIntersection(@NotNull final ClassicTypeSystemContext $this, @NotNull final TypeConstructorMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof TypeConstructor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return $receiver instanceof IntersectionTypeConstructor;
        }
        
        public static boolean identicalArguments(@NotNull final ClassicTypeSystemContext $this, @NotNull final SimpleTypeMarker a, @NotNull final SimpleTypeMarker b) {
            Intrinsics.checkNotNullParameter(a, "a");
            Intrinsics.checkNotNullParameter(b, "b");
            if (!(a instanceof SimpleType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = a;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            if (!(b instanceof SimpleType)) {
                final int n2 = 0;
                final Object $this$errorMessage$iv = b;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ((SimpleType)a).getArguments() == ((SimpleType)b).getArguments();
        }
        
        @Nullable
        public static SimpleTypeMarker asSimpleType(@NotNull final ClassicTypeSystemContext $this, @NotNull final KotlinTypeMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof KotlinType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            final UnwrappedType unwrap = ((KotlinType)$receiver).unwrap();
            return (unwrap instanceof SimpleType) ? ((SimpleType)unwrap) : null;
        }
        
        @Nullable
        public static FlexibleTypeMarker asFlexibleType(@NotNull final ClassicTypeSystemContext $this, @NotNull final KotlinTypeMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof KotlinType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            final UnwrappedType unwrap = ((KotlinType)$receiver).unwrap();
            return (unwrap instanceof FlexibleType) ? ((FlexibleType)unwrap) : null;
        }
        
        @Nullable
        public static DynamicTypeMarker asDynamicType(@NotNull final ClassicTypeSystemContext $this, @NotNull final FlexibleTypeMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof FlexibleType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ($receiver instanceof DynamicType) ? ((DynamicType)$receiver) : null;
        }
        
        public static boolean isRawType(@NotNull final ClassicTypeSystemContext $this, @NotNull final KotlinTypeMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof KotlinType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return $receiver instanceof RawType;
        }
        
        @NotNull
        public static SimpleTypeMarker upperBound(@NotNull final ClassicTypeSystemContext $this, @NotNull final FlexibleTypeMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof FlexibleType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ((FlexibleType)$receiver).getUpperBound();
        }
        
        @NotNull
        public static SimpleTypeMarker lowerBound(@NotNull final ClassicTypeSystemContext $this, @NotNull final FlexibleTypeMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof FlexibleType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ((FlexibleType)$receiver).getLowerBound();
        }
        
        @Nullable
        public static CapturedTypeMarker asCapturedType(@NotNull final ClassicTypeSystemContext $this, @NotNull final SimpleTypeMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof SimpleType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ($receiver instanceof SimpleTypeWithEnhancement) ? $this.asCapturedType(((SimpleTypeWithEnhancement)$receiver).getOrigin()) : (($receiver instanceof NewCapturedType) ? ((NewCapturedType)$receiver) : null);
        }
        
        @Nullable
        public static DefinitelyNotNullTypeMarker asDefinitelyNotNullType(@NotNull final ClassicTypeSystemContext $this, @NotNull final SimpleTypeMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof SimpleType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ($receiver instanceof DefinitelyNotNullType) ? ((DefinitelyNotNullType)$receiver) : null;
        }
        
        public static boolean isNotNullTypeParameter(@NotNull final ClassicTypeSystemContext $this, @NotNull final KotlinTypeMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            return $receiver instanceof NotNullTypeParameter;
        }
        
        public static boolean isMarkedNullable(@NotNull final ClassicTypeSystemContext $this, @NotNull final SimpleTypeMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof SimpleType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ((SimpleType)$receiver).isMarkedNullable();
        }
        
        @NotNull
        public static TypeConstructorMarker typeConstructor(@NotNull final ClassicTypeSystemContext $this, @NotNull final SimpleTypeMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof SimpleType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ((SimpleType)$receiver).getConstructor();
        }
        
        @NotNull
        public static CapturedTypeConstructorMarker typeConstructor(@NotNull final ClassicTypeSystemContext $this, @NotNull final CapturedTypeMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof NewCapturedType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ((NewCapturedType)$receiver).getConstructor();
        }
        
        @NotNull
        public static TypeArgumentMarker projection(@NotNull final ClassicTypeSystemContext $this, @NotNull final CapturedTypeConstructorMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof NewCapturedTypeConstructor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ((NewCapturedTypeConstructor)$receiver).getProjection();
        }
        
        public static int argumentsCount(@NotNull final ClassicTypeSystemContext $this, @NotNull final KotlinTypeMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof KotlinType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ((KotlinType)$receiver).getArguments().size();
        }
        
        @NotNull
        public static TypeArgumentMarker getArgument(@NotNull final ClassicTypeSystemContext $this, @NotNull final KotlinTypeMarker $receiver, final int index) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof KotlinType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ((KotlinType)$receiver).getArguments().get(index);
        }
        
        @NotNull
        public static List<TypeArgumentMarker> getArguments(@NotNull final ClassicTypeSystemContext $this, @NotNull final KotlinTypeMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof KotlinType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return (List<TypeArgumentMarker>)((KotlinType)$receiver).getArguments();
        }
        
        public static boolean isStarProjection(@NotNull final ClassicTypeSystemContext $this, @NotNull final TypeArgumentMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof TypeProjection)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ((TypeProjection)$receiver).isStarProjection();
        }
        
        @NotNull
        public static TypeVariance getVariance(@NotNull final ClassicTypeSystemContext $this, @NotNull final TypeArgumentMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof TypeProjection)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            final Variance projectionKind = ((TypeProjection)$receiver).getProjectionKind();
            Intrinsics.checkNotNullExpressionValue(projectionKind, "getProjectionKind(...)");
            return TypeSystemContextKt.convertVariance(projectionKind);
        }
        
        @NotNull
        public static KotlinTypeMarker getType(@NotNull final ClassicTypeSystemContext $this, @NotNull final TypeArgumentMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof TypeProjection)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ((TypeProjection)$receiver).getType().unwrap();
        }
        
        public static int parametersCount(@NotNull final ClassicTypeSystemContext $this, @NotNull final TypeConstructorMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof TypeConstructor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ((TypeConstructor)$receiver).getParameters().size();
        }
        
        @NotNull
        public static TypeParameterMarker getParameter(@NotNull final ClassicTypeSystemContext $this, @NotNull final TypeConstructorMarker $receiver, final int index) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof TypeConstructor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            final TypeParameterDescriptor value = ((TypeConstructor)$receiver).getParameters().get(index);
            Intrinsics.checkNotNullExpressionValue(value, "get(...)");
            return value;
        }
        
        @NotNull
        public static List<TypeParameterMarker> getParameters(@NotNull final ClassicTypeSystemContext $this, @NotNull final TypeConstructorMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof TypeConstructor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            final List<TypeParameterDescriptor> parameters = ((TypeConstructor)$receiver).getParameters();
            Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
            return (List<TypeParameterMarker>)parameters;
        }
        
        @NotNull
        public static Collection<KotlinTypeMarker> supertypes(@NotNull final ClassicTypeSystemContext $this, @NotNull final TypeConstructorMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof TypeConstructor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            final Collection<KotlinType> supertypes = ((TypeConstructor)$receiver).getSupertypes();
            Intrinsics.checkNotNullExpressionValue(supertypes, "getSupertypes(...)");
            return (Collection<KotlinTypeMarker>)supertypes;
        }
        
        @NotNull
        public static TypeVariance getVariance(@NotNull final ClassicTypeSystemContext $this, @NotNull final TypeParameterMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof TypeParameterDescriptor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            final Variance variance = ((TypeParameterDescriptor)$receiver).getVariance();
            Intrinsics.checkNotNullExpressionValue(variance, "getVariance(...)");
            return TypeSystemContextKt.convertVariance(variance);
        }
        
        @NotNull
        public static List<KotlinTypeMarker> getUpperBounds(@NotNull final ClassicTypeSystemContext $this, @NotNull final TypeParameterMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof TypeParameterDescriptor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            final List<KotlinType> upperBounds = ((TypeParameterDescriptor)$receiver).getUpperBounds();
            Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
            return (List<KotlinTypeMarker>)upperBounds;
        }
        
        public static boolean hasRecursiveBounds(@NotNull final ClassicTypeSystemContext $this, @NotNull final TypeParameterMarker $receiver, @Nullable final TypeConstructorMarker selfConstructor) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof TypeParameterDescriptor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            final boolean b = selfConstructor == null || selfConstructor instanceof TypeConstructor;
            final TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor)$receiver;
            if (!b) {
                final int n2 = 0;
                final Object $this$errorMessage$iv2 = typeParameterDescriptor;
                final int $i$f$errorMessage2 = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv2 + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv2.getClass())).toString());
            }
            return TypeUtilsKt.hasTypeParameterRecursiveBounds$default((TypeParameterDescriptor)$receiver, (TypeConstructor)selfConstructor, null, 4, null);
        }
        
        public static boolean areEqualTypeConstructors(@NotNull final ClassicTypeSystemContext $this, @NotNull final TypeConstructorMarker c1, @NotNull final TypeConstructorMarker c2) {
            Intrinsics.checkNotNullParameter(c1, "c1");
            Intrinsics.checkNotNullParameter(c2, "c2");
            if (!(c1 instanceof TypeConstructor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = c1;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            if (!(c2 instanceof TypeConstructor)) {
                final int n2 = 0;
                final Object $this$errorMessage$iv = c2;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return Intrinsics.areEqual(c1, c2);
        }
        
        public static boolean isClassTypeConstructor(@NotNull final ClassicTypeSystemContext $this, @NotNull final TypeConstructorMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof TypeConstructor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ((TypeConstructor)$receiver).getDeclarationDescriptor() instanceof ClassDescriptor;
        }
        
        public static boolean isCommonFinalClassConstructor(@NotNull final ClassicTypeSystemContext $this, @NotNull final TypeConstructorMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof TypeConstructor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            final ClassifierDescriptor declarationDescriptor = ((TypeConstructor)$receiver).getDeclarationDescriptor();
            final ClassDescriptor classDescriptor2 = (declarationDescriptor instanceof ClassDescriptor) ? ((ClassDescriptor)declarationDescriptor) : null;
            if (classDescriptor2 == null) {
                return false;
            }
            final ClassDescriptor classDescriptor = classDescriptor2;
            return ModalityUtilsKt.isFinalClass(classDescriptor) && classDescriptor.getKind() != ClassKind.ENUM_ENTRY && classDescriptor.getKind() != ClassKind.ANNOTATION_CLASS;
        }
        
        @NotNull
        public static TypeArgumentListMarker asArgumentList(@NotNull final ClassicTypeSystemContext $this, @NotNull final SimpleTypeMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof SimpleType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return (TypeArgumentListMarker)$receiver;
        }
        
        @Nullable
        public static SimpleTypeMarker captureFromArguments(@NotNull final ClassicTypeSystemContext $this, @NotNull final SimpleTypeMarker type, @NotNull final CaptureStatus status) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(status, "status");
            if (!(type instanceof SimpleType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = type;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return NewCapturedTypeKt.captureFromArguments((SimpleType)type, status);
        }
        
        public static boolean isAnyConstructor(@NotNull final ClassicTypeSystemContext $this, @NotNull final TypeConstructorMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof TypeConstructor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return KotlinBuiltIns.isTypeConstructorForGivenClass((TypeConstructor)$receiver, StandardNames.FqNames.any);
        }
        
        public static boolean isNothingConstructor(@NotNull final ClassicTypeSystemContext $this, @NotNull final TypeConstructorMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof TypeConstructor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return KotlinBuiltIns.isTypeConstructorForGivenClass((TypeConstructor)$receiver, StandardNames.FqNames.nothing);
        }
        
        @NotNull
        public static TypeArgumentMarker asTypeArgument(@NotNull final ClassicTypeSystemContext $this, @NotNull final KotlinTypeMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof KotlinType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return TypeUtilsKt.asTypeProjection((KotlinType)$receiver);
        }
        
        public static boolean isSingleClassifierType(@NotNull final ClassicTypeSystemContext $this, @NotNull final SimpleTypeMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof SimpleType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return !KotlinTypeKt.isError((KotlinType)$receiver) && !(((SimpleType)$receiver).getConstructor().getDeclarationDescriptor() instanceof TypeAliasDescriptor) && (((SimpleType)$receiver).getConstructor().getDeclarationDescriptor() != null || $receiver instanceof CapturedType || $receiver instanceof NewCapturedType || $receiver instanceof DefinitelyNotNullType || ((SimpleType)$receiver).getConstructor() instanceof IntegerLiteralTypeConstructor || isSingleClassifierTypeWithEnhancement($this, $receiver));
        }
        
        private static boolean isSingleClassifierTypeWithEnhancement(final ClassicTypeSystemContext $this, final SimpleTypeMarker $receiver) {
            return $receiver instanceof SimpleTypeWithEnhancement && $this.isSingleClassifierType(((SimpleTypeWithEnhancement)$receiver).getOrigin());
        }
        
        @NotNull
        public static KotlinTypeMarker intersectTypes(@NotNull final ClassicTypeSystemContext $this, @NotNull final List<? extends KotlinTypeMarker> types) {
            Intrinsics.checkNotNullParameter(types, "types");
            return IntersectionTypeKt.intersectTypes((List<? extends UnwrappedType>)types);
        }
        
        @NotNull
        public static KotlinTypeMarker createFlexibleType(@NotNull final ClassicTypeSystemContext $this, @NotNull final SimpleTypeMarker lowerBound, @NotNull final SimpleTypeMarker upperBound) {
            Intrinsics.checkNotNullParameter(lowerBound, "lowerBound");
            Intrinsics.checkNotNullParameter(upperBound, "upperBound");
            if (!(lowerBound instanceof SimpleType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $this;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            if (!(upperBound instanceof SimpleType)) {
                final int n2 = 0;
                final Object $this$errorMessage$iv = $this;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return KotlinTypeFactory.flexibleType((SimpleType)lowerBound, (SimpleType)upperBound);
        }
        
        @NotNull
        public static KotlinTypeMarker withNullability(@NotNull final ClassicTypeSystemContext $this, @NotNull final KotlinTypeMarker $receiver, final boolean nullable) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            KotlinTypeMarker flexibleType;
            if ($receiver instanceof SimpleTypeMarker) {
                flexibleType = $this.withNullability((SimpleTypeMarker)$receiver, nullable);
            }
            else {
                if (!($receiver instanceof FlexibleTypeMarker)) {
                    throw new IllegalStateException("sealed".toString());
                }
                flexibleType = $this.createFlexibleType($this.withNullability($this.lowerBound((FlexibleTypeMarker)$receiver), nullable), $this.withNullability($this.upperBound((FlexibleTypeMarker)$receiver), nullable));
            }
            return flexibleType;
        }
        
        @NotNull
        public static TypeCheckerState newTypeCheckerState(@NotNull final ClassicTypeSystemContext $this, final boolean errorTypesEqualToAnything, final boolean stubTypesEqualToAnything) {
            return ClassicTypeCheckerStateKt.createClassicTypeCheckerState$default(errorTypesEqualToAnything, stubTypesEqualToAnything, $this, null, null, 24, null);
        }
        
        @NotNull
        public static KotlinTypeMarker makeDefinitelyNotNullOrNotNull(@NotNull final ClassicTypeSystemContext $this, @NotNull final KotlinTypeMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof UnwrappedType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ClassicTypeSystemContextKt.access$makeDefinitelyNotNullOrNotNullInternal((UnwrappedType)$receiver);
        }
        
        public static boolean isProjectionNotNull(@NotNull final ClassicTypeSystemContext $this, @NotNull final CapturedTypeMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof NewCapturedType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ((NewCapturedType)$receiver).isProjectionNotNull();
        }
        
        @NotNull
        public static CaptureStatus captureStatus(@NotNull final ClassicTypeSystemContext $this, @NotNull final CapturedTypeMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof NewCapturedType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ((NewCapturedType)$receiver).getCaptureStatus();
        }
        
        public static boolean isOldCapturedType(@NotNull final ClassicTypeSystemContext $this, @NotNull final CapturedTypeMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            return $receiver instanceof CapturedType;
        }
        
        public static boolean isNullableType(@NotNull final ClassicTypeSystemContext $this, @NotNull final KotlinTypeMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof KotlinType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return TypeUtils.isNullableType((KotlinType)$receiver);
        }
        
        @NotNull
        public static SimpleTypeMarker original(@NotNull final ClassicTypeSystemContext $this, @NotNull final DefinitelyNotNullTypeMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof DefinitelyNotNullType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ((DefinitelyNotNullType)$receiver).getOriginal();
        }
        
        public static boolean isPrimitiveType(@NotNull final ClassicTypeSystemContext $this, @NotNull final SimpleTypeMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof KotlinType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return KotlinBuiltIns.isPrimitiveType((KotlinType)$receiver);
        }
        
        public static boolean hasAnnotation(@NotNull final ClassicTypeSystemContext $this, @NotNull final KotlinTypeMarker $receiver, @NotNull final FqName fqName) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            Intrinsics.checkNotNullParameter(fqName, "fqName");
            if (!($receiver instanceof KotlinType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ((KotlinType)$receiver).getAnnotations().hasAnnotation(fqName);
        }
        
        @Nullable
        public static TypeParameterMarker getTypeParameterClassifier(@NotNull final ClassicTypeSystemContext $this, @NotNull final TypeConstructorMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof TypeConstructor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            final ClassifierDescriptor declarationDescriptor = ((TypeConstructor)$receiver).getDeclarationDescriptor();
            return (declarationDescriptor instanceof TypeParameterDescriptor) ? ((TypeParameterDescriptor)declarationDescriptor) : null;
        }
        
        public static boolean isInlineClass(@NotNull final ClassicTypeSystemContext $this, @NotNull final TypeConstructorMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof TypeConstructor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            final ClassifierDescriptor declarationDescriptor = ((TypeConstructor)$receiver).getDeclarationDescriptor();
            final ClassDescriptor classDescriptor = (declarationDescriptor instanceof ClassDescriptor) ? ((ClassDescriptor)declarationDescriptor) : null;
            return ((classDescriptor != null) ? classDescriptor.getValueClassRepresentation() : null) instanceof InlineClassRepresentation;
        }
        
        @NotNull
        public static KotlinTypeMarker getRepresentativeUpperBound(@NotNull final ClassicTypeSystemContext $this, @NotNull final TypeParameterMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof TypeParameterDescriptor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return TypeUtilsKt.getRepresentativeUpperBound((TypeParameterDescriptor)$receiver);
        }
        
        @Nullable
        public static KotlinTypeMarker getUnsubstitutedUnderlyingType(@NotNull final ClassicTypeSystemContext $this, @NotNull final KotlinTypeMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof KotlinType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return InlineClassesUtilsKt.unsubstitutedUnderlyingType((KotlinType)$receiver);
        }
        
        @Nullable
        public static PrimitiveType getPrimitiveType(@NotNull final ClassicTypeSystemContext $this, @NotNull final TypeConstructorMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof TypeConstructor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            final ClassifierDescriptor declarationDescriptor = ((TypeConstructor)$receiver).getDeclarationDescriptor();
            Intrinsics.checkNotNull(declarationDescriptor, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            return KotlinBuiltIns.getPrimitiveType(declarationDescriptor);
        }
        
        @Nullable
        public static PrimitiveType getPrimitiveArrayType(@NotNull final ClassicTypeSystemContext $this, @NotNull final TypeConstructorMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof TypeConstructor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            final ClassifierDescriptor declarationDescriptor = ((TypeConstructor)$receiver).getDeclarationDescriptor();
            Intrinsics.checkNotNull(declarationDescriptor, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            return KotlinBuiltIns.getPrimitiveArrayType(declarationDescriptor);
        }
        
        public static boolean isUnderKotlinPackage(@NotNull final ClassicTypeSystemContext $this, @NotNull final TypeConstructorMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof TypeConstructor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            final ClassifierDescriptor declarationDescriptor = ((TypeConstructor)$receiver).getDeclarationDescriptor();
            boolean b;
            if (declarationDescriptor != null) {
                final DeclarationDescriptor p0 = declarationDescriptor;
                final int n2 = 0;
                b = KotlinBuiltIns.isUnderKotlinPackage(p0);
            }
            else {
                b = false;
            }
            return b;
        }
        
        @NotNull
        public static FqNameUnsafe getClassFqNameUnsafe(@NotNull final ClassicTypeSystemContext $this, @NotNull final TypeConstructorMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            if (!($receiver instanceof TypeConstructor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $receiver;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            final ClassifierDescriptor declarationDescriptor = ((TypeConstructor)$receiver).getDeclarationDescriptor();
            Intrinsics.checkNotNull(declarationDescriptor, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            return DescriptorUtilsKt.getFqNameUnsafe(declarationDescriptor);
        }
        
        @NotNull
        public static TypeCheckerState.SupertypesPolicy substitutionSupertypePolicy(@NotNull final ClassicTypeSystemContext $this, @NotNull final SimpleTypeMarker type) {
            Intrinsics.checkNotNullParameter(type, "type");
            if (!(type instanceof SimpleType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = type;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            final TypeSubstitutor substitutor = TypeConstructorSubstitution.Companion.create((KotlinType)type).buildSubstitutor();
            return (TypeCheckerState.SupertypesPolicy)new ClassicTypeSystemContext$substitutionSupertypePolicy.ClassicTypeSystemContext$substitutionSupertypePolicy$2($this, substitutor);
        }
        
        public static boolean isTypeVariableType(@NotNull final ClassicTypeSystemContext $this, @NotNull final KotlinTypeMarker $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$receiver");
            return $receiver instanceof UnwrappedType && ((UnwrappedType)$receiver).getConstructor() instanceof NewTypeVariableConstructor;
        }
        
        public static boolean isK2(@NotNull final ClassicTypeSystemContext $this) {
            return false;
        }
    }
}
