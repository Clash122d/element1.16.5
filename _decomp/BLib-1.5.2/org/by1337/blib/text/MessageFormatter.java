// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.text;

public class MessageFormatter
{
    public static String apply(final String source, final Object... args) {
        if (args == null || args.length == 0 || source == null) {
            return source;
        }
        if (!source.contains("{")) {
            return String.format(source, args);
        }
        final StringBuilder result = new StringBuilder();
        final StringReader reader = new StringReader(source);
        int argPos = 0;
        boolean insideBraces = false;
        final StringBuilder buffer = new StringBuilder();
        while (reader.hasNext()) {
            final char c = reader.next();
            if (c == '{') {
                insideBraces = true;
                result.append((CharSequence)buffer);
                buffer.setLength();
                buffer.append(c);
            }
            else if (c == '}' && insideBraces) {
                int pos;
                if (buffer.length() > 1) {
                    final String s = buffer.substring();
                    try {
                        pos = Integer.parseInt(s);
                    }
                    catch (final NumberFormatException e) {
                        pos = argPos;
                    }
                }
                else {
                    pos = argPos++;
                }
                if (pos < args.length) {
                    result.append(args[pos]);
                }
                else {
                    result.append((CharSequence)buffer);
                    result.append(c);
                }
                buffer.setLength();
                insideBraces = false;
            }
            else if (Character.isDigit(c) && insideBraces) {
                buffer.append(c);
            }
            else {
                result.append((CharSequence)buffer);
                buffer.setLength();
                result.append(c);
                insideBraces = false;
            }
        }
        result.append((CharSequence)buffer);
        return result.toString();
    }
    
    private static class StringReader
    {
        private final String string;
        private int pos;
        
        public StringReader(final String string) {
            this.string = string;
        }
        
        public char next() {
            return this.string.charAt(this.pos++);
        }
        
        public boolean hasNext() {
            return this.pos < this.string.length();
        }
        
        public int getPos() {
            return this.pos;
        }
    }
}
