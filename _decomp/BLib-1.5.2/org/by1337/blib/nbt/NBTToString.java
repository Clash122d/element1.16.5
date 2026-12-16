// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nbt;

import java.lang.reflect.Array;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import org.by1337.blib.nbt.impl.ListNBT;
import java.util.Map;
import org.by1337.blib.nbt.impl.CompoundTag;
import org.by1337.blib.nbt.impl.StringNBT;
import org.by1337.blib.nbt.impl.ShortNBT;
import org.by1337.blib.nbt.impl.LongNBT;
import org.by1337.blib.nbt.impl.IntNBT;
import org.by1337.blib.nbt.impl.FloatNBT;
import org.by1337.blib.nbt.impl.DoubleNBT;
import org.by1337.blib.nbt.impl.ByteNBT;
import org.by1337.blib.nbt.impl.LongArrNBT;
import org.by1337.blib.nbt.impl.IntArrNBT;
import java.util.Iterator;
import org.by1337.blib.nbt.impl.ByteArrNBT;

public class NBTToString
{
    public static String toString(final NBT nbt, final NBTToStringStyle style) {
        return appendNBT(nbt, style, new StringBuilder(), 0).toString();
    }
    
    @CanIgnoreReturnValue
    public static StringBuilder appendNBT(final NBT nbt, final NBTToStringStyle style, final StringBuilder sb, final int lvl) {
        if (nbt instanceof final ByteArrNBT byteArrNBT) {
            appendArray(new ArrayIterator(byteArrNBT.getValue()), lvl, style, sb, "B", "B");
        }
        else if (nbt instanceof final IntArrNBT intArrNBT) {
            appendArray(new ArrayIterator(intArrNBT.getValue()), lvl, style, sb, "I", "");
        }
        else if (nbt instanceof final LongArrNBT longArrNBT) {
            appendArray(new ArrayIterator(longArrNBT.getValue()), lvl, style, sb, "L", "L");
        }
        else if (nbt instanceof final ByteNBT byteNBT) {
            appendNumber(byteNBT.getValue(), style, sb, "b");
        }
        else if (nbt instanceof final DoubleNBT doubleNBT) {
            appendNumber(doubleNBT.getValue(), style, sb, "d");
        }
        else if (nbt instanceof final FloatNBT floatNBT) {
            appendNumber(floatNBT.getValue(), style, sb, "f");
        }
        else if (nbt instanceof final IntNBT intNBT) {
            appendNumber(intNBT.getValue(), style, sb, "");
        }
        else if (nbt instanceof final LongNBT longNBT) {
            appendNumber(longNBT.getValue(), style, sb, "L");
        }
        else if (nbt instanceof final ShortNBT shortNBT) {
            appendNumber(shortNBT.getValue(), style, sb, "s");
        }
        else if (nbt instanceof final StringNBT stringNBT) {
            sb.append(quoteAndEscape(stringNBT.getValue(), style.isJson()));
        }
        else if (nbt instanceof final CompoundTag compoundTag) {
            final String line = style.isCompact() ? "" : "\n";
            final String space = " ".repeat(style.isCompact() ? 0 : (lvl + 4));
            sb.append("{").append(line);
            for (final Map.Entry<String, NBT> entry : compoundTag.getTags().entrySet()) {
                sb.append(space);
                if (style.isJson()) {
                    sb.append(quoteAndEscape(entry.getKey(), true));
                }
                else {
                    sb.append(quoteAndEscapeIfNeed(entry.getKey(), false));
                }
                sb.append(":");
                if (!style.isCompact()) {
                    sb.append(" ");
                }
                appendNBT(entry.getValue(), style, sb, lvl + 4);
                sb.append(",").append(line);
            }
            if (!compoundTag.getTags().isEmpty()) {
                sb.setLength();
            }
            sb.append(line).append(" ".repeat(style.isCompact() ? 0 : lvl)).append("}");
        }
        else if (nbt instanceof final ListNBT listNBT) {
            final Iterator<NBT> iterator = listNBT.iterator();
            appendArray(new Iterator<String>() {
                @Override
                public boolean hasNext() {
                    return iterator.hasNext();
                }
                
                @Override
                public String next() {
                    return NBTToString.appendNBT(iterator.next(), style, new StringBuilder(), lvl + 4).toString();
                }
            }, lvl, style, sb, "", "");
        }
        return sb;
    }
    
    @CanIgnoreReturnValue
    public static StringBuilder appendNumber(final Number number, final NBTToStringStyle style, final StringBuilder sb, final String nbtSymbol) {
        sb.append(number);
        if (!style.isJson()) {
            sb.append(nbtSymbol);
        }
        return sb;
    }
    
    @CanIgnoreReturnValue
    private static StringBuilder appendArray(final Iterator<String> iterator, final int lvl, final NBTToStringStyle style, final StringBuilder sb, final String arraySymbol, final String typeSymbol) {
        final String space = " ".repeat(style.isCompact() ? 0 : (lvl + 4));
        final String line = style.isCompact() ? "" : "\n";
        sb.append("[").append(line);
        if (!style.isJson() && !arraySymbol.isEmpty()) {
            sb.append(space).append(arraySymbol).append(";").append(line);
        }
        final boolean isEmpty = !iterator.hasNext();
        while (iterator.hasNext()) {
            sb.append(space).append(iterator.next());
            if (!style.isJson()) {
                sb.append(typeSymbol);
            }
            sb.append(",").append(line);
        }
        if (!isEmpty) {
            sb.setLength();
            sb.append(line);
        }
        sb.append(" ".repeat(style.isCompact() ? 0 : lvl)).append("]");
        return sb;
    }
    
    public static String quoteAndEscapeIfNeed(final String name, final boolean json) {
        return (name.contains("'") || name.contains("\"") || name.contains("\\") || name.contains("{") || name.contains("}") || name.contains(":") || name.contains("[") || name.contains("]") || name.contains(";") || name.contains(" ") || name.contains(",")) ? quoteAndEscape(name, json) : name;
    }
    
    public static String quoteAndEscape(final String raw, final boolean json) {
        final StringBuilder result = new StringBuilder(" ");
        int quoteChar = 0;
        for (int i = 0; i < raw.length(); ++i) {
            final char currentChar = raw.charAt(i);
            switch (currentChar) {
                case '\\': {
                    result.append("\\\\");
                    break;
                }
                case '\n': {
                    result.append("\\n");
                    break;
                }
                case '\t': {
                    result.append("\\t");
                    break;
                }
                case '\b': {
                    result.append("\\b");
                    break;
                }
                case '\r': {
                    result.append("\\r");
                    break;
                }
                case '\f': {
                    result.append("\\f");
                    break;
                }
                case '\"':
                case '\'': {
                    if (quoteChar == 0) {
                        quoteChar = ((currentChar == '\"') ? 39 : 34);
                    }
                    if (json) {
                        quoteChar = 34;
                    }
                    if (quoteChar == currentChar) {
                        result.append('\\');
                    }
                    result.append(currentChar);
                    break;
                }
                default: {
                    result.append(currentChar);
                    break;
                }
            }
        }
        if (quoteChar == 0) {
            quoteChar = 34;
        }
        result.setCharAt();
        result.append((char)quoteChar);
        return result.toString();
    }
    
    private static class ArrayIterator implements Iterator<String>
    {
        private final Object array;
        private int pos;
        
        public ArrayIterator(final Object array) {
            this.array = array;
        }
        
        @Override
        public boolean hasNext() {
            return Array.getLength(this.array) > this.pos;
        }
        
        @Override
        public String next() {
            return String.valueOf(Array.get(this.array, this.pos++));
        }
    }
}
