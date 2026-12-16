// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.tools;

import java.util.Iterator;
import java.util.ArrayList;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.util.Comparator;

public class MultiDimension implements Comparator<long[]>
{
    private static final MultiDimension INSTANCE;
    
    protected MultiDimension() {
    }
    
    public static MultiDimension getInstance() {
        return MultiDimension.INSTANCE;
    }
    
    public int normalize(final int n, final double d, final double d2, final double d3) {
        if (d < d2 || d > d3) {
            throw new IllegalArgumentException(d2 + "<" + d + "<" + d3);
        }
        return (int)((d - d2) / (d3 - d2) * this.getMaxValue(n));
    }
    
    public int getMaxValue(final int i) {
        if (i < 2 || i > 32) {
            throw new IllegalArgumentException(Integer.toString(i));
        }
        return (int)((1L << getBitsPerValue(i)) - 1L);
    }
    
    private static int getBitsPerValue(final int n) {
        return Math.min(31, 64 / n);
    }
    
    public long interleave(final int... array) {
        final int length = array.length;
        final long lng = this.getMaxValue(length);
        final int bitsPerValue = getBitsPerValue(length);
        long n = 0L;
        for (int i = 0; i < length; ++i) {
            final long lng2 = array[i];
            if (lng2 < 0L || lng2 > lng) {
                throw new IllegalArgumentException("0<" + lng2 + "<" + lng);
            }
            for (int j = 0; j < bitsPerValue; ++j) {
                n |= (lng2 & 1L << j) << i + (length - 1) * j;
            }
        }
        return n;
    }
    
    public long interleave(final int i, final int j) {
        if (i < 0) {
            throw new IllegalArgumentException("0<" + i);
        }
        if (j < 0) {
            throw new IllegalArgumentException("0<" + j);
        }
        long n = 0L;
        for (int k = 0; k < 32; ++k) {
            n = (n | ((long)i & 1L << k) << k | ((long)j & 1L << k) << k + 1);
        }
        return n;
    }
    
    public int deinterleave(final int n, final long n2, final int n3) {
        final int bitsPerValue = getBitsPerValue(n);
        int n4 = 0;
        for (int i = 0; i < bitsPerValue; ++i) {
            n4 = (int)((long)n4 | (n2 >> n3 + (n - 1) * i & 1L << i));
        }
        return n4;
    }
    
    public String generatePreparedQuery(final String s, final String s2, final String[] array) {
        final StringBuilder sb = new StringBuilder("SELECT D.* FROM ");
        StringUtils.quoteIdentifier(sb, s).append(" D, TABLE(_FROM_ BIGINT=?, _TO_ BIGINT=?) WHERE ");
        StringUtils.quoteIdentifier(sb, s2).append(" BETWEEN _FROM_ AND _TO_");
        for (final String s3 : array) {
            sb.append(" AND ");
            StringUtils.quoteIdentifier(sb, s3).append("+1 BETWEEN ?+1 AND ?+1");
        }
        return sb.toString();
    }
    
    public ResultSet getResult(final PreparedStatement preparedStatement, final int[] array, final int[] array2) throws SQLException {
        final long[][] mortonRanges = this.getMortonRanges(array, array2);
        final int length = mortonRanges.length;
        final Long[] array3 = new Long[length];
        final Long[] array4 = new Long[length];
        for (int i = 0; i < length; ++i) {
            array3[i] = mortonRanges[i][0];
            array4[i] = mortonRanges[i][1];
        }
        preparedStatement.setObject(1, array3);
        preparedStatement.setObject(2, array4);
        final int length2 = array.length;
        int j = 0;
        int n = 3;
        while (j < length2) {
            preparedStatement.setInt(n++, array[j]);
            preparedStatement.setInt(n++, array2[j]);
            ++j;
        }
        return preparedStatement.executeQuery();
    }
    
    private long[][] getMortonRanges(final int[] array, final int[] array2) {
        final int length = array.length;
        if (array2.length != length) {
            throw new IllegalArgumentException(length + "=" + array2.length);
        }
        for (int i = 0; i < length; ++i) {
            if (array[i] > array2[i]) {
                final int n = array[i];
                array[i] = array2[i];
                array2[i] = n;
            }
        }
        final int size = getSize(array, array2, length);
        final ArrayList<long[]> list = new ArrayList<long[]>();
        this.addMortonRanges(list, array, array2, length, 0);
        this.combineEntries(list, size);
        return list.toArray(new long[0][]);
    }
    
    private static int getSize(final int[] array, final int[] array2, final int n) {
        int n2 = 1;
        for (int i = 0; i < n; ++i) {
            n2 *= array2[i] - array[i] + 1;
        }
        return n2;
    }
    
    private void combineEntries(final ArrayList<long[]> list, final int n) {
        list.sort(this);
        for (int i = 10; i < n; i += i / 2) {
            for (int j = 0; j < list.size() - 1; ++j) {
                final long[] array = list.get(j);
                final long[] array2 = list.get(j + 1);
                if (array[1] + i >= array2[0]) {
                    array[1] = array2[1];
                    list.remove(j + 1);
                    --j;
                }
            }
            int n2 = 0;
            for (final long[] array3 : list) {
                n2 += (int)(array3[1] - array3[0] + 1L);
            }
            if (n2 > 2 * n) {
                break;
            }
            if (list.size() < 100) {
                break;
            }
        }
    }
    
    @Override
    public int compare(final long[] array, final long[] array2) {
        return (array[0] > array2[0]) ? 1 : -1;
    }
    
    private void addMortonRanges(final ArrayList<long[]> list, final int[] array, final int[] array2, final int n, final int i) {
        if (i > 100) {
            throw new IllegalArgumentException(Integer.toString(i));
        }
        int n2 = 0;
        int n3 = 0;
        long j = 1L;
        for (int k = 0; k < n; ++k) {
            final int l = array2[k] - array[k];
            if (l < 0) {
                throw new IllegalArgumentException(Integer.toString(l));
            }
            j *= l + 1;
            if (j < 0L) {
                throw new IllegalArgumentException(Long.toString(j));
            }
            if (l > n3) {
                n3 = l;
                n2 = k;
            }
        }
        final long interleave = this.interleave(array);
        final long interleave2 = this.interleave(array2);
        if (interleave2 < interleave) {
            throw new IllegalArgumentException(interleave2 + "<" + interleave);
        }
        if (interleave2 - interleave + 1L == j) {
            list.add(new long[] { interleave, interleave2 });
        }
        else {
            final int middle = findMiddle(array[n2], array2[n2]);
            final int n4 = array2[n2];
            array2[n2] = middle;
            this.addMortonRanges(list, array, array2, n, i + 1);
            array2[n2] = n4;
            final int n5 = array[n2];
            array[n2] = middle + 1;
            this.addMortonRanges(list, array, array2, n, i + 1);
            array[n2] = n5;
        }
    }
    
    private static int roundUp(final int n, final int n2) {
        return n + n2 - 1 & -n2;
    }
    
    private static int findMiddle(final int i, final int j) {
        final int n = j - i - 1;
        if (n == 0) {
            return i;
        }
        if (n == 1) {
            return i + 1;
        }
        int n2;
        for (n2 = 0; 1 << n2 < n; ++n2) {}
        --n2;
        final int k = roundUp(i + 2, 1 << n2) - 1;
        if (k <= i || k >= j) {
            throw new IllegalArgumentException(i + "<" + k + "<" + j);
        }
        return k;
    }
    
    static {
        INSTANCE = new MultiDimension();
    }
}
