// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.math.sparsebits;

import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class SparseBitSet implements Cloneable, Serializable
{
    protected transient int compactionCount;
    static int compactionCountDefault;
    protected transient long[][][] bits;
    protected transient int bitsLength;
    protected static final int LENGTH4 = 64;
    protected static final int INDEX_SIZE = 31;
    protected static final int LEVEL4 = 6;
    protected static final int LEVEL3 = 5;
    protected static final int LEVEL2 = 5;
    protected static final int LEVEL1 = 15;
    protected static final int MAX_LENGTH1 = 32768;
    protected static final int LENGTH2 = 32;
    protected static final int LENGTH3 = 32;
    protected static final int SHIFT3 = 6;
    protected static final int MASK3 = 31;
    protected static final int SHIFT2 = 5;
    protected static final int UNIT = 65536;
    protected static final int MASK2 = 31;
    protected static final int SHIFT1 = 10;
    protected transient Cache cache;
    protected transient long[] spare;
    static final long[] ZERO_BLOCK;
    private static final long serialVersionUID = -6663013367427929992L;
    protected static final transient AndStrategy andStrategy;
    protected static final transient AndNotStrategy andNotStrategy;
    protected static final transient ClearStrategy clearStrategy;
    protected static final transient CopyStrategy copyStrategy;
    protected transient EqualsStrategy equalsStrategy;
    protected static final transient FlipStrategy flipStrategy;
    protected static transient IntersectsStrategy intersectsStrategy;
    protected static final transient OrStrategy orStrategy;
    protected static final transient SetStrategy setStrategy;
    protected transient UpdateStrategy updateStrategy;
    protected static final transient XorStrategy xorStrategy;
    
    protected SparseBitSet(final int capacity, final int compactionCount) throws NegativeArraySizeException {
        if (capacity < 0) {
            throw new NegativeArraySizeException("(requested capacity=" + capacity + ") < 0");
        }
        this.resize(capacity - 1);
        this.compactionCount = compactionCount;
        this.constructorHelper();
        this.statisticsUpdate();
    }
    
    public SparseBitSet() {
        this(1, SparseBitSet.compactionCountDefault);
    }
    
    public SparseBitSet(final int nbits) throws NegativeArraySizeException {
        this(nbits, SparseBitSet.compactionCountDefault);
    }
    
    public void and(final int i, final boolean value) throws IndexOutOfBoundsException {
        if (i + 1 < 1) {
            throw new IndexOutOfBoundsException("i=" + i);
        }
        if (!value) {
            this.clear(i);
        }
    }
    
    public void and(final int i, final int j, final SparseBitSet b) throws IndexOutOfBoundsException {
        this.setScanner(i, j, b, SparseBitSet.andStrategy);
    }
    
    public void and(final SparseBitSet b) {
        this.nullify(Math.min(this.bits.length, b.bits.length));
        this.setScanner(0, Math.min(this.bitsLength, b.bitsLength), b, SparseBitSet.andStrategy);
    }
    
    public static SparseBitSet and(final SparseBitSet a, final SparseBitSet b) {
        final SparseBitSet result = a.clone();
        result.and(b);
        return result;
    }
    
    public void andNot(final int i, final boolean value) {
        if (i + 1 < 1) {
            throw new IndexOutOfBoundsException("i=" + i);
        }
        if (value) {
            this.clear(i);
        }
    }
    
    public void andNot(final int i, final int j, final SparseBitSet b) throws IndexOutOfBoundsException {
        this.setScanner(i, j, b, SparseBitSet.andNotStrategy);
    }
    
    public void andNot(final SparseBitSet b) {
        this.setScanner(0, Math.min(this.bitsLength, b.bitsLength), b, SparseBitSet.andNotStrategy);
    }
    
    public static SparseBitSet andNot(final SparseBitSet a, final SparseBitSet b) {
        final SparseBitSet result = a.clone();
        result.andNot(b);
        return result;
    }
    
    public int cardinality() {
        this.statisticsUpdate();
        return this.cache.cardinality;
    }
    
    public void clear(final int i) {
        if (i + 1 < 1) {
            throw new IndexOutOfBoundsException("i=" + i);
        }
        if (i >= this.bitsLength) {
            return;
        }
        final int w = i >> 6;
        final long[][] a2;
        if ((a2 = this.bits[w >> 10]) == null) {
            return;
        }
        final long[] a3;
        if ((a3 = a2[w >> 5 & 0x1F]) == null) {
            return;
        }
        final long[] array = a3;
        final int n = w & 0x1F;
        array[n] &= ~(1L << i);
        this.cache.hash = 0;
    }
    
    public void clear(final int i, final int j) throws IndexOutOfBoundsException {
        this.setScanner(i, j, null, SparseBitSet.clearStrategy);
    }
    
    public void clear() {
        this.nullify(0);
    }
    
    public SparseBitSet clone() {
        try {
            final SparseBitSet result = (SparseBitSet)super.clone();
            result.bits = null;
            result.resize(1);
            result.constructorHelper();
            result.equalsStrategy = null;
            result.setScanner(0, this.bitsLength, this, SparseBitSet.copyStrategy);
            return result;
        }
        catch (final CloneNotSupportedException ex) {
            throw new InternalError(ex.getMessage());
        }
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof SparseBitSet)) {
            return false;
        }
        final SparseBitSet b = (SparseBitSet)obj;
        if (this == b) {
            return true;
        }
        if (this.equalsStrategy == null) {
            this.equalsStrategy = new EqualsStrategy();
        }
        this.setScanner(0, Math.max(this.bitsLength, b.bitsLength), b, this.equalsStrategy);
        return this.equalsStrategy.result;
    }
    
    public void flip(final int i) {
        if (i + 1 < 1) {
            throw new IndexOutOfBoundsException("i=" + i);
        }
        final int w = i >> 6;
        final int w2 = w >> 10;
        final int w3 = w >> 5 & 0x1F;
        if (i >= this.bitsLength) {
            this.resize(i);
        }
        long[][] a2;
        if ((a2 = this.bits[w2]) == null) {
            final long[][][] bits = this.bits;
            final int n = w2;
            final long[][] array = new long[32][];
            bits[n] = array;
            a2 = array;
        }
        long[] a3;
        if ((a3 = a2[w3]) == null) {
            final long[][] array2 = a2;
            final int n2 = w3;
            final long[] array3 = new long[32];
            array2[n2] = array3;
            a3 = array3;
        }
        final long[] array4 = a3;
        final int n3 = w & 0x1F;
        array4[n3] ^= 1L << i;
        this.cache.hash = 0;
    }
    
    public void flip(final int i, final int j) throws IndexOutOfBoundsException {
        this.setScanner(i, j, null, SparseBitSet.flipStrategy);
    }
    
    public boolean get(final int i) {
        if (i + 1 < 1) {
            throw new IndexOutOfBoundsException("i=" + i);
        }
        final int w = i >> 6;
        final long[][] a2;
        final long[] a3;
        return i < this.bitsLength && (a2 = this.bits[w >> 10]) != null && (a3 = a2[w >> 5 & 0x1F]) != null && (a3[w & 0x1F] & 1L << i) != 0x0L;
    }
    
    public SparseBitSet get(final int i, final int j) throws IndexOutOfBoundsException {
        final SparseBitSet result = new SparseBitSet(j, this.compactionCount);
        result.setScanner(i, j, this, SparseBitSet.copyStrategy);
        return result;
    }
    
    @Override
    public int hashCode() {
        this.statisticsUpdate();
        return this.cache.hash;
    }
    
    public boolean intersects(final int i, final int j, final SparseBitSet b) throws IndexOutOfBoundsException {
        this.setScanner(i, j, b, SparseBitSet.intersectsStrategy);
        return SparseBitSet.intersectsStrategy.result;
    }
    
    public boolean intersects(final SparseBitSet b) {
        this.setScanner(0, Math.max(this.bitsLength, b.bitsLength), b, SparseBitSet.intersectsStrategy);
        return SparseBitSet.intersectsStrategy.result;
    }
    
    public boolean isEmpty() {
        this.statisticsUpdate();
        return this.cache.cardinality == 0;
    }
    
    public int length() {
        this.statisticsUpdate();
        return this.cache.length;
    }
    
    public int nextClearBit(final int i) {
        if (i < 0) {
            throw new IndexOutOfBoundsException("i=" + i);
        }
        int w = i >> 6;
        int w2 = w & 0x1F;
        int w3 = w >> 5 & 0x1F;
        int w4 = w >> 10;
        long nword = -1L << i;
        final int aLength = this.bits.length;
        Label_0243: {
            long[][] a2;
            long[] a3;
            if (w4 < aLength && (a2 = this.bits[w4]) != null && (a3 = a2[w3]) != null && (nword = (~a3[w2] & -1L << i)) == 0L) {
                w2 = (++w & 0x1F);
                w3 = (w >> 5 & 0x1F);
                w4 = w >> 10;
                nword = -1L;
                while (w4 != aLength) {
                    if ((a2 = this.bits[w4]) == null) {
                        break;
                    }
                    while (w3 != 32) {
                        if ((a3 = a2[w3]) == null) {
                            break Label_0243;
                        }
                        while (w2 != 32) {
                            if ((nword = ~a3[w2]) != 0L) {
                                break Label_0243;
                            }
                            ++w2;
                        }
                        w2 = 0;
                        ++w3;
                    }
                    w2 = (w3 = 0);
                    ++w4;
                }
            }
        }
        final int result = ((w4 << 10) + (w3 << 5) + w2 << 6) + Long.numberOfTrailingZeros(nword);
        return (result == Integer.MAX_VALUE) ? -1 : result;
    }
    
    public int nextSetBit(final int i) {
        if (i < 0) {
            throw new IndexOutOfBoundsException("i=" + i);
        }
        int w = i >> 6;
        int w2 = w & 0x1F;
        int w3 = w >> 5 & 0x1F;
        int w4 = w >> 10;
        long word = 0L;
        final int aLength = this.bits.length;
        Label_0220: {
            long[][] a2;
            long[] a3;
            if (w4 < aLength && ((a2 = this.bits[w4]) == null || (a3 = a2[w3]) == null || (word = (a3[w2] & -1L << i)) == 0L)) {
                w2 = (++w & 0x1F);
                w3 = (w >> 5 & 0x1F);
                for (w4 = w >> 10; w4 != aLength; ++w4) {
                    if ((a2 = this.bits[w4]) != null) {
                        while (w3 != 32) {
                            if ((a3 = a2[w3]) != null) {
                                while (w2 != 32) {
                                    if ((word = a3[w2]) != 0L) {
                                        break Label_0220;
                                    }
                                    ++w2;
                                }
                            }
                            w2 = 0;
                            ++w3;
                        }
                    }
                    w2 = (w3 = 0);
                }
            }
        }
        return (w4 >= aLength) ? -1 : (((w4 << 10) + (w3 << 5) + w2 << 6) + Long.numberOfTrailingZeros(word));
    }
    
    public int previousClearBit(final int i) {
        if (i < 0) {
            if (i == -1) {
                return -1;
            }
            throw new IndexOutOfBoundsException("i=" + i);
        }
        else {
            final long[][][] bits = this.bits;
            final int aLength = bits.length;
            final int w = i >> 6;
            int w2 = w & 0x1F;
            int w3 = w >> 5 & 0x1F;
            int w4 = w >> 10;
            if (w4 > aLength - 1) {
                return i;
            }
            w4 = Math.min(w4, aLength - 1);
            final int w5 = i % 64;
            final int f3 = w2;
            final int f4 = w3;
            final int f5 = w4;
            while (w4 >= 0) {
                final long[][] a2;
                if ((a2 = bits[w4]) == null) {
                    return ((w4 << 10) + (w3 << 5) + w2 << 6) + ((f5 == w4) ? w5 : 63);
                }
                while (w3 >= 0) {
                    final long[] a3;
                    if ((a3 = a2[w3]) == null) {
                        return ((w4 << 10) + (w3 << 5) + w2 << 6) + ((f4 == w3) ? w5 : 63);
                    }
                    while (w2 >= 0) {
                        final long word;
                        if ((word = a3[w2]) == 0L) {
                            return ((w4 << 10) + (w3 << 5) + w2 << 6) + ((f3 == w2) ? w5 : 63);
                        }
                        for (int bitIdx = w5; bitIdx >= 0; --bitIdx) {
                            if ((word & 1L << bitIdx) == 0x0L) {
                                return ((w4 << 10) + (w3 << 5) + w2 << 6) + bitIdx;
                            }
                        }
                        --w2;
                    }
                    w2 = 31;
                    --w3;
                }
                w3 = 31;
                w2 = 31;
                --w4;
            }
            return -1;
        }
    }
    
    public int previousSetBit(final int i) {
        if (i >= 0) {
            final long[][][] bits = this.bits;
            final int aLength = bits.length;
            final int w = i >> 6;
            int w2 = w >> 10;
            int w3;
            int w4;
            int w5;
            if (w2 > aLength - 1) {
                w2 = aLength - 1;
                w3 = 31;
                w4 = 31;
                w5 = 63;
            }
            else {
                w3 = (w >> 5 & 0x1F);
                w4 = (w & 0x1F);
                w5 = i % 64;
            }
            boolean initialWord = true;
            while (w2 >= 0) {
                final long[][] a2;
                if ((a2 = bits[w2]) != null) {
                    while (w3 >= 0) {
                        final long[] a3;
                        if ((a3 = a2[w3]) != null) {
                            while (w4 >= 0) {
                                final long word;
                                if ((word = a3[w4]) != 0L) {
                                    for (int bitIdx = initialWord ? w5 : 63; bitIdx >= 0; --bitIdx) {
                                        if ((word & 1L << bitIdx) != 0x0L) {
                                            return ((w2 << 10) + (w3 << 5) + w4 << 6) + bitIdx;
                                        }
                                    }
                                }
                                --w4;
                                initialWord = false;
                            }
                        }
                        w4 = 31;
                        --w3;
                        initialWord = false;
                    }
                }
                w3 = 31;
                w4 = 31;
                --w2;
                initialWord = false;
            }
            return -1;
        }
        if (i == -1) {
            return -1;
        }
        throw new IndexOutOfBoundsException("i=" + i);
    }
    
    public void or(final int i, final boolean value) {
        if (i + 1 < 1) {
            throw new IndexOutOfBoundsException("i=" + i);
        }
        if (value) {
            this.set(i);
        }
    }
    
    public void or(final int i, final int j, final SparseBitSet b) throws IndexOutOfBoundsException {
        this.setScanner(i, j, b, SparseBitSet.orStrategy);
    }
    
    public void or(final SparseBitSet b) {
        this.setScanner(0, b.bitsLength, b, SparseBitSet.orStrategy);
    }
    
    public static SparseBitSet or(final SparseBitSet a, final SparseBitSet b) {
        final SparseBitSet result = a.clone();
        result.or(b);
        return result;
    }
    
    public void set(final int i) {
        if (i + 1 < 1) {
            throw new IndexOutOfBoundsException("i=" + i);
        }
        final int w = i >> 6;
        final int w2 = w >> 10;
        final int w3 = w >> 5 & 0x1F;
        if (i >= this.bitsLength) {
            this.resize(i);
        }
        long[][] a2;
        if ((a2 = this.bits[w2]) == null) {
            final long[][][] bits = this.bits;
            final int n = w2;
            final long[][] array = new long[32][];
            bits[n] = array;
            a2 = array;
        }
        long[] a3;
        if ((a3 = a2[w3]) == null) {
            final long[][] array2 = a2;
            final int n2 = w3;
            final long[] array3 = new long[32];
            array2[n2] = array3;
            a3 = array3;
        }
        final long[] array4 = a3;
        final int n3 = w & 0x1F;
        array4[n3] |= 1L << i;
        this.cache.hash = 0;
    }
    
    public void set(final int i, final boolean value) {
        if (value) {
            this.set(i);
        }
        else {
            this.clear(i);
        }
    }
    
    public void set(final int i, final int j) throws IndexOutOfBoundsException {
        this.setScanner(i, j, null, SparseBitSet.setStrategy);
    }
    
    public void set(final int i, final int j, final boolean value) {
        if (value) {
            this.set(i, j);
        }
        else {
            this.clear(i, j);
        }
    }
    
    public int size() {
        this.statisticsUpdate();
        return this.cache.size;
    }
    
    public String statistics() {
        return this.statistics(null);
    }
    
    public String statistics(final String[] values) {
        this.statisticsUpdate();
        final String[] v = new String[Statistics.values().length];
        v[Statistics.Size.ordinal()] = Integer.toString(this.size());
        v[Statistics.Length.ordinal()] = Integer.toString(this.length());
        v[Statistics.Cardinality.ordinal()] = Integer.toString(this.cardinality());
        v[Statistics.Total_words.ordinal()] = Integer.toString(this.cache.count);
        v[Statistics.Set_array_length.ordinal()] = Integer.toString(this.bits.length);
        v[Statistics.Set_array_max_length.ordinal()] = Integer.toString(32768);
        v[Statistics.Level2_areas.ordinal()] = Integer.toString(this.cache.a2Count);
        v[Statistics.Level2_area_length.ordinal()] = Integer.toString(32);
        v[Statistics.Level3_blocks.ordinal()] = Integer.toString(this.cache.a3Count);
        v[Statistics.Level3_block_length.ordinal()] = Integer.toString(32);
        v[Statistics.Compaction_count_value.ordinal()] = Integer.toString(this.compactionCount);
        int longestLabel = 0;
        for (final Statistics s : Statistics.values()) {
            longestLabel = Math.max(longestLabel, s.name().length());
        }
        final StringBuilder result = new StringBuilder();
        for (final Statistics s2 : Statistics.values()) {
            result.append(s2.name());
            for (int i = 0; i != longestLabel - s2.name().length(); ++i) {
                result.append(' ');
            }
            result.append(" = ");
            result.append(v[s2.ordinal()]);
            result.append('\n');
        }
        for (int j = 0; j != result.length(); ++j) {
            if (result.charAt() == '_') {
                result.setCharAt();
            }
        }
        if (values != null) {
            final int len = Math.min(values.length, v.length);
            System.arraycopy(v, 0, values, 0, len);
        }
        return result.toString();
    }
    
    @Override
    public String toString() {
        final StringBuilder p = new StringBuilder(200);
        p.append('{');
        int j;
        for (int i = this.nextSetBit(0); i >= 0; i = j) {
            p.append(i);
            j = this.nextSetBit(i + 1);
            if (this.compactionCount > 0) {
                if (j < 0) {
                    break;
                }
                int last = this.nextClearBit(i);
                last = ((last < 0) ? Integer.MAX_VALUE : last);
                if (i + this.compactionCount < last) {
                    p.append("..").append(last - 1);
                    j = this.nextSetBit(last);
                }
            }
            if (j >= 0) {
                p.append(", ");
            }
        }
        p.append('}');
        return p.toString();
    }
    
    public void toStringCompaction(final int count) {
        this.compactionCount = count;
    }
    
    public void toStringCompaction(final boolean change) {
        if (change) {
            SparseBitSet.compactionCountDefault = this.compactionCount;
        }
    }
    
    public void xor(final int i, final boolean value) {
        if (i + 1 < 1) {
            throw new IndexOutOfBoundsException("i=" + i);
        }
        if (value) {
            this.flip(i);
        }
    }
    
    public void xor(final int i, final int j, final SparseBitSet b) throws IndexOutOfBoundsException {
        this.setScanner(i, j, b, SparseBitSet.xorStrategy);
    }
    
    public void xor(final SparseBitSet b) {
        this.setScanner(0, b.bitsLength, b, SparseBitSet.xorStrategy);
    }
    
    public static SparseBitSet xor(final SparseBitSet a, final SparseBitSet b) {
        final SparseBitSet result = a.clone();
        result.xor(b);
        return result;
    }
    
    protected static void throwIndexOutOfBoundsException(final int i, final int j) throws IndexOutOfBoundsException {
        String s = "";
        if (i < 0) {
            s = s + "(i=" + i + ") < 0";
        }
        if (i == Integer.MAX_VALUE) {
            s = s + "(i=" + i + ")";
        }
        if (j < 0) {
            s = s + (s.isEmpty() ? "" : ", ") + "(j=" + j + ") < 0";
        }
        if (i > j) {
            s = s + (s.isEmpty() ? "" : ", ") + "(i=" + i + ") > (j=" + j + ")";
        }
        throw new IndexOutOfBoundsException(s);
    }
    
    protected final void constructorHelper() {
        this.spare = new long[32];
        this.cache = new Cache();
        this.updateStrategy = new UpdateStrategy();
    }
    
    protected final void nullify(final int start) {
        final int aLength = this.bits.length;
        if (start < aLength) {
            for (int w = start; w != aLength; ++w) {
                this.bits[w] = null;
            }
            this.cache.hash = 0;
        }
    }
    
    protected final void resize(final int index) {
        final int w1 = index >> 6 >> 10;
        int newSize = Integer.highestOneBit(w1);
        if (newSize == 0) {
            newSize = 1;
        }
        if (w1 >= newSize) {
            newSize <<= 1;
        }
        if (newSize > 32768) {
            newSize = 32768;
        }
        final int aLength1 = (this.bits != null) ? this.bits.length : 0;
        if (newSize != aLength1 || this.bits == null) {
            final long[][][] temp = new long[newSize][][];
            if (aLength1 != 0) {
                System.arraycopy(this.bits, 0, temp, 0, Math.min(aLength1, newSize));
                this.nullify(0);
            }
            this.bits = temp;
            this.bitsLength = ((newSize == 32768) ? Integer.MAX_VALUE : (newSize * 65536));
        }
    }
    
    protected final void setScanner(int i, final int j, final SparseBitSet b, final AbstractStrategy op) throws IndexOutOfBoundsException {
        if (op.start(b)) {
            this.cache.hash = 0;
        }
        if (j < i || i + 1 < 1) {
            throwIndexOutOfBoundsException(i, j);
        }
        if (i == j) {
            return;
        }
        final int properties = op.properties();
        final boolean f_op_f_eq_f = (properties & 0x1) != 0x0;
        final boolean f_op_x_eq_f = (properties & 0x2) != 0x0;
        final boolean x_op_f_eq_f = (properties & 0x4) != 0x0;
        final boolean x_op_f_eq_x = (properties & 0x8) != 0x0;
        int u = i >> 6;
        final long um = -1L << i;
        final int v = j - 1 >> 6;
        final long vm = -1L >>> -j;
        long[][][] a1 = this.bits;
        int aLength1 = this.bits.length;
        final long[][][] b2 = (long[][][])((b != null) ? b.bits : null);
        final int bLength1 = (b2 != null) ? b.bits.length : 0;
        int u2 = u >> 10;
        int u3 = u >> 5 & 0x1F;
        int u4 = u & 0x1F;
        final int v2 = v >> 10;
        final int v3 = v >> 5 & 0x1F;
        final int v4 = v & 0x1F;
        final int lastA3Block = (v2 << 5) + v3;
        int a2CountLocal = 0;
        int a3CountLocal = 0;
        boolean notFirstBlock = u == 0 && um == -1L;
        boolean a2IsEmpty = u3 == 0;
        while (i < j) {
            long[][] a2 = null;
            boolean haveA2 = u2 < aLength1 && (a2 = a1[u2]) != null;
            long[][] b3 = null;
            final boolean haveB2 = u2 < bLength1 && b2 != null && (b3 = b2[u2]) != null;
            if (((!haveA2 && !haveB2 && f_op_f_eq_f) || (!haveA2 && f_op_x_eq_f) || (!haveB2 && x_op_f_eq_f)) && notFirstBlock && u2 != v2) {
                if (u2 < aLength1) {
                    a1[u2] = null;
                }
            }
            else {
                for (int limit2 = (u2 == v2) ? (v3 + 1) : 32; u3 != limit2; ++u3, u4 = 0) {
                    long[] a3 = null;
                    final boolean haveA3 = haveA2 && (a3 = a2[u3]) != null;
                    long[] b4 = null;
                    final boolean haveB3 = haveB2 && (b4 = b3[u3]) != null;
                    final int a3Block = (u2 << 5) + u3;
                    final boolean notLastBlock = lastA3Block != a3Block;
                    if (((!haveA3 && !haveB3 && f_op_f_eq_f) || (!haveA3 && f_op_x_eq_f) || (!haveB3 && x_op_f_eq_f)) && notFirstBlock && notLastBlock) {
                        if (haveA2) {
                            a2[u3] = null;
                        }
                    }
                    else {
                        final int base3 = a3Block << 5;
                        final int limit3 = notLastBlock ? 32 : v4;
                        if (!haveA3) {
                            a3 = this.spare;
                        }
                        if (!haveB3) {
                            b4 = SparseBitSet.ZERO_BLOCK;
                        }
                        boolean isZero;
                        if (notFirstBlock && notLastBlock) {
                            if (x_op_f_eq_x && !haveB3) {
                                isZero = op.isZeroBlock(a3);
                            }
                            else {
                                isZero = op.block(base3, 0, 32, a3, b4);
                            }
                        }
                        else {
                            if (notFirstBlock) {
                                isZero = op.block(base3, 0, limit3, a3, b4);
                                isZero &= op.word(base3, limit3, a3, b4, vm);
                            }
                            else {
                                if (u == v) {
                                    isZero = op.word(base3, u4, a3, b4, um & vm);
                                }
                                else {
                                    isZero = op.word(base3, u4, a3, b4, um);
                                    isZero &= op.block(base3, u4 + 1, limit3, a3, b4);
                                    if (limit3 != 32) {
                                        isZero &= op.word(base3, limit3, a3, b4, vm);
                                    }
                                }
                                notFirstBlock = true;
                            }
                            if (isZero) {
                                isZero = op.isZeroBlock(a3);
                            }
                        }
                        if (isZero) {
                            if (haveA2) {
                                a2[u3] = null;
                            }
                        }
                        else {
                            if (a3 == this.spare) {
                                if (i >= this.bitsLength) {
                                    this.resize(i);
                                    a1 = this.bits;
                                    aLength1 = a1.length;
                                }
                                if (a2 == null) {
                                    a2 = (a1[u2] = new long[32][]);
                                    haveA2 = true;
                                }
                                a2[u3] = a3;
                                this.spare = new long[32];
                            }
                            ++a3CountLocal;
                        }
                        a2IsEmpty &= (!haveA2 || a2[u3] == null);
                    }
                }
                if (u3 == 32 && a2IsEmpty && u2 < aLength1) {
                    a1[u2] = null;
                }
                else {
                    ++a2CountLocal;
                }
            }
            i = (u = ++u2 << 10) << 6;
            u3 = 0;
            if (i < 0) {
                i = Integer.MAX_VALUE;
            }
        }
        op.finish(a2CountLocal, a3CountLocal);
    }
    
    protected final void statisticsUpdate() {
        if (this.cache.hash != 0) {
            return;
        }
        this.setScanner(0, this.bitsLength, null, this.updateStrategy);
    }
    
    private void writeObject(final ObjectOutputStream s) throws IOException, InternalError {
        this.statisticsUpdate();
        s.defaultWriteObject();
        s.writeInt(this.compactionCount);
        s.writeInt(this.cache.length);
        int count = this.cache.count;
        s.writeInt(count);
        final long[][][] a1 = this.bits;
        for (int aLength1 = a1.length, w1 = 0; w1 != aLength1; ++w1) {
            final long[][] a2;
            if ((a2 = a1[w1]) != null) {
                for (int w2 = 0; w2 != 32; ++w2) {
                    final long[] a3;
                    if ((a3 = a2[w2]) != null) {
                        final int base = (w1 << 10) + (w2 << 5);
                        for (int w3 = 0; w3 != 32; ++w3) {
                            final long word;
                            if ((word = a3[w3]) != 0L) {
                                s.writeInt(base + w3);
                                s.writeLong(word);
                                --count;
                            }
                        }
                    }
                }
            }
        }
        if (count != 0) {
            throw new InternalError("count of entries not consistent");
        }
        s.writeInt(this.cache.hash);
    }
    
    private void readObject(final ObjectInputStream s) throws IOException, ClassNotFoundException {
        s.defaultReadObject();
        this.compactionCount = s.readInt();
        final int aLength = s.readInt();
        this.resize(aLength);
        final int count = s.readInt();
        for (int n = 0; n != count; ++n) {
            final int w = s.readInt();
            final int w2 = w & 0x1F;
            final int w3 = w >> 5 & 0x1F;
            final int w4 = w >> 10;
            final long word = s.readLong();
            long[][] a2;
            if ((a2 = this.bits[w4]) == null) {
                final long[][][] bits = this.bits;
                final int n2 = w4;
                final long[][] array = new long[32][];
                bits[n2] = array;
                a2 = array;
            }
            long[] a3;
            if ((a3 = a2[w3]) == null) {
                final long[][] array2 = a2;
                final int n3 = w3;
                final long[] array3 = new long[32];
                array2[n3] = array3;
                a3 = array3;
            }
            a3[w2] = word;
        }
        this.constructorHelper();
        this.statisticsUpdate();
        if (count != this.cache.count) {
            throw new InternalError("count of entries not consistent");
        }
        final int hash = s.readInt();
        if (hash != this.cache.hash) {
            throw new IOException("deserialized hashCode mis-match");
        }
    }
    
    static {
        SparseBitSet.compactionCountDefault = 2;
        ZERO_BLOCK = new long[32];
        andStrategy = new AndStrategy();
        andNotStrategy = new AndNotStrategy();
        clearStrategy = new ClearStrategy();
        copyStrategy = new CopyStrategy();
        flipStrategy = new FlipStrategy();
        SparseBitSet.intersectsStrategy = new IntersectsStrategy();
        orStrategy = new OrStrategy();
        setStrategy = new SetStrategy();
        xorStrategy = new XorStrategy();
    }
    
    public enum Statistics
    {
        Size, 
        Length, 
        Cardinality, 
        Total_words, 
        Set_array_length, 
        Set_array_max_length, 
        Level2_areas, 
        Level2_area_length, 
        Level3_blocks, 
        Level3_block_length, 
        Compaction_count_value;
    }
    
    protected class Cache
    {
        protected transient int hash;
        protected transient int size;
        protected transient int cardinality;
        protected transient int length;
        protected transient int count;
        protected transient int a2Count;
        protected transient int a3Count;
    }
    
    protected abstract static class AbstractStrategy
    {
        static final int F_OP_F_EQ_F = 1;
        static final int F_OP_X_EQ_F = 2;
        static final int X_OP_F_EQ_F = 4;
        static final int X_OP_F_EQ_X = 8;
        
        protected abstract int properties();
        
        protected abstract boolean start(final SparseBitSet p0);
        
        protected abstract boolean word(final int p0, final int p1, final long[] p2, final long[] p3, final long p4);
        
        protected abstract boolean block(final int p0, final int p1, final int p2, final long[] p3, final long[] p4);
        
        protected void finish(final int a2Count, final int a3Count) {
        }
        
        protected final boolean isZeroBlock(final long[] a3) {
            for (final long word : a3) {
                if (word != 0L) {
                    return false;
                }
            }
            return true;
        }
    }
    
    protected static class AndStrategy extends AbstractStrategy
    {
        @Override
        protected int properties() {
            return 7;
        }
        
        @Override
        protected boolean start(final SparseBitSet b) {
            if (b == null) {
                throw new NullPointerException();
            }
            return true;
        }
        
        @Override
        protected boolean word(final int base, final int u3, final long[] a3, final long[] b3, final long mask) {
            final long n = a3[u3] & (b3[u3] | ~mask);
            a3[u3] = n;
            return n == 0L;
        }
        
        @Override
        protected boolean block(final int base, final int u3, final int v3, final long[] a3, final long[] b3) {
            boolean isZero = true;
            for (int w3 = u3; w3 != v3; ++w3) {
                final boolean b4 = isZero;
                final int n = w3;
                final long n2 = a3[n] & b3[w3];
                a3[n] = n2;
                isZero = (b4 & n2 == 0L);
            }
            return isZero;
        }
    }
    
    protected static class AndNotStrategy extends AbstractStrategy
    {
        @Override
        protected int properties() {
            return 11;
        }
        
        @Override
        protected boolean start(final SparseBitSet b) {
            if (b == null) {
                throw new NullPointerException();
            }
            return true;
        }
        
        @Override
        protected boolean word(final int base, final int u3, final long[] a3, final long[] b3, final long mask) {
            final long n = a3[u3] & ~(b3[u3] & mask);
            a3[u3] = n;
            return n == 0L;
        }
        
        @Override
        protected boolean block(final int base, final int u3, final int v3, final long[] a3, final long[] b3) {
            boolean isZero = true;
            for (int w3 = u3; w3 != v3; ++w3) {
                final boolean b4 = isZero;
                final int n = w3;
                final long n2 = a3[n] & ~b3[w3];
                a3[n] = n2;
                isZero = (b4 & n2 == 0L);
            }
            return isZero;
        }
    }
    
    protected static class ClearStrategy extends AbstractStrategy
    {
        @Override
        protected int properties() {
            return 3;
        }
        
        @Override
        protected boolean start(final SparseBitSet b) {
            return true;
        }
        
        @Override
        protected boolean word(final int base, final int u3, final long[] a3, final long[] b3, final long mask) {
            final long n = a3[u3] & ~mask;
            a3[u3] = n;
            return n == 0L;
        }
        
        @Override
        protected boolean block(final int base, final int u3, final int v3, final long[] a3, final long[] b3) {
            if (u3 != 0 || v3 != 32) {
                for (int w3 = u3; w3 != v3; ++w3) {
                    a3[w3] = 0L;
                }
            }
            return true;
        }
    }
    
    protected static class CopyStrategy extends AbstractStrategy
    {
        @Override
        protected int properties() {
            return 5;
        }
        
        @Override
        protected boolean start(final SparseBitSet b) {
            return true;
        }
        
        @Override
        protected boolean word(final int base, final int u3, final long[] a3, final long[] b3, final long mask) {
            final long n = b3[u3] & mask;
            a3[u3] = n;
            return n == 0L;
        }
        
        @Override
        protected boolean block(final int base, final int u3, final int v3, final long[] a3, final long[] b3) {
            boolean isZero = true;
            for (int w3 = u3; w3 != v3; ++w3) {
                final boolean b4 = isZero;
                final int n = w3;
                final long n2 = b3[w3];
                a3[n] = n2;
                isZero = (b4 & n2 == 0L);
            }
            return isZero;
        }
    }
    
    protected static class EqualsStrategy extends AbstractStrategy
    {
        boolean result;
        
        @Override
        protected int properties() {
            return 1;
        }
        
        @Override
        protected boolean start(final SparseBitSet b) {
            if (b == null) {
                throw new NullPointerException();
            }
            this.result = true;
            return false;
        }
        
        @Override
        protected boolean word(final int base, final int u3, final long[] a3, final long[] b3, final long mask) {
            final long word = a3[u3];
            this.result &= ((word & mask) == (b3[u3] & mask));
            return word == 0L;
        }
        
        @Override
        protected boolean block(final int base, final int u3, final int v3, final long[] a3, final long[] b3) {
            boolean isZero = true;
            for (int w3 = u3; w3 != v3; ++w3) {
                final long word = a3[w3];
                this.result &= (word == b3[w3]);
                isZero &= (word == 0L);
            }
            return isZero;
        }
    }
    
    protected static class FlipStrategy extends AbstractStrategy
    {
        @Override
        protected int properties() {
            return 0;
        }
        
        @Override
        protected boolean start(final SparseBitSet b) {
            return true;
        }
        
        @Override
        protected boolean word(final int base, final int u3, final long[] a3, final long[] b3, final long mask) {
            final long n = a3[u3] ^ mask;
            a3[u3] = n;
            return n == 0L;
        }
        
        @Override
        protected boolean block(final int base, final int u3, final int v3, final long[] a3, final long[] b3) {
            boolean isZero = true;
            for (int w3 = u3; w3 != v3; ++w3) {
                final boolean b4 = isZero;
                final int n = w3;
                final long n2 = ~a3[n];
                a3[n] = n2;
                isZero = (b4 & n2 == 0L);
            }
            return isZero;
        }
    }
    
    protected static class IntersectsStrategy extends AbstractStrategy
    {
        protected boolean result;
        
        @Override
        protected int properties() {
            return 3;
        }
        
        @Override
        protected boolean start(final SparseBitSet b) {
            if (b == null) {
                throw new NullPointerException();
            }
            return this.result = false;
        }
        
        @Override
        protected boolean word(final int base, final int u3, final long[] a3, final long[] b3, final long mask) {
            final long word = a3[u3];
            this.result |= ((word & b3[u3] & mask) != 0x0L);
            return word == 0L;
        }
        
        @Override
        protected boolean block(final int base, final int u3, final int v3, final long[] a3, final long[] b3) {
            boolean isZero = true;
            for (int w3 = u3; w3 != v3; ++w3) {
                final long word = a3[w3];
                this.result |= ((word & b3[w3]) != 0x0L);
                isZero &= (word == 0L);
            }
            return isZero;
        }
    }
    
    protected static class OrStrategy extends AbstractStrategy
    {
        @Override
        protected int properties() {
            return 9;
        }
        
        @Override
        protected boolean start(final SparseBitSet b) {
            if (b == null) {
                throw new NullPointerException();
            }
            return true;
        }
        
        @Override
        protected boolean word(final int base, final int u3, final long[] a3, final long[] b3, final long mask) {
            final long n = a3[u3] | (b3[u3] & mask);
            a3[u3] = n;
            return n == 0L;
        }
        
        @Override
        protected boolean block(final int base, final int u3, final int v3, final long[] a3, final long[] b3) {
            boolean isZero = true;
            for (int w3 = u3; w3 != v3; ++w3) {
                final boolean b4 = isZero;
                final int n = w3;
                final long n2 = a3[n] | b3[w3];
                a3[n] = n2;
                isZero = (b4 & n2 == 0L);
            }
            return isZero;
        }
    }
    
    protected static class SetStrategy extends AbstractStrategy
    {
        @Override
        protected int properties() {
            return 0;
        }
        
        @Override
        protected boolean start(final SparseBitSet b) {
            return true;
        }
        
        @Override
        protected boolean word(final int base, final int u3, final long[] a3, final long[] b3, final long mask) {
            a3[u3] |= mask;
            return false;
        }
        
        @Override
        protected boolean block(final int base, final int u3, final int v3, final long[] a3, final long[] b3) {
            for (int w3 = u3; w3 != v3; ++w3) {
                a3[w3] = -1L;
            }
            return false;
        }
    }
    
    protected class UpdateStrategy extends AbstractStrategy
    {
        protected transient int wMin;
        protected transient long wordMin;
        protected transient int wMax;
        protected transient long wordMax;
        protected transient long hash;
        protected transient int count;
        protected transient int cardinality;
        
        @Override
        protected int properties() {
            return 3;
        }
        
        @Override
        protected boolean start(final SparseBitSet b) {
            this.hash = 1234L;
            this.wMin = -1;
            this.wordMin = 0L;
            this.wMax = 0;
            this.wordMax = 0L;
            this.count = 0;
            this.cardinality = 0;
            return false;
        }
        
        @Override
        protected boolean word(final int base, final int u3, final long[] a3, final long[] b3, final long mask) {
            final long word = a3[u3];
            final long word2 = word & mask;
            if (word2 != 0L) {
                this.compute(base + u3, word2);
            }
            return word == 0L;
        }
        
        @Override
        protected boolean block(final int base, final int u3, final int v3, final long[] a3, final long[] b3) {
            boolean isZero = true;
            for (int w3 = 0; w3 != v3; ++w3) {
                final long word = a3[w3];
                if (word != 0L) {
                    isZero = false;
                    this.compute(base + w3, word);
                }
            }
            return isZero;
        }
        
        @Override
        protected void finish(final int a2Count, final int a3Count) {
            SparseBitSet.this.cache.a2Count = a2Count;
            SparseBitSet.this.cache.a3Count = a3Count;
            SparseBitSet.this.cache.count = this.count;
            SparseBitSet.this.cache.cardinality = this.cardinality;
            SparseBitSet.this.cache.length = (this.wMax + 1) * 64 - Long.numberOfLeadingZeros(this.wordMax);
            SparseBitSet.this.cache.size = SparseBitSet.this.cache.length - this.wMin * 64 - Long.numberOfTrailingZeros(this.wordMin);
            SparseBitSet.this.cache.hash = (int)(this.hash >> 32 ^ this.hash);
        }
        
        private void compute(final int index, final long word) {
            ++this.count;
            this.hash ^= word * (index + 1);
            if (this.wMin < 0) {
                this.wMin = index;
                this.wordMin = word;
            }
            this.wMax = index;
            this.wordMax = word;
            this.cardinality += Long.bitCount(word);
        }
    }
    
    protected static class XorStrategy extends AbstractStrategy
    {
        @Override
        protected int properties() {
            return 9;
        }
        
        @Override
        protected boolean start(final SparseBitSet b) {
            if (b == null) {
                throw new NullPointerException();
            }
            return true;
        }
        
        @Override
        protected boolean word(final int base, final int u3, final long[] a3, final long[] b3, final long mask) {
            final long n = a3[u3] ^ (b3[u3] & mask);
            a3[u3] = n;
            return n == 0L;
        }
        
        @Override
        protected boolean block(final int base, final int u3, final int v3, final long[] a3, final long[] b3) {
            boolean isZero = true;
            for (int w3 = u3; w3 != v3; ++w3) {
                final boolean b4 = isZero;
                final int n = w3;
                final long n2 = a3[n] ^ b3[w3];
                a3[n] = n2;
                isZero = (b4 & n2 == 0L);
            }
            return isZero;
        }
    }
}
