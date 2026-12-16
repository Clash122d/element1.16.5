// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.cff;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.Deque;
import java.util.ArrayDeque;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class Type1CharStringParser
{
    private static final Log LOG;
    static final int RETURN = 11;
    static final int CALLSUBR = 10;
    static final int TWO_BYTE = 12;
    static final int CALLOTHERSUBR = 16;
    static final int POP = 17;
    private final String fontName;
    private final String glyphName;
    
    public Type1CharStringParser(final String fontName, final String glyphName) {
        this.fontName = fontName;
        this.glyphName = glyphName;
    }
    
    public List<Object> parse(final byte[] bytes, final List<byte[]> subrs) throws IOException {
        return this.parse(bytes, subrs, new ArrayList<Object>());
    }
    
    private List<Object> parse(final byte[] bytes, final List<byte[]> subrs, final List<Object> sequence) throws IOException {
        final DataInput input = new DataInput(bytes);
        while (input.hasRemaining()) {
            final int b0 = input.readUnsignedByte();
            if (b0 == 10) {
                final Object obj = sequence.remove(sequence.size() - 1);
                if (!(obj instanceof Integer)) {
                    Type1CharStringParser.LOG.warn("Parameter " + obj + " for CALLSUBR is ignored, integer expected in glyph '" + this.glyphName + "' of font " + this.fontName);
                }
                else {
                    final Integer operand = (Integer)obj;
                    if (operand >= 0 && operand < subrs.size()) {
                        final byte[] subrBytes = subrs.get(operand);
                        this.parse(subrBytes, subrs, sequence);
                        final Object lastItem = sequence.get(sequence.size() - 1);
                        if (!(lastItem instanceof CharStringCommand) || ((CharStringCommand)lastItem).getKey().getValue()[0] != 11) {
                            continue;
                        }
                        sequence.remove(sequence.size() - 1);
                    }
                    else {
                        Type1CharStringParser.LOG.warn("CALLSUBR is ignored, operand: " + operand + ", subrs.size(): " + subrs.size() + " in glyph '" + this.glyphName + "' of font " + this.fontName);
                        while (sequence.get(sequence.size() - 1) instanceof Integer) {
                            sequence.remove(sequence.size() - 1);
                        }
                    }
                }
            }
            else if (b0 == 12 && input.peekUnsignedByte(0) == 16) {
                input.readByte();
                final Integer othersubrNum = sequence.remove(sequence.size() - 1);
                final Integer numArgs = sequence.remove(sequence.size() - 1);
                final Deque<Integer> results = new ArrayDeque<Integer>();
                switch (othersubrNum) {
                    case 0: {
                        results.push(removeInteger(sequence));
                        results.push(removeInteger(sequence));
                        sequence.remove(sequence.size() - 1);
                        sequence.add(0);
                        sequence.add(new CharStringCommand(12, 16));
                        break;
                    }
                    case 1: {
                        sequence.add(1);
                        sequence.add(new CharStringCommand(12, 16));
                        break;
                    }
                    case 3: {
                        results.push(removeInteger(sequence));
                        break;
                    }
                    default: {
                        for (int i = 0; i < numArgs; ++i) {
                            results.push(removeInteger(sequence));
                        }
                        break;
                    }
                }
                while (input.peekUnsignedByte(0) == 12 && input.peekUnsignedByte(1) == 17) {
                    input.readByte();
                    input.readByte();
                    sequence.add(results.pop());
                }
                if (results.size() <= 0) {
                    continue;
                }
                Type1CharStringParser.LOG.warn("Value left on the PostScript stack in glyph " + this.glyphName + " of font " + this.fontName);
            }
            else if (b0 >= 0 && b0 <= 31) {
                sequence.add(this.readCommand(input, b0));
            }
            else {
                if (b0 < 32 || b0 > 255) {
                    throw new IllegalArgumentException();
                }
                sequence.add(this.readNumber(input, b0));
            }
        }
        return sequence;
    }
    
    private static Integer removeInteger(final List<Object> sequence) throws IOException {
        final Object item = sequence.remove(sequence.size() - 1);
        if (item instanceof Integer) {
            return (Integer)item;
        }
        final CharStringCommand command = (CharStringCommand)item;
        if (command.getKey().getValue()[0] == 12 && command.getKey().getValue()[1] == 12) {
            final int a = sequence.remove(sequence.size() - 1);
            final int b = sequence.remove(sequence.size() - 1);
            return b / a;
        }
        throw new IOException("Unexpected char string command: " + command.getKey());
    }
    
    private CharStringCommand readCommand(final DataInput input, final int b0) throws IOException {
        if (b0 == 12) {
            final int b = input.readUnsignedByte();
            return new CharStringCommand(b0, b);
        }
        return new CharStringCommand(b0);
    }
    
    private Integer readNumber(final DataInput input, final int b0) throws IOException {
        if (b0 >= 32 && b0 <= 246) {
            return b0 - 139;
        }
        if (b0 >= 247 && b0 <= 250) {
            final int b = input.readUnsignedByte();
            return (b0 - 247) * 256 + b + 108;
        }
        if (b0 >= 251 && b0 <= 254) {
            final int b = input.readUnsignedByte();
            return -(b0 - 251) * 256 - b - 108;
        }
        if (b0 == 255) {
            return input.readInt();
        }
        throw new IllegalArgumentException();
    }
    
    static {
        LOG = LogFactory.getLog(Type1CharStringParser.class);
    }
}
