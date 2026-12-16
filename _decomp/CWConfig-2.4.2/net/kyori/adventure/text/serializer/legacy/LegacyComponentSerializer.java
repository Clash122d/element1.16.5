// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.serializer.legacy;

import net.kyori.adventure.text.flattener.ComponentFlattener;
import net.kyori.adventure.text.format.Style;
import java.util.regex.Pattern;
import net.kyori.adventure.util.Buildable;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.ComponentSerializer;

public interface LegacyComponentSerializer extends ComponentSerializer<Component, TextComponent, String>, Buildable<LegacyComponentSerializer, Builder>
{
    public static final char SECTION_CHAR = '§';
    public static final char AMPERSAND_CHAR = '&';
    public static final char HEX_CHAR = '#';
    
    default LegacyComponentSerializer legacySection() {
        return LegacyComponentSerializerImpl.SECTION_SERIALIZER;
    }
    
    default LegacyComponentSerializer legacyAmpersand() {
        return LegacyComponentSerializerImpl.AMPERSAND_SERIALIZER;
    }
    
    default LegacyComponentSerializer legacy(final char legacyCharacter) {
        if (legacyCharacter == '§') {
            return legacySection();
        }
        if (legacyCharacter == '&') {
            return legacyAmpersand();
        }
        return builder().character(legacyCharacter).build();
    }
    
    default LegacyFormat parseChar(final char character) {
        return LegacyComponentSerializerImpl.legacyFormat(character);
    }
    
    default Builder builder() {
        return new LegacyComponentSerializerImpl.BuilderImpl();
    }
    
    TextComponent deserialize(final String input);
    
    String serialize(final Component component);
    
    public interface Builder extends Buildable.Builder<LegacyComponentSerializer>
    {
        Builder character(final char legacyCharacter);
        
        Builder hexCharacter(final char legacyHexCharacter);
        
        Builder extractUrls();
        
        Builder extractUrls(final Pattern pattern);
        
        Builder extractUrls(final Style style);
        
        Builder extractUrls(final Pattern pattern, final Style style);
        
        Builder hexColors();
        
        Builder useUnusualXRepeatedCharacterHexFormat();
        
        Builder flattener(final ComponentFlattener flattener);
        
        LegacyComponentSerializer build();
    }
}
