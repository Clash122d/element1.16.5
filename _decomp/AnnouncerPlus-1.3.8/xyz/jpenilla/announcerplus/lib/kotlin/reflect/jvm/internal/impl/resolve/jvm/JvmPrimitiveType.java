// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.jvm;

import java.util.HashSet;
import java.util.EnumMap;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import java.util.Map;

public enum JvmPrimitiveType
{
    BOOLEAN(PrimitiveType.BOOLEAN, "boolean", "Z", "java.lang.Boolean"), 
    CHAR(PrimitiveType.CHAR, "char", "C", "java.lang.Character"), 
    BYTE(PrimitiveType.BYTE, "byte", "B", "java.lang.Byte"), 
    SHORT(PrimitiveType.SHORT, "short", "S", "java.lang.Short"), 
    INT(PrimitiveType.INT, "int", "I", "java.lang.Integer"), 
    FLOAT(PrimitiveType.FLOAT, "float", "F", "java.lang.Float"), 
    LONG(PrimitiveType.LONG, "long", "J", "java.lang.Long"), 
    DOUBLE(PrimitiveType.DOUBLE, "double", "D", "java.lang.Double");
    
    private static final Map<String, JvmPrimitiveType> TYPE_BY_NAME;
    private static final Map<PrimitiveType, JvmPrimitiveType> TYPE_BY_PRIMITIVE_TYPE;
    private static final Map<String, JvmPrimitiveType> TYPE_BY_DESC;
    private static final Set<String> WRAPPER_CLASS_INTERNAL_NAMES;
    private static final Map<String, String> OWNER_TO_BOXING_METHOD_DESCRIPTOR;
    private final PrimitiveType primitiveType;
    private final String name;
    private final String desc;
    private final FqName wrapperFqName;
    
    @NotNull
    public static JvmPrimitiveType get(@NotNull final String name) {
        if (name == null) {
            $$$reportNull$$$0(3);
        }
        final JvmPrimitiveType result = JvmPrimitiveType.TYPE_BY_NAME.get(name);
        if (result == null) {
            throw new AssertionError((Object)("Non-primitive type name passed: " + name));
        }
        final JvmPrimitiveType jvmPrimitiveType = result;
        if (jvmPrimitiveType == null) {
            $$$reportNull$$$0(4);
        }
        return jvmPrimitiveType;
    }
    
    @NotNull
    public static JvmPrimitiveType get(@NotNull final PrimitiveType type) {
        if (type == null) {
            $$$reportNull$$$0(5);
        }
        final JvmPrimitiveType jvmPrimitiveType = JvmPrimitiveType.TYPE_BY_PRIMITIVE_TYPE.get(type);
        if (jvmPrimitiveType == null) {
            $$$reportNull$$$0(6);
        }
        return jvmPrimitiveType;
    }
    
    private JvmPrimitiveType(@NotNull final PrimitiveType primitiveType, @NotNull final String name, final String desc, final String wrapperClassName) {
        if (primitiveType == null) {
            $$$reportNull$$$0(8);
        }
        if (name == null) {
            $$$reportNull$$$0(9);
        }
        if (desc == null) {
            $$$reportNull$$$0(10);
        }
        if (wrapperClassName == null) {
            $$$reportNull$$$0(11);
        }
        super(name2, ordinal);
        this.primitiveType = primitiveType;
        this.name = name;
        this.desc = desc;
        this.wrapperFqName = new FqName(wrapperClassName);
    }
    
    @NotNull
    public PrimitiveType getPrimitiveType() {
        final PrimitiveType primitiveType = this.primitiveType;
        if (primitiveType == null) {
            $$$reportNull$$$0(12);
        }
        return primitiveType;
    }
    
    @NotNull
    public String getJavaKeywordName() {
        final String name = this.name;
        if (name == null) {
            $$$reportNull$$$0(13);
        }
        return name;
    }
    
