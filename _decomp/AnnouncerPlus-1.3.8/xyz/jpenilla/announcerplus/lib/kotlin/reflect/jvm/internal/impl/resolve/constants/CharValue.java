// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.Arrays;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;

public final class CharValue extends IntegerValueConstant<Character>
{
    public CharValue(final char value) {
        super(value);
    }
    
    @NotNull
    @Override
    public SimpleType getType(@NotNull final ModuleDescriptor module) {
        Intrinsics.checkNotNullParameter(module, "module");
        final SimpleType charType = module.getBuiltIns().getCharType();
        Intrinsics.checkNotNullExpressionValue(charType, "getCharType(...)");
        return charType;
    }
    
    @NotNull
    @Override
    public String toString() {
        final String format = "\\u%04X ('%s')";
        final Object[] original = { this.getValue(), this.getPrintablePart(this.getValue()) };
        final String format2 = String.format(format, Arrays.copyOf(original, original.length));
        Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
        return format2;
    }
    
    private final String getPrintablePart(final char c) {
        return (c == '\b') ? "\\b" : ((c == '\t') ? "\\t" : ((c == '\n') ? "\\n" : ((c == '\f') ? "\\f" : ((c == '\r') ? "\\r" : (this.isPrintableUnicode(c) ? String.valueOf(c) : "?")))));
    }
    
    private final boolean isPrintableUnicode(final char c) {
        final byte t = (byte)Character.getType(c);
        return t != 0 && t != 13 && t != 14 && t != 15 && t != 16 && t != 18 && t != 19;
    }
}
