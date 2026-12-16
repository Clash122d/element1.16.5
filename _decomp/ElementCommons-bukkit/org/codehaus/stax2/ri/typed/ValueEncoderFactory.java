// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.ri.typed;

import org.codehaus.stax2.typed.Base64Variant;

public final class ValueEncoderFactory
{
    static final byte BYTE_SPACE = 32;
    protected TokenEncoder _tokenEncoder;
    protected IntEncoder _intEncoder;
    protected LongEncoder _longEncoder;
    protected FloatEncoder _floatEncoder;
    protected DoubleEncoder _doubleEncoder;
    
    public ValueEncoderFactory() {
        this._tokenEncoder = null;
        this._intEncoder = null;
        this._longEncoder = null;
        this._floatEncoder = null;
        this._doubleEncoder = null;
    }
    
    public ScalarEncoder getScalarEncoder(final String value) {
        if (value.length() > 64) {
            if (this._tokenEncoder == null) {
                this._tokenEncoder = new TokenEncoder();
            }
            this._tokenEncoder.reset(value);
            return this._tokenEncoder;
        }
        return new StringEncoder(value);
    }
    
    public ScalarEncoder getEncoder(final boolean value) {
        return this.getScalarEncoder(value ? "true" : "false");
    }
    
    public IntEncoder getEncoder(final int value) {
        if (this._intEncoder == null) {
            this._intEncoder = new IntEncoder();
        }
        this._intEncoder.reset(value);
        return this._intEncoder;
    }
    
    public LongEncoder getEncoder(final long value) {
        if (this._longEncoder == null) {
            this._longEncoder = new LongEncoder();
        }
        this._longEncoder.reset(value);
        return this._longEncoder;
    }
    
    public FloatEncoder getEncoder(final float value) {
        if (this._floatEncoder == null) {
            this._floatEncoder = new FloatEncoder();
        }
        this._floatEncoder.reset(value);
        return this._floatEncoder;
    }
    
    public DoubleEncoder getEncoder(final double value) {
        if (this._doubleEncoder == null) {
            this._doubleEncoder = new DoubleEncoder();
        }
        this._doubleEncoder.reset(value);
        return this._doubleEncoder;
    }
    
    public IntArrayEncoder getEncoder(final int[] values, final int from, final int length) {
        return new IntArrayEncoder(values, from, from + length);
    }
    
    public LongArrayEncoder getEncoder(final long[] values, final int from, final int length) {
        return new LongArrayEncoder(values, from, from + length);
    }
    
    public FloatArrayEncoder getEncoder(final float[] values, final int from, final int length) {
        return new FloatArrayEncoder(values, from, from + length);
    }
    
    public DoubleArrayEncoder getEncoder(final double[] values, final int from, final int length) {
        return new DoubleArrayEncoder(values, from, from + length);
    }
    
    public Base64Encoder getEncoder(final Base64Variant v, final byte[] data, final int from, final int length) {
        return new Base64Encoder(v, data, from, from + length);
    }
    
    abstract static class ScalarEncoder extends AsciiValueEncoder
    {
        protected ScalarEncoder() {
        }
    }
    
    static final class TokenEncoder extends ScalarEncoder
    {
        String _value;
        
        protected TokenEncoder() {
        }
        
        protected void reset(final String value) {
            this._value = value;
        }
        
        @Override
        public boolean isCompleted() {
            return this._value == null;
        }
        
        @Override
        public int encodeMore(final char[] buffer, int ptr, final int end) {
            final String str = this._value;
            this._value = null;
            final int len = str.length();
            str.getChars(0, len, buffer, ptr);
            ptr += len;
            return ptr;
        }
        
        @Override
        public int encodeMore(final byte[] buffer, int ptr, final int end) {
            final String str = this._value;
            this._value = null;
            for (int len = str.length(), i = 0; i < len; ++i) {
                buffer[ptr++] = (byte)str.charAt(i);
            }
            return ptr;
        }
    }
    
    static final class StringEncoder extends ScalarEncoder
    {
        String _value;
        int _offset;
        
        protected StringEncoder(final String value) {
            this._value = value;
        }
        
        @Override
        public boolean isCompleted() {
            return this._value == null;
        }
        
        @Override
        public int encodeMore(final char[] buffer, final int ptr, final int end) {
            final int left = this._value.length() - this._offset;
            final int free = end - ptr;
            if (free >= left) {
                this._value.getChars(this._offset, left, buffer, ptr);
                this._value = null;
                return ptr + left;
            }
            this._value.getChars(this._offset, free, buffer, ptr);
            this._offset += free;
            return end;
        }
        
        @Override
        public int encodeMore(final byte[] buffer, int ptr, final int end) {
            final int left = this._value.length() - this._offset;
            final int free = end - ptr;
            if (free >= left) {
                final String str = this._value;
                this._value = null;
                for (int last = str.length(), offset = this._offset; offset < last; ++offset) {
                    buffer[ptr++] = (byte)str.charAt(offset);
                }
                return ptr;
            }
            while (ptr < end) {
                buffer[ptr] = (byte)this._value.charAt(this._offset++);
                ++ptr;
            }
            return ptr;
        }
    }
    
