// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text.translate;

import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.Validate;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.io.Writer;
import java.io.StringWriter;
import java.util.Locale;

public abstract class CharSequenceTranslator
{
    static final char[] HEX_DIGITS;
    
    public static String hex(final int codePoint) {
        return Integer.toHexString(codePoint).toUpperCase(Locale.ENGLISH);
    }
    
    public final String translate(final CharSequence input) {
        if (input == null) {
            return null;
        }
        try {
            final StringWriter writer = new StringWriter(input.length() * 2);
            this.translate(input, writer);
            return writer.toString();
        }
        catch (final IOException ioe) {
            throw new UncheckedIOException(ioe);
        }
    }
    
    public abstract int translate(final CharSequence p0, final int p1, final Writer p2) throws IOException;
    
    public final void translate(final CharSequence input, final Writer writer) throws IOException {
        Validate.isTrue(writer != null, "The Writer must not be null", new Object[0]);
        if (input == null) {
            return;
        }
        int pos = 0;
        final int len = input.length();
        while (pos < len) {
            final int consumed = this.translate(input, pos, writer);
            if (consumed == 0) {
                final char c1 = input.charAt(pos);
                writer.write(c1);
                ++pos;
                if (!Character.isHighSurrogate(c1) || pos >= len) {
                    continue;
                }
                final char c2 = input.charAt(pos);
                if (!Character.isLowSurrogate(c2)) {
                    continue;
                }
                writer.write(c2);
                ++pos;
            }
            else {
                for (int pt = 0; pt < consumed; ++pt) {
                    pos += Character.charCount(Character.codePointAt(input, pos));
                }
            }
        }
    }
    
    public final CharSequenceTranslator with(final CharSequenceTranslator... translators) {
        final CharSequenceTranslator[] newArray = new CharSequenceTranslator[translators.length + 1];
        newArray[0] = this;
        System.arraycopy(translators, 0, newArray, 1, translators.length);
        return new AggregateTranslator(newArray);
    }
    
    static {
        HEX_DIGITS = new char[] { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F' };
    }
}
