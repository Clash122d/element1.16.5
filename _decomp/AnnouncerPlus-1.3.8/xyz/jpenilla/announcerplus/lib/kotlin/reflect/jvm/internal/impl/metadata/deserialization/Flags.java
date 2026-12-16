// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.protobuf.Internal;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;

public class Flags
{
    public static final BooleanFlagField SUSPEND_TYPE;
    public static final BooleanFlagField DEFINITELY_NOT_NULL_TYPE;
    public static final BooleanFlagField HAS_ANNOTATIONS;
    public static final FlagField<ProtoBuf.Visibility> VISIBILITY;
    public static final FlagField<ProtoBuf.Modality> MODALITY;
    public static final FlagField<ProtoBuf.Class.Kind> CLASS_KIND;
    public static final BooleanFlagField IS_INNER;
    public static final BooleanFlagField IS_DATA;
    public static final BooleanFlagField IS_EXTERNAL_CLASS;
    public static final BooleanFlagField IS_EXPECT_CLASS;
    public static final BooleanFlagField IS_VALUE_CLASS;
    public static final BooleanFlagField IS_FUN_INTERFACE;
    public static final BooleanFlagField HAS_ENUM_ENTRIES;
    public static final BooleanFlagField IS_SECONDARY;
    public static final BooleanFlagField IS_CONSTRUCTOR_WITH_NON_STABLE_PARAMETER_NAMES;
    public static final FlagField<ProtoBuf.MemberKind> MEMBER_KIND;
    public static final BooleanFlagField IS_OPERATOR;
    public static final BooleanFlagField IS_INFIX;
    public static final BooleanFlagField IS_INLINE;
    public static final BooleanFlagField IS_TAILREC;
    public static final BooleanFlagField IS_EXTERNAL_FUNCTION;
    public static final BooleanFlagField IS_SUSPEND;
    public static final BooleanFlagField IS_EXPECT_FUNCTION;
    public static final BooleanFlagField IS_FUNCTION_WITH_NON_STABLE_PARAMETER_NAMES;
    public static final BooleanFlagField IS_VAR;
    public static final BooleanFlagField HAS_GETTER;
    public static final BooleanFlagField HAS_SETTER;
    public static final BooleanFlagField IS_CONST;
    public static final BooleanFlagField IS_LATEINIT;
    public static final BooleanFlagField HAS_CONSTANT;
    public static final BooleanFlagField IS_EXTERNAL_PROPERTY;
    public static final BooleanFlagField IS_DELEGATED;
    public static final BooleanFlagField IS_EXPECT_PROPERTY;
    public static final BooleanFlagField DECLARES_DEFAULT_VALUE;
    public static final BooleanFlagField IS_CROSSINLINE;
    public static final BooleanFlagField IS_NOINLINE;
    public static final BooleanFlagField IS_NOT_DEFAULT;
    public static final BooleanFlagField IS_EXTERNAL_ACCESSOR;
    public static final BooleanFlagField IS_INLINE_ACCESSOR;
    public static final BooleanFlagField IS_NEGATED;
    public static final BooleanFlagField IS_NULL_CHECK_PREDICATE;
    public static final BooleanFlagField IS_UNSIGNED;
    
    public static int getAccessorFlags(final boolean hasAnnotations, @NotNull final ProtoBuf.Visibility visibility, @NotNull final ProtoBuf.Modality modality, final boolean isNotDefault, final boolean isExternal, final boolean isInlineAccessor) {
        if (visibility == null) {
            $$$reportNull$$$0(10);
        }
        if (modality == null) {
            $$$reportNull$$$0(11);
        }
        return Flags.HAS_ANNOTATIONS.toFlags(hasAnnotations) | Flags.MODALITY.toFlags(modality) | Flags.VISIBILITY.toFlags(visibility) | Flags.IS_NOT_DEFAULT.toFlags(isNotDefault) | Flags.IS_EXTERNAL_ACCESSOR.toFlags(isExternal) | Flags.IS_INLINE_ACCESSOR.toFlags(isInlineAccessor);
    }
    