    abstract static class TypedScalarEncoder extends ScalarEncoder
    {
        protected TypedScalarEncoder() {
        }
        
        @Override
        public final boolean isCompleted() {
            return true;
        }
    }
    
    static final class IntEncoder extends TypedScalarEncoder
    {
        int _value;
        
        protected IntEncoder() {
        }
        
        protected void reset(final int value) {
            this._value = value;
        }
        
        @Override
        public int encodeMore(final char[] buffer, final int ptr, final int end) {
            return NumberUtil.writeInt(this._value, buffer, ptr);
        }
        
        @Override
        public int encodeMore(final byte[] buffer, final int ptr, final int end) {
            return NumberUtil.writeInt(this._value, buffer, ptr);
        }
    }
    
    static final class LongEncoder extends TypedScalarEncoder
    {
        long _value;
        
        protected LongEncoder() {
        }
        
        protected void reset(final long value) {
            this._value = value;
        }
        
        @Override
        public int encodeMore(final char[] buffer, final int ptr, final int end) {
            return NumberUtil.writeLong(this._value, buffer, ptr);
        }
        
        @Override
        public int encodeMore(final byte[] buffer, final int ptr, final int end) {
            return NumberUtil.writeLong(this._value, buffer, ptr);
        }
    }
    
    static final class FloatEncoder extends TypedScalarEncoder
    {
        float _value;
        
        protected FloatEncoder() {
        }
        
        protected void reset(final float value) {
            this._value = value;
        }
        
        @Override
        public int encodeMore(final char[] buffer, final int ptr, final int end) {
            return NumberUtil.writeFloat(this._value, buffer, ptr);
        }
        
        @Override
        public int encodeMore(final byte[] buffer, final int ptr, final int end) {
            return NumberUtil.writeFloat(this._value, buffer, ptr);
        }
    }
    
    static final class DoubleEncoder extends TypedScalarEncoder
    {
        double _value;
        
        protected DoubleEncoder() {
        }
        
        protected void reset(final double value) {
            this._value = value;
        }
        
        @Override
        public int encodeMore(final char[] buffer, final int ptr, final int end) {
            return NumberUtil.writeDouble(this._value, buffer, ptr);
        }
        
        @Override
        public int encodeMore(final byte[] buffer, final int ptr, final int end) {
            return NumberUtil.writeDouble(this._value, buffer, ptr);
        }
    }
    
    abstract static class ArrayEncoder extends AsciiValueEncoder
    {
        int _ptr;
        final int _end;
        
        protected ArrayEncoder(final int ptr, final int end) {
            this._ptr = ptr;
            this._end = end;
        }
        
        @Override
        public final boolean isCompleted() {
            return this._ptr >= this._end;
        }
        
        @Override
        public abstract int encodeMore(final char[] p0, final int p1, final int p2);
    }
    
    static final class IntArrayEncoder extends ArrayEncoder
    {
        final int[] _values;
        
        protected IntArrayEncoder(final int[] values, final int from, final int length) {
            super(from, length);
            this._values = values;
        }
        
        @Override
        public int encodeMore(final char[] buffer, int ptr, final int end) {
            for (int lastOk = end - 12; ptr <= lastOk && this._ptr < this._end; buffer[ptr++] = ' ', ptr = NumberUtil.writeInt(this._values[this._ptr++], buffer, ptr)) {}
            return ptr;
        }
        
        @Override
        public int encodeMore(final byte[] buffer, int ptr, final int end) {
            for (int lastOk = end - 12; ptr <= lastOk && this._ptr < this._end; buffer[ptr++] = 32, ptr = NumberUtil.writeInt(this._values[this._ptr++], buffer, ptr)) {}
            return ptr;
        }
    }
    
    static final class LongArrayEncoder extends ArrayEncoder
    {
        final long[] _values;
        
        protected LongArrayEncoder(final long[] values, final int from, final int length) {
            super(from, length);
            this._values = values;
        }
        
        @Override
        public int encodeMore(final char[] buffer, int ptr, final int end) {
            for (int lastOk = end - 22; ptr <= lastOk && this._ptr < this._end; buffer[ptr++] = ' ', ptr = NumberUtil.writeLong(this._values[this._ptr++], buffer, ptr)) {}
            return ptr;
        }
        
        @Override
        public int encodeMore(final byte[] buffer, int ptr, final int end) {
            for (int lastOk = end - 22; ptr <= lastOk && this._ptr < this._end; buffer[ptr++] = 32, ptr = NumberUtil.writeLong(this._values[this._ptr++], buffer, ptr)) {}
            return ptr;
        }
    }
    
    static final class FloatArrayEncoder extends ArrayEncoder
    {
        final float[] _values;
        
