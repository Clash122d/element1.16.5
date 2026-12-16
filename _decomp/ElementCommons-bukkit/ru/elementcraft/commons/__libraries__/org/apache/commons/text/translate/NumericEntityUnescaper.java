// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text.translate;

import java.util.Collections;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.ArrayUtils;
import java.util.EnumSet;

public class NumericEntityUnescaper extends CharSequenceTranslator
{
    private static final EnumSet<OPTION> DEFAULT_OPTIONS;
    private final EnumSet<OPTION> options;
    
    public NumericEntityUnescaper(final OPTION... options) {
        this.options = (ArrayUtils.isEmpty(options) ? NumericEntityUnescaper.DEFAULT_OPTIONS : EnumSet.copyOf(Arrays.asList(options)));
    }
    
    public boolean isSet(final OPTION option) {
        return this.options.contains(option);
    }
    
    @Override
    public int translate(final CharSequence input, final int index, final Writer writer) throws IOException {
        final int seqEnd = input.length();
        if (input.charAt(index) == '&' && index < seqEnd - 2 && input.charAt(index + 1) == '#') {
            int start = index + 2;
            boolean isHex = false;
            final char firstChar = input.charAt(start);
            if (firstChar == 'x' || firstChar == 'X') {
                ++start;
                isHex = true;
                if (start == seqEnd) {
                    return 0;
                }
            }
            int end;
            for (end = start; end < seqEnd && ((input.charAt(end) >= '0' && input.charAt(end) <= '9') || (input.charAt(end) >= 'a' && input.charAt(end) <= 'f') || (input.charAt(end) >= 'A' && input.charAt(end) <= 'F')); ++end) {}
            final boolean semiNext = end != seqEnd && input.charAt(end) == ';';
            if (!semiNext) {
                if (this.isSet(OPTION.semiColonRequired)) {
                    return 0;
                }
                if (this.isSet(OPTION.errorIfNoSemiColon)) {
                    throw new IllegalArgumentException("Semi-colon required at end of numeric entity");
                }
            }
            int entityValue;
            try {
                if (isHex) {
                    entityValue = Integer.parseInt(input.subSequence(start, end).toString(), 16);
                }
                else {
                    entityValue = Integer.parseInt(input.subSequence(start, end).toString(), 10);
                }
            }
            catch (final NumberFormatException nfe) {
                return 0;
            }
            if (entityValue > 65535) {
                final char[] chrs = Character.toChars(entityValue);
                writer.write(chrs[0]);
                writer.write(chrs[1]);
            }
            else {
                writer.write(entityValue);
            }
            return 2 + end - start + (isHex ? 1 : 0) + (semiNext ? 1 : 0);
        }
        return 0;
    }
    
    static {
        DEFAULT_OPTIONS = EnumSet.copyOf(Collections.singletonList(OPTION.semiColonRequired));
    }
    
    public enum OPTION
    {
        semiColonRequired, 
        semiColonOptional, 
        errorIfNoSemiColon;
    }
}