    static {
        SUSPEND_TYPE = FlagField.booleanFirst();
        DEFINITELY_NOT_NULL_TYPE = FlagField.booleanAfter(Flags.SUSPEND_TYPE);
        HAS_ANNOTATIONS = FlagField.booleanFirst();
        VISIBILITY = FlagField.after(Flags.HAS_ANNOTATIONS, ProtoBuf.Visibility.values());
        MODALITY = FlagField.after(Flags.VISIBILITY, ProtoBuf.Modality.values());
        CLASS_KIND = FlagField.after(Flags.MODALITY, ProtoBuf.Class.Kind.values());
        IS_INNER = FlagField.booleanAfter(Flags.CLASS_KIND);
        IS_DATA = FlagField.booleanAfter(Flags.IS_INNER);
        IS_EXTERNAL_CLASS = FlagField.booleanAfter(Flags.IS_DATA);
        IS_EXPECT_CLASS = FlagField.booleanAfter(Flags.IS_EXTERNAL_CLASS);
        IS_VALUE_CLASS = FlagField.booleanAfter(Flags.IS_EXPECT_CLASS);
        IS_FUN_INTERFACE = FlagField.booleanAfter(Flags.IS_VALUE_CLASS);
        HAS_ENUM_ENTRIES = FlagField.booleanAfter(Flags.IS_FUN_INTERFACE);
        IS_SECONDARY = FlagField.booleanAfter(Flags.VISIBILITY);
        IS_CONSTRUCTOR_WITH_NON_STABLE_PARAMETER_NAMES = FlagField.booleanAfter(Flags.IS_SECONDARY);
        MEMBER_KIND = FlagField.after(Flags.MODALITY, ProtoBuf.MemberKind.values());
        IS_OPERATOR = FlagField.booleanAfter(Flags.MEMBER_KIND);
        IS_INFIX = FlagField.booleanAfter(Flags.IS_OPERATOR);
        IS_INLINE = FlagField.booleanAfter(Flags.IS_INFIX);
        IS_TAILREC = FlagField.booleanAfter(Flags.IS_INLINE);
        IS_EXTERNAL_FUNCTION = FlagField.booleanAfter(Flags.IS_TAILREC);
        IS_SUSPEND = FlagField.booleanAfter(Flags.IS_EXTERNAL_FUNCTION);
        IS_EXPECT_FUNCTION = FlagField.booleanAfter(Flags.IS_SUSPEND);
        IS_FUNCTION_WITH_NON_STABLE_PARAMETER_NAMES = FlagField.booleanAfter(Flags.IS_EXPECT_FUNCTION);
        IS_VAR = FlagField.booleanAfter(Flags.MEMBER_KIND);
        HAS_GETTER = FlagField.booleanAfter(Flags.IS_VAR);
        HAS_SETTER = FlagField.booleanAfter(Flags.HAS_GETTER);
        IS_CONST = FlagField.booleanAfter(Flags.HAS_SETTER);
        IS_LATEINIT = FlagField.booleanAfter(Flags.IS_CONST);
        HAS_CONSTANT = FlagField.booleanAfter(Flags.IS_LATEINIT);
        IS_EXTERNAL_PROPERTY = FlagField.booleanAfter(Flags.HAS_CONSTANT);
        IS_DELEGATED = FlagField.booleanAfter(Flags.IS_EXTERNAL_PROPERTY);
        IS_EXPECT_PROPERTY = FlagField.booleanAfter(Flags.IS_DELEGATED);
        DECLARES_DEFAULT_VALUE = FlagField.booleanAfter(Flags.HAS_ANNOTATIONS);
        IS_CROSSINLINE = FlagField.booleanAfter(Flags.DECLARES_DEFAULT_VALUE);
        IS_NOINLINE = FlagField.booleanAfter(Flags.IS_CROSSINLINE);
        IS_NOT_DEFAULT = FlagField.booleanAfter(Flags.MODALITY);
        IS_EXTERNAL_ACCESSOR = FlagField.booleanAfter(Flags.IS_NOT_DEFAULT);
        IS_INLINE_ACCESSOR = FlagField.booleanAfter(Flags.IS_EXTERNAL_ACCESSOR);
        IS_NEGATED = FlagField.booleanFirst();
        IS_NULL_CHECK_PREDICATE = FlagField.booleanAfter(Flags.IS_NEGATED);
        IS_UNSIGNED = FlagField.booleanFirst();
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final String format = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        final Object[] args = new Object[3];
        switch (n) {
            default: {
                args[0] = "visibility";
                break;
            }
            case 1:
            case 5:
            case 8:
            case 11: {
                args[0] = "modality";
                break;
            }
            case 2: {
                args[0] = "kind";
                break;
            }
            case 6:
            case 9: {
                args[0] = "memberKind";
                break;
            }
        }
        args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags";
        switch (n) {
            default: {
                args[2] = "getClassFlags";
                break;
            }
            case 3: {
                args[2] = "getConstructorFlags";
                break;
            }
            case 4:
            case 5:
            case 6: {
                args[2] = "getFunctionFlags";
                break;
            }
            case 7:
            case 8:
            case 9: {
                args[2] = "getPropertyFlags";
                break;
            }
            case 10:
            case 11: {
                args[2] = "getAccessorFlags";
                break;
            }
        }
        throw new IllegalArgumentException(String.format(format, args));
    }
    