        protected FloatArrayEncoder(final float[] values, final int from, final int length) {
            super(from, length);
            this._values = values;
        }
        
        @Override
        public int encodeMore(final char[] buffer, int ptr, final int end) {
            for (int lastOk = end - 33; ptr <= lastOk && this._ptr < this._end; buffer[ptr++] = ' ', ptr = NumberUtil.writeFloat(this._values[this._ptr++], buffer, ptr)) {}
            return ptr;
        }
        
        @Override
        public int encodeMore(final byte[] buffer, int ptr, final int end) {
            for (int lastOk = end - 33; ptr <= lastOk && this._ptr < this._end; buffer[ptr++] = 32, ptr = NumberUtil.writeFloat(this._values[this._ptr++], buffer, ptr)) {}
            return ptr;
        }
    }
    
    static final class DoubleArrayEncoder extends ArrayEncoder
    {
        final double[] _values;
        
        protected DoubleArrayEncoder(final double[] values, final int from, final int length) {
            super(from, length);
            this._values = values;
        }
        
        @Override
        public int encodeMore(final char[] buffer, int ptr, final int end) {
            for (int lastOk = end - 33; ptr <= lastOk && this._ptr < this._end; buffer[ptr++] = ' ', ptr = NumberUtil.writeDouble(this._values[this._ptr++], buffer, ptr)) {}
            return ptr;
        }
        
        @Override
        public int encodeMore(final byte[] buffer, int ptr, final int end) {
            for (int lastOk = end - 33; ptr <= lastOk && this._ptr < this._end; buffer[ptr++] = 32, ptr = NumberUtil.writeDouble(this._values[this._ptr++], buffer, ptr)) {}
            return ptr;
        }
    }
    
    static final class Base64Encoder extends AsciiValueEncoder
    {
        static final char PAD_CHAR = '=';
        static final byte PAD_BYTE = 61;
        static final byte LF_CHAR = 10;
        static final byte LF_BYTE = 10;
        final Base64Variant _variant;
        final byte[] _input;
        int _inputPtr;
        final int _inputEnd;
        int _chunksBeforeLf;
        
        protected Base64Encoder(final Base64Variant v, final byte[] values, final int from, final int end) {
            this._variant = v;
            this._input = values;
            this._inputPtr = from;
            this._inputEnd = end;
            this._chunksBeforeLf = this._variant.getMaxLineLength() >> 2;
        }
        
        @Override
        public boolean isCompleted() {
            return this._inputPtr >= this._inputEnd;
        }
        
        @Override
        public int encodeMore(final char[] buffer, int outPtr, int outEnd) {
            final int inEnd = this._inputEnd - 3;
            outEnd -= 5;
            while (this._inputPtr <= inEnd) {
                if (outPtr > outEnd) {
                    return outPtr;
                }
                int b24 = this._input[this._inputPtr++] << 8;
                b24 |= (this._input[this._inputPtr++] & 0xFF);
                b24 = (b24 << 8 | (this._input[this._inputPtr++] & 0xFF));
                outPtr = this._variant.encodeBase64Chunk(b24, buffer, outPtr);
                if (--this._chunksBeforeLf > 0) {
                    continue;
                }
                buffer[outPtr++] = '\n';
                this._chunksBeforeLf = this._variant.getMaxLineLength() >> 2;
            }
            final int inputLeft = this._inputEnd - this._inputPtr;
            if (inputLeft > 0 && outPtr <= outEnd) {
                int b25 = this._input[this._inputPtr++] << 16;
                if (inputLeft == 2) {
                    b25 |= (this._input[this._inputPtr++] & 0xFF) << 8;
                }
                outPtr = this._variant.encodeBase64Partial(b25, inputLeft, buffer, outPtr);
            }
            return outPtr;
        }
        
        @Override
        public int encodeMore(final byte[] buffer, int outPtr, int outEnd) {
            final int inEnd = this._inputEnd - 3;
            outEnd -= 5;
            while (this._inputPtr <= inEnd) {
                if (outPtr > outEnd) {
                    return outPtr;
                }
                int b24 = this._input[this._inputPtr++] << 8;
                b24 |= (this._input[this._inputPtr++] & 0xFF);
                b24 = (b24 << 8 | (this._input[this._inputPtr++] & 0xFF));
                outPtr = this._variant.encodeBase64Chunk(b24, buffer, outPtr);
                if (--this._chunksBeforeLf > 0) {
                    continue;
                }
                buffer[outPtr++] = 10;
                this._chunksBeforeLf = this._variant.getMaxLineLength() >> 2;
            }
            final int inputLeft = this._inputEnd - this._inputPtr;
            if (inputLeft > 0 && outPtr <= outEnd) {
                int b25 = this._input[this._inputPtr++] << 16;
                if (inputLeft == 2) {
                    b25 |= (this._input[this._inputPtr++] & 0xFF) << 8;
                }
                outPtr = this._variant.encodeBase64Partial(b25, inputLeft, buffer, outPtr);
            }
            return outPtr;
        }
    }
}
