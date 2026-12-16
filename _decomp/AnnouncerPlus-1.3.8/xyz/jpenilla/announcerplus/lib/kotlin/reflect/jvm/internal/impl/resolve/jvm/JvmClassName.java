// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.jvm;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;

public class JvmClassName
{
    private final String internalName;
    private FqName fqName;
    
    @NotNull
    public static JvmClassName byInternalName(@NotNull final String internalName) {
        if (internalName == null) {
            $$$reportNull$$$0(0);
        }
        return new JvmClassName(internalName);
    }
    
    @NotNull
    public static JvmClassName byClassId(@NotNull final ClassId classId) {
        if (classId == null) {
            $$$reportNull$$$0(1);
        }
        return new JvmClassName(internalNameByClassId(classId));
    }
    
    @NotNull
    public static String internalNameByClassId(@NotNull final ClassId classId) {
        if (classId == null) {
            $$$reportNull$$$0(2);
        }
        final FqName packageFqName = classId.getPackageFqName();
        final String relativeClassName = classId.getRelativeClassName().asString().replace('.', '$');
        final String s = packageFqName.isRoot() ? relativeClassName : (packageFqName.asString().replace('.', '/') + "/" + relativeClassName);
        if (s == null) {
            $$$reportNull$$$0(3);
        }
        return s;
    }
    
    @NotNull
    public static JvmClassName byFqNameWithoutInnerClasses(@NotNull final FqName fqName) {
        if (fqName == null) {
            $$$reportNull$$$0(4);
        }
        final JvmClassName r = new JvmClassName(fqName.asString().replace('.', '/'));
        r.fqName = fqName;
        final JvmClassName jvmClassName = r;
        if (jvmClassName == null) {
            $$$reportNull$$$0(5);
        }
        return jvmClassName;
    }
    
    private JvmClassName(@NotNull final String internalName) {
        if (internalName == null) {
            $$$reportNull$$$0(7);
        }
        this.internalName = internalName;
    }
    
    @NotNull
    public FqName getFqNameForTopLevelClassMaybeWithDollars() {
        return new FqName(this.internalName.replace('/', '.'));
    }
    
    @NotNull
    public FqName getPackageFqName() {
        final int lastSlash = this.internalName.lastIndexOf("/");
        if (lastSlash == -1) {
            final FqName root = FqName.ROOT;
            if (root == null) {
                $$$reportNull$$$0(9);
            }
            return root;
        }
        return new FqName(this.internalName.substring(0, lastSlash).replace('/', '.'));
    }
    
    @NotNull
    public String getInternalName() {
        final String internalName = this.internalName;
        if (internalName == null) {
            $$$reportNull$$$0(10);
        }
        return internalName;
    }
    
    @Override
    public String toString() {
        return this.internalName;
    }
    
    @Override
    public boolean equals(final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.internalName.equals(((JvmClassName)o).internalName));
    }
    
    @Override
    public int hashCode() {
        return this.internalName.hashCode();
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] args = new Object[switch (n) {
            default -> 3;
            case 3,  5,  8,  9,  10 -> 2;
        }];
        switch (n) {
            default: {
                args[0] = "internalName";
                break;
            }
            case 1:
            case 2: {
                args[0] = "classId";
                break;
            }
            case 3:
            case 5:
            case 8:
            case 9:
            case 10: {
                args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
                break;
            }
            case 4:
            case 6: {
                args[0] = "fqName";
                break;
            }
        }
        switch (n) {
            default: {
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
                break;
            }
            case 3: {
                args[1] = "internalNameByClassId";
                break;
            }
            case 5: {
                args[1] = "byFqNameWithoutInnerClasses";
                break;
            }
            case 8: {
                args[1] = "getFqNameForClassNameWithoutDollars";
                break;
            }
            case 9: {
                args[1] = "getPackageFqName";
                break;
            }
            case 10: {
                args[1] = "getInternalName";
                break;
            }
        }
        switch (n) {
            default: {
                args[2] = "byInternalName";
                break;
            }
            case 1: {
                args[2] = "byClassId";
                break;
            }
            case 2: {
                args[2] = "internalNameByClassId";
                break;
            }
            case 3:
            case 5:
            case 8:
            case 9:
            case 10: {
                break;
            }
            case 4:
            case 6: {
                args[2] = "byFqNameWithoutInnerClasses";
                break;
            }
            case 7: {
                args[2] = "<init>";
                break;
            }
        }
        final String format2 = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 3,  5,  8,  9,  10 -> "@NotNull method %s.%s must not return null";
        }, args);
        throw switch (n) {
            default -> new IllegalArgumentException(format2);
            case 3,  5,  8,  9,  10 -> new IllegalStateException(format2);
        };
    }
}
