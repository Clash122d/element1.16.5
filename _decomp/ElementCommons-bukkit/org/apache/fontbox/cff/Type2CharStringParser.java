// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.cff;

import java.util.ArrayList;
import java.io.IOException;
import java.util.Locale;
import java.util.List;

public class Type2CharStringParser
{
    private int hstemCount;
    private int vstemCount;
    private List<Object> sequence;
    private final String fontName;
    private final String glyphName;
    
    public Type2CharStringParser(final String fontName, final String glyphName) {
        this.hstemCount = 0;
        this.vstemCount = 0;
        this.sequence = null;
        this.fontName = fontName;
        this.glyphName = glyphName;
    }
    
    public Type2CharStringParser(final String fontName, final int cid) {
        this.hstemCount = 0;
        this.vstemCount = 0;
        this.sequence = null;
        this.fontName = fontName;
        this.glyphName = String.format(Locale.US, "%04x", cid);
    }
    
    public List<Object> parse(final byte[] bytes, final byte[][] globalSubrIndex, final byte[][] localSubrIndex) throws IOException {
        return this.parse(bytes, globalSubrIndex, localSubrIndex, true);
    }
    
    private List<Object> parse(final byte[] bytes, final byte[][] globalSubrIndex, final byte[][] localSubrIndex, final boolean init) throws IOException {
        if (init) {
            this.hstemCount = 0;
            this.vstemCount = 0;
            this.sequence = new ArrayList<Object>();
        }
        final DataInput input = new DataInput(bytes);
        final boolean localSubroutineIndexProvided = localSubrIndex != null && localSubrIndex.length > 0;
        final boolean globalSubroutineIndexProvided = globalSubrIndex != null && globalSubrIndex.length > 0;
        while (input.hasRemaining()) {
            final int b0 = input.readUnsignedByte();
            if (b0 == 10 && localSubroutineIndexProvided) {
                final Integer operand = this.sequence.remove(this.sequence.size() - 1);
                int bias = 0;
                final int nSubrs = localSubrIndex.length;
                if (nSubrs < 1240) {
                    bias = 107;
                }
                else if (nSubrs < 33900) {
                    bias = 1131;
                }
                else {
                    bias = 32768;
                }
                final int subrNumber = bias + operand;
                if (subrNumber >= localSubrIndex.length) {
                    continue;
                }
                final byte[] subrBytes = localSubrIndex[subrNumber];
                this.parse(subrBytes, globalSubrIndex, localSubrIndex, false);
                final Object lastItem = this.sequence.get(this.sequence.size() - 1);
                if (!(lastItem instanceof CharStringCommand) || ((CharStringCommand)lastItem).getKey().getValue()[0] != 11) {
                    continue;
                }
                this.sequence.remove(this.sequence.size() - 1);
            }
            else if (b0 == 29 && globalSubroutineIndexProvided) {
                final Integer operand = this.sequence.remove(this.sequence.size() - 1);
                final int nSubrs = globalSubrIndex.length;
                int bias;
                if (nSubrs < 1240) {
                    bias = 107;
                }
                else if (nSubrs < 33900) {
                    bias = 1131;
                }
                else {
                    bias = 32768;
                }
                final int subrNumber = bias + operand;
                if (subrNumber >= globalSubrIndex.length) {
                    continue;
                }
                final byte[] subrBytes = globalSubrIndex[subrNumber];
                this.parse(subrBytes, globalSubrIndex, localSubrIndex, false);
                final Object lastItem = this.sequence.get(this.sequence.size() - 1);
                if (!(lastItem instanceof CharStringCommand) || ((CharStringCommand)lastItem).getKey().getValue()[0] != 11) {
                    continue;
                }
                this.sequence.remove(this.sequence.size() - 1);
            }
            else if (b0 >= 0 && b0 <= 27) {
                this.sequence.add(this.readCommand(b0, input));
            }
            else if (b0 == 28) {
                this.sequence.add(this.readNumber(b0, input));
            }
            else if (b0 >= 29 && b0 <= 31) {
                this.sequence.add(this.readCommand(b0, input));
            }
            else {
                if (b0 < 32 || b0 > 255) {
                    throw new IllegalArgumentException();
                }
                this.sequence.add(this.readNumber(b0, input));
            }
        }
        return this.sequence;
    }
    
    private CharStringCommand readCommand(final int b0, final DataInput input) throws IOException {
        if (b0 == 1 || b0 == 18) {
            this.hstemCount += this.peekNumbers().size() / 2;
        }
        else if (b0 == 3 || b0 == 19 || b0 == 20 || b0 == 23) {
            this.vstemCount += this.peekNumbers().size() / 2;
        }
        if (b0 == 12) {
            final int b = input.readUnsignedByte();
            return new CharStringCommand(b0, b);
        }
        if (b0 == 19 || b0 == 20) {
            final int[] value = new int[1 + this.getMaskLength()];
            value[0] = b0;
            for (int i = 1; i < value.length; ++i) {
                value[i] = input.readUnsignedByte();
            }
            return new CharStringCommand(value);
        }
        return new CharStringCommand(b0);
    }
    
    private Number readNumber(final int b0, final DataInput input) throws IOException {
        if (b0 == 28) {
            return input.readShort();
        }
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
            final short value = input.readShort();
            final double fraction = input.readUnsignedShort() / 65535.0;
            return value + fraction;
        }
        throw new IllegalArgumentException();
    }
    
    private int getMaskLength() {
        final int hintCount = this.hstemCount + this.vstemCount;
        int length = hintCount / 8;
        if (hintCount % 8 > 0) {
            ++length;
        }
        return length;
    }
    
    private List<Number> peekNumbers() {
        final List<Number> numbers = new ArrayList<Number>();
        for (int i = this.sequence.size() - 1; i > -1; --i) {
            final Object object = this.sequence.get(i);
            if (!(object instanceof Number)) {
                return numbers;
            }
            numbers.add(0, (Number)object);
        }
        return numbers;
    }
}