    @NotNull
    public String getDesc() {
        final String desc = this.desc;
        if (desc == null) {
            $$$reportNull$$$0(14);
        }
        return desc;
    }
    
    @NotNull
    public FqName getWrapperFqName() {
        final FqName wrapperFqName = this.wrapperFqName;
        if (wrapperFqName == null) {
            $$$reportNull$$$0(15);
        }
        return wrapperFqName;
    }
    
    static {
        TYPE_BY_NAME = new HashMap<String, JvmPrimitiveType>();
        TYPE_BY_PRIMITIVE_TYPE = new EnumMap<PrimitiveType, JvmPrimitiveType>(PrimitiveType.class);
        TYPE_BY_DESC = new HashMap<String, JvmPrimitiveType>();
        WRAPPER_CLASS_INTERNAL_NAMES = new HashSet<String>();
        OWNER_TO_BOXING_METHOD_DESCRIPTOR = new HashMap<String, String>();
        for (final JvmPrimitiveType type : values()) {
            JvmPrimitiveType.TYPE_BY_NAME.put(type.getJavaKeywordName(), type);
            JvmPrimitiveType.TYPE_BY_PRIMITIVE_TYPE.put(type.getPrimitiveType(), type);
            JvmPrimitiveType.TYPE_BY_DESC.put(type.getDesc(), type);
            final String internalName = type.wrapperFqName.asString().replace('.', '/');
            JvmPrimitiveType.WRAPPER_CLASS_INTERNAL_NAMES.add(internalName);
            JvmPrimitiveType.OWNER_TO_BOXING_METHOD_DESCRIPTOR.put(internalName, "(" + type.desc + ")L" + internalName + ";");
        }
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] args = new Object[switch (n) {
            default -> 3;
            case 4,  6,  12,  13,  14,  15 -> 2;
        }];
        switch (n) {
            default: {
                args[0] = "internalName";
                break;
            }
            case 1: {
                args[0] = "owner";
                break;
            }
            case 2: {
                args[0] = "methodDescriptor";
                break;
            }
            case 3:
            case 9: {
                args[0] = "name";
                break;
            }
            case 4:
            case 6:
            case 12:
            case 13:
            case 14:
            case 15: {
                args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType";
                break;
            }
            case 5: {
                args[0] = "type";
                break;
            }
            case 7:
            case 10: {
                args[0] = "desc";
                break;
            }
            case 8: {
                args[0] = "primitiveType";
                break;
            }
            case 11: {
                args[0] = "wrapperClassName";
                break;
            }
        }
        switch (n) {
            default: {
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType";
                break;
            }
            case 4:
            case 6: {
                args[1] = "get";
                break;
            }
            case 12: {
                args[1] = "getPrimitiveType";
                break;
            }
            case 13: {
                args[1] = "getJavaKeywordName";
                break;
            }
            case 14: {
                args[1] = "getDesc";
                break;
            }
            case 15: {
                args[1] = "getWrapperFqName";
                break;
            }
        }
        switch (n) {
            default: {
                args[2] = "isWrapperClassInternalName";
                break;
            }
            case 1:
            case 2: {
                args[2] = "isBoxingMethodDescriptor";
                break;
            }
            case 3:
            case 5: {
                args[2] = "get";
                break;
            }
            case 4:
            case 6:
            case 12:
            case 13:
            case 14:
            case 15: {
                break;
            }
            case 7: {
                args[2] = "getByDesc";
                break;
            }
            case 8:
            case 9:
            case 10:
            case 11: {
                args[2] = "<init>";
                break;
            }
        }
        final String format2 = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 4,  6,  12,  13,  14,  15 -> "@NotNull method %s.%s must not return null";
        }, args);
        throw switch (n) {
            default -> new IllegalArgumentException(format2);
            case 4,  6,  12,  13,  14,  15 -> new IllegalStateException(format2);
        };
    }
}