    public abstract static class FlagField<E>
    {
        public final int offset;
        public final int bitWidth;
        
        public static <E extends Internal.EnumLite> FlagField<E> after(final FlagField<?> previousField, final E[] values) {
            final int offset = previousField.offset + previousField.bitWidth;
            return new EnumLiteFlagField<E>(offset, values);
        }
        
        public static BooleanFlagField booleanFirst() {
            return new BooleanFlagField(0);
        }
        
        public static BooleanFlagField booleanAfter(final FlagField<?> previousField) {
            final int offset = previousField.offset + previousField.bitWidth;
            return new BooleanFlagField(offset);
        }
        
        private FlagField(final int offset, final int bitWidth) {
            this.offset = offset;
            this.bitWidth = bitWidth;
        }
        
        public abstract E get(final int p0);
        
        public abstract int toFlags(final E p0);
    }
    
    public static class BooleanFlagField extends FlagField<Boolean>
    {
        public BooleanFlagField(final int offset) {
            super(offset, 1);
        }
        
        @NotNull
        @Override
        public Boolean get(final int flags) {
            final Boolean value = (flags & 1 << this.offset) != 0x0;
            if (value == null) {
                $$$reportNull$$$0(0);
            }
            return value;
        }
        
        @Override
        public int toFlags(final Boolean value) {
            return value ? (1 << this.offset) : 0;
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField", "get"));
        }
    }
    
    private static class EnumLiteFlagField<E extends Internal.EnumLite> extends FlagField<E>
    {
        private final E[] values;
        
        public EnumLiteFlagField(final int offset, final E[] values) {
            super(offset, bitWidth(values));
            this.values = values;
        }
        
        private static <E> int bitWidth(@NotNull final E[] enumEntries) {
            if (enumEntries == null) {
                $$$reportNull$$$0(0);
            }
            final int length = enumEntries.length - 1;
            if (length == 0) {
                return 1;
            }
            for (int i = 31; i >= 0; --i) {
                if ((length & 1 << i) != 0x0) {
                    return i + 1;
                }
            }
            throw new IllegalStateException("Empty enum: " + enumEntries.getClass());
        }
        
        @Nullable
        @Override
        public E get(final int flags) {
            final int maskUnshifted = (1 << this.bitWidth) - 1;
            final int mask = maskUnshifted << this.offset;
            final int value = (flags & mask) >> this.offset;
            for (final E e : this.values) {
                if (e.getNumber() == value) {
                    return e;
                }
            }
            return null;
        }
        
        @Override
        public int toFlags(final E value) {
            return value.getNumber() << this.offset;
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "enumEntries", "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField", "bitWidth"));
        }
    }
}
