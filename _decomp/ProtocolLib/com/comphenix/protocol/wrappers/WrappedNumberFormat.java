// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers;

import com.comphenix.protocol.reflect.StructureModifier;
import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.reflect.FuzzyReflection;
import org.jetbrains.annotations.NotNull;
import com.comphenix.protocol.utility.MinecraftReflection;
import com.comphenix.protocol.reflect.accessors.ConstructorAccessor;

public class WrappedNumberFormat extends AbstractWrapper
{
    private static final Object BLANK;
    private static final ConstructorAccessor FIXED_CONSTRUCTOR;
    private static final ConstructorAccessor STYLED_CONSTRUCTOR;
    
    public static boolean isSupported() {
        return MinecraftReflection.getNumberFormatClass().isPresent();
    }
    
    public static WrappedNumberFormat fromHandle(final Object handle) {
        throwIfUnsupported();
        if (MinecraftReflection.getBlankFormatClass().get().isInstance(handle)) {
            return new Blank(handle);
        }
        if (MinecraftReflection.getFixedFormatClass().get().isInstance(handle)) {
            return new Fixed(handle);
        }
        if (MinecraftReflection.getStyledFormatClass().get().isInstance(handle)) {
            return new Styled(handle);
        }
        throw new IllegalArgumentException("handle is not a NumberFormat instance, but " + handle.getClass());
    }
    
    public static Blank blank() {
        throwIfUnsupported();
        return new Blank(WrappedNumberFormat.BLANK);
    }
    
    public static Fixed fixed(@NotNull final WrappedChatComponent content) {
        throwIfUnsupported();
        final Object handle = WrappedNumberFormat.FIXED_CONSTRUCTOR.invoke(content.getHandle());
        return new Fixed(handle);
    }
    
    public static Styled styled(@NotNull final WrappedComponentStyle style) {
        throwIfUnsupported();
        final Object handle = WrappedNumberFormat.STYLED_CONSTRUCTOR.invoke(style.getHandle());
        return new Styled(handle);
    }
    
    private static void throwIfUnsupported() {
        if (!isSupported()) {
            throw new IllegalStateException("NumberFormat classes don't exist on this server version");
        }
    }
    
    private WrappedNumberFormat(final Class<?> handleType) {
        super(handleType);
    }
    
    static {
        if (!isSupported()) {
            BLANK = null;
            FIXED_CONSTRUCTOR = null;
            STYLED_CONSTRUCTOR = null;
        }
        else {
            final Class<?> blankClass = MinecraftReflection.getBlankFormatClass().get();
            final FuzzyReflection fuzzyBlank = FuzzyReflection.fromClass(blankClass, true);
            BLANK = Accessors.getFieldAccessor(fuzzyBlank.getFieldByType("INSTANCE", blankClass)).get(null);
            FIXED_CONSTRUCTOR = Accessors.getConstructorAccessor(MinecraftReflection.getFixedFormatClass().get(), MinecraftReflection.getIChatBaseComponentClass());
            STYLED_CONSTRUCTOR = Accessors.getConstructorAccessor(MinecraftReflection.getStyledFormatClass().get(), MinecraftReflection.getComponentStyleClass());
        }
    }
    
    public static class Blank extends WrappedNumberFormat
    {
        private Blank(final Object handle) {
            super(MinecraftReflection.getBlankFormatClass().get(), null);
            this.setHandle(handle);
        }
    }
    
    public static class Fixed extends WrappedNumberFormat
    {
        private final StructureModifier<Object> modifier;
        
        private Fixed(final Object handle) {
            super(MinecraftReflection.getFixedFormatClass().get(), null);
            this.setHandle(handle);
            this.modifier = new StructureModifier<Object>(handle.getClass()).withTarget(handle);
        }
        
        public WrappedChatComponent getContent() {
            final Object handle = this.modifier.withType(MinecraftReflection.getIChatBaseComponentClass()).read(0);
            return WrappedChatComponent.fromHandle(handle);
        }
    }
    
    public static class Styled extends WrappedNumberFormat
    {
        private final StructureModifier<Object> modifier;
        
        private Styled(final Object handle) {
            super(MinecraftReflection.getStyledFormatClass().get(), null);
            this.setHandle(handle);
            this.modifier = new StructureModifier<Object>(handle.getClass()).withTarget(handle);
        }
        
        public WrappedComponentStyle getStyle() {
            final Object handle = this.modifier.withType(MinecraftReflection.getComponentStyleClass()).read(0);
            return new WrappedComponentStyle(handle);
        }
    }
}
