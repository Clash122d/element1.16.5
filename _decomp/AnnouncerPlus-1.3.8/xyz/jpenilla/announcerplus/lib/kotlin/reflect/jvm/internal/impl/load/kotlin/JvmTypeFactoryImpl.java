// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin;

import xyz.jpenilla.announcerplus.lib.kotlin.NoWhenBranchMatchedException;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import xyz.jpenilla.announcerplus.lib.kotlin._Assertions;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nmethodSignatureMapping.kt\nKotlin\n*S Kotlin\n*F\n+ 1 methodSignatureMapping.kt\norg/jetbrains/kotlin/load/kotlin/JvmTypeFactoryImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,200:1\n1#2:201\n1310#3,2:202\n*S KotlinDebug\n*F\n+ 1 methodSignatureMapping.kt\norg/jetbrains/kotlin/load/kotlin/JvmTypeFactoryImpl\n*L\n144#1:202,2\n*E\n" })
final class JvmTypeFactoryImpl implements JvmTypeFactory<JvmType>
{
    @NotNull
    public static final JvmTypeFactoryImpl INSTANCE;
    
    private JvmTypeFactoryImpl() {
    }
    
    @NotNull
    @Override
    public JvmType boxType(@NotNull final JvmType possiblyPrimitiveType) {
        Intrinsics.checkNotNullParameter(possiblyPrimitiveType, "possiblyPrimitiveType");
        JvmType jvmType;
        if (possiblyPrimitiveType instanceof JvmType.Primitive && ((JvmType.Primitive)possiblyPrimitiveType).getJvmPrimitiveType() != null) {
            final String internalName = JvmClassName.byFqNameWithoutInnerClasses(((JvmType.Primitive)possiblyPrimitiveType).getJvmPrimitiveType().getWrapperFqName()).getInternalName();
            Intrinsics.checkNotNullExpressionValue(internalName, "getInternalName(...)");
            jvmType = this.createObjectType(internalName);
        }
        else {
            jvmType = possiblyPrimitiveType;
        }
        return jvmType;
    }
    
    @NotNull
    @Override
    public JvmType createFromString(@NotNull final String representation) {
        Intrinsics.checkNotNullParameter(representation, "representation");
        final boolean b = representation.length() > 0;
        if (_Assertions.ENABLED && !b) {
            final int n = 0;
            throw new AssertionError((Object)"empty string as JvmType");
        }
        final char firstChar = representation.charAt(0);
        final Object[] $this$firstOrNull$iv = JvmPrimitiveType.values();
        final int $i$f$firstOrNull = 0;
        int i = 0;
        while (true) {
            while (i < $this$firstOrNull$iv.length) {
                final JvmPrimitiveType it;
                final Object element$iv = it = (JvmPrimitiveType)$this$firstOrNull$iv[i];
                final int n2 = 0;
                if (it.getDesc().charAt(0) == firstChar) {
                    final Object o = element$iv;
                    final Object o2 = o;
                    if (o2 != null) {
                        final JvmPrimitiveType it2 = (JvmPrimitiveType)o2;
                        final int n3 = 0;
                        return new JvmType.Primitive(it2);
                    }
                    final char c = firstChar;
                    JvmType jvmType;
                    if (c == 'V') {
                        jvmType = new JvmType.Primitive((JvmPrimitiveType)null);
                    }
                    else if (c == '[') {
                        final String substring = representation.substring(1);
                        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                        jvmType = new JvmType.Array(this.createFromString(substring));
                    }
                    else {
                        final boolean b2 = firstChar == 'L' && StringsKt__StringsKt.endsWith$default(representation, ';', false, 2, null);
                        if (_Assertions.ENABLED && !b2) {
                            final int n4 = 0;
                            throw new AssertionError((Object)("Type that is not primitive nor array should be Object, but '" + representation + "' was found"));
                        }
                        final String substring2 = representation.substring(1, representation.length() - 1);
                        Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                        jvmType = new JvmType.Object(substring2);
                    }
                    return jvmType;
                }
                else {
                    ++i;
                }
            }
            final Object o = null;
            continue;
        }
    }
    
    @NotNull
    @Override
    public JvmType createPrimitiveType(@NotNull final PrimitiveType primitiveType) {
        Intrinsics.checkNotNullParameter(primitiveType, "primitiveType");
        return switch (WhenMappings.$EnumSwitchMapping$0[primitiveType.ordinal()]) {
            case 1 -> JvmType.Companion.getBOOLEAN$descriptors_jvm();
            case 2 -> JvmType.Companion.getCHAR$descriptors_jvm();
            case 3 -> JvmType.Companion.getBYTE$descriptors_jvm();
            case 4 -> JvmType.Companion.getSHORT$descriptors_jvm();
            case 5 -> JvmType.Companion.getINT$descriptors_jvm();
            case 6 -> JvmType.Companion.getFLOAT$descriptors_jvm();
            case 7 -> JvmType.Companion.getLONG$descriptors_jvm();
            case 8 -> JvmType.Companion.getDOUBLE$descriptors_jvm();
            default -> throw new NoWhenBranchMatchedException();
        };
    }
    
    @NotNull
    @Override
    public JvmType.Object createObjectType(@NotNull final String internalName) {
        Intrinsics.checkNotNullParameter(internalName, "internalName");
        return new JvmType.Object(internalName);
    }
    
    @NotNull
    @Override
    public String toString(@NotNull final JvmType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        String s;
        if (type instanceof JvmType.Array) {
            s = '[' + this.toString(((JvmType.Array)type).getElementType());
        }
        else if (type instanceof JvmType.Primitive) {
            final JvmPrimitiveType jvmPrimitiveType = ((JvmType.Primitive)type).getJvmPrimitiveType();
            if (jvmPrimitiveType == null || (s = jvmPrimitiveType.getDesc()) == null) {
                s = "V";
            }
        }
        else {
            if (!(type instanceof JvmType.Object)) {
                throw new NoWhenBranchMatchedException();
            }
            s = 'L' + ((JvmType.Object)type).getInternalName() + ';';
        }
        return s;
    }
    
    @NotNull
    @Override
    public JvmType getJavaLangClassType() {
        return this.createObjectType("java/lang/Class");
    }
    
    static {
        INSTANCE = new JvmTypeFactoryImpl();
    }
}
