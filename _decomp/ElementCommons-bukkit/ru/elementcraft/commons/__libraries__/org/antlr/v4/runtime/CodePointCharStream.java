// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime;

import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.misc.Interval;

public abstract class CodePointCharStream implements CharStream
{
    protected final int size;
    protected final String name;
    protected int position;
    
    private CodePointCharStream(final int position, final int remaining, final String name) {
        assert position == 0;
        this.size = remaining;
        this.name = name;
        this.position = 0;
    }
    
    abstract Object getInternalStorage();
    
    public static CodePointCharStream fromBuffer(final CodePointBuffer codePointBuffer) {
        return fromBuffer(codePointBuffer, "<unknown>");
    }
    
    public static CodePointCharStream fromBuffer(final CodePointBuffer codePointBuffer, final String name) {
        switch (codePointBuffer.getType()) {
            case BYTE: {
                return new CodePoint8BitCharStream(codePointBuffer.position(), codePointBuffer.remaining(), name, codePointBuffer.byteArray(), codePointBuffer.arrayOffset());
            }
            case CHAR: {
                return new CodePoint16BitCharStream(codePointBuffer.position(), codePointBuffer.remaining(), name, codePointBuffer.charArray(), codePointBuffer.arrayOffset());
            }
            case INT: {
                return new CodePoint32BitCharStream(codePointBuffer.position(), codePointBuffer.remaining(), name, codePointBuffer.intArray(), codePointBuffer.arrayOffset());
            }
            default: {
                throw new UnsupportedOperationException("Not reached");
            }
        }
    }
    
    @Override
    public final void consume() {
        if (this.size - this.position != 0) {
            ++this.position;
            return;
        }
        assert this.LA(1) == -1;
        throw new IllegalStateException("cannot consume EOF");
    }
    
    @Override
    public final int index() {
        return this.position;
    }
    
    @Override
    public final int size() {
        return this.size;
    }
    
    @Override
    public final int mark() {
        return -1;
    }
    
    @Override
    public final void release(final int marker) {
    }
    
    @Override
    public final void seek(final int index) {
        this.position = index;
    }
    
    @Override
    public final String getSourceName() {
        if (this.name == null || this.name.isEmpty()) {
            return "<unknown>";
        }
        return this.name;
    }
    
    @Override
    public final String toString() {
        return this.getText(Interval.of(0, this.size - 1));
    }
    
    private static final class CodePoint8BitCharStream extends CodePointCharStream
    {
        private final byte[] byteArray;
        
        private CodePoint8BitCharStream(final int position, final int remaining, final String name, final byte[] byteArray, final int arrayOffset) {
            super(position, remaining, name, null);
            assert arrayOffset == 0;
            this.byteArray = byteArray;
        }
        
        @Override
        public String getText(final Interval interval) {
            final int startIdx = Math.min(interval.a, this.size);
            final int len = Math.min(interval.b - interval.a + 1, this.size - startIdx);
            return new String(this.byteArray, startIdx, len, StandardCharsets.ISO_8859_1);
        }
        
        @Override
        public int LA(final int i) {
            switch (Integer.signum(i)) {
                case -1: {
                    final int offset = this.position + i;
                    if (offset < 0) {
                        return -1;
                    }
                    return this.byteArray[offset] & 0xFF;
                }
                case 0: {
                    return 0;
                }
                case 1: {
                    final int offset = this.position + i - 1;
                    if (offset >= this.size) {
                        return -1;
                    }
                    return this.byteArray[offset] & 0xFF;
                }
                default: {
                    throw new UnsupportedOperationException("Not reached");
                }
            }
        }
        
        @Override
        Object getInternalStorage() {
            return this.byteArray;
        }
    }
    
    private static final class CodePoint16BitCharStream extends CodePointCharStream
    {
        private final char[] charArray;
        
        private CodePoint16BitCharStream(final int position, final int remaining, final String name, final char[] charArray, final int arrayOffset) {
            super(position, remaining, name, null);
            this.charArray = charArray;
            assert arrayOffset == 0;
        }
        
        @Override
        public String getText(final Interval interval) {
            final int startIdx = Math.min(interval.a, this.size);
            final int len = Math.min(interval.b - interval.a + 1, this.size - startIdx);
            return new String(this.charArray, startIdx, len);
        }
        
        @Override
        public int LA(final int i) {
            switch (Integer.signum(i)) {
                case -1: {
                    final int offset = this.position + i;
                    if (offset < 0) {
                        return -1;
                    }
                    return this.charArray[offset] & '\uffff';
                }
                case 0: {
                    return 0;
                }
                case 1: {
                    final int offset = this.position + i - 1;
                    if (offset >= this.size) {
                        return -1;
                    }
                    return this.charArray[offset] & '\uffff';
                }
                default: {
                    throw new UnsupportedOperationException("Not reached");
                }
            }
        }
        
        @Override
        Object getInternalStorage() {
            return this.charArray;
        }
    }
    
    private static final class CodePoint32BitCharStream extends CodePointCharStream
    {
        private final int[] intArray;
        
        private CodePoint32BitCharStream(final int position, final int remaining, final String name, final int[] intArray, final int arrayOffset) {
            super(position, remaining, name, null);
            this.intArray = intArray;
            assert arrayOffset == 0;
        }
        
        @Override
        public String getText(final Interval interval) {
            final int startIdx = Math.min(interval.a, this.size);
            final int len = Math.min(interval.b - interval.a + 1, this.size - startIdx);
            return new String(this.intArray, startIdx, len);
        }
        
        @Override
        public int LA(final int i) {
            switch (Integer.signum(i)) {
                case -1: {
                    final int offset = this.position + i;
                    if (offset < 0) {
                        return -1;
                    }
                    return this.intArray[offset];
                }
                case 0: {
                    return 0;
                }
                case 1: {
                    final int offset = this.position + i - 1;
                    if (offset >= this.size) {
                        return -1;
                    }
                    return this.intArray[offset];
                }
                default: {
                    throw new UnsupportedOperationException("Not reached");
                }
            }
        }
        
        @Override
        Object getInternalStorage() {
            return this.intArray;
        }
    }
}
