// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.compress;

import java.nio.ByteBuffer;

public final class CompressLZF implements Compressor
{
    private static final int HASH_SIZE = 16384;
    private static final int MAX_LITERAL = 32;
    private static final int MAX_OFF = 8192;
    private static final int MAX_REF = 264;
    private int[] cachedHashTable;
    
    @Override
    public void setOptions(final String s) {
    }
    
    private static int first(final byte[] array, final int n) {
        return array[n] << 8 | (array[n + 1] & 0xFF);
    }
    
    private static int first(final ByteBuffer byteBuffer, final int n) {
        return byteBuffer.get(n) << 8 | (byteBuffer.get(n + 1) & 0xFF);
    }
    
    private static int next(final int n, final byte[] array, final int n2) {
        return n << 8 | (array[n2 + 2] & 0xFF);
    }
    
    private static int next(final int n, final ByteBuffer byteBuffer, final int n2) {
        return n << 8 | (byteBuffer.get(n2 + 2) & 0xFF);
    }
    
    private static int hash(final int n) {
        return n * 2777 >> 9 & 0x3FFF;
    }
    
    @Override
    public int compress(final byte[] array, int i, int n, final byte[] array2, int n2) {
        final int n3 = i;
        n += i;
        if (this.cachedHashTable == null) {
            this.cachedHashTable = new int[16384];
        }
        final int[] cachedHashTable = this.cachedHashTable;
        int n4 = 0;
        ++n2;
        int n5 = first(array, i);
        while (i < n - 4) {
            final byte b = array[i + 2];
            n5 = (n5 << 8) + (b & 0xFF);
            final int hash = hash(n5);
            final int n6 = cachedHashTable[hash];
            cachedHashTable[hash] = i;
            final int n7;
            if (n6 < i && n6 > n3 && (n7 = i - n6 - 1) < 8192 && array[n6 + 2] == b && array[n6 + 1] == (byte)(n5 >> 8) && array[n6] == (byte)(n5 >> 16)) {
                int n8 = n - i - 2;
                if (n8 > 264) {
                    n8 = 264;
                }
                if (n4 == 0) {
                    --n2;
                }
                else {
                    array2[n2 - n4 - 1] = (byte)(n4 - 1);
                    n4 = 0;
                }
                int n9;
                for (n9 = 3; n9 < n8 && array[n6 + n9] == array[i + n9]; ++n9) {}
                n9 -= 2;
                if (n9 < 7) {
                    array2[n2++] = (byte)((n7 >> 8) + (n9 << 5));
                }
                else {
                    array2[n2++] = (byte)((n7 >> 8) + 224);
                    array2[n2++] = (byte)(n9 - 7);
                }
                array2[n2++] = (byte)n7;
                ++n2;
                i += n9;
                final int next = next(first(array, i), array, i);
                cachedHashTable[hash(next)] = i++;
                n5 = next(next, array, i);
                cachedHashTable[hash(n5)] = i++;
            }
            else {
                array2[n2++] = array[i++];
                if (++n4 != 32) {
                    continue;
                }
                array2[n2 - n4 - 1] = (byte)(n4 - 1);
                n4 = 0;
                ++n2;
            }
        }
        while (i < n) {
            array2[n2++] = array[i++];
            if (++n4 == 32) {
                array2[n2 - n4 - 1] = (byte)(n4 - 1);
                n4 = 0;
                ++n2;
            }
        }
        array2[n2 - n4 - 1] = (byte)(n4 - 1);
        if (n4 == 0) {
            --n2;
        }
        return n2;
    }
    
    public int compress(final ByteBuffer byteBuffer, int i, final byte[] array, int n) {
        final int n2 = i;
        final int capacity = byteBuffer.capacity();
        if (this.cachedHashTable == null) {
            this.cachedHashTable = new int[16384];
        }
        final int[] cachedHashTable = this.cachedHashTable;
        int n3 = 0;
        ++n;
        int n4 = first(byteBuffer, i);
        while (i < capacity - 4) {
            final byte value = byteBuffer.get(i + 2);
            n4 = (n4 << 8) + (value & 0xFF);
            final int hash = hash(n4);
            final int n5 = cachedHashTable[hash];
            cachedHashTable[hash] = i;
            final int n6;
            if (n5 < i && n5 > n2 && (n6 = i - n5 - 1) < 8192 && byteBuffer.get(n5 + 2) == value && byteBuffer.get(n5 + 1) == (byte)(n4 >> 8) && byteBuffer.get(n5) == (byte)(n4 >> 16)) {
                int n7 = capacity - i - 2;
                if (n7 > 264) {
                    n7 = 264;
                }
                if (n3 == 0) {
                    --n;
                }
                else {
                    array[n - n3 - 1] = (byte)(n3 - 1);
                    n3 = 0;
                }
                int n8;
                for (n8 = 3; n8 < n7 && byteBuffer.get(n5 + n8) == byteBuffer.get(i + n8); ++n8) {}
                n8 -= 2;
                if (n8 < 7) {
                    array[n++] = (byte)((n6 >> 8) + (n8 << 5));
                }
                else {
                    array[n++] = (byte)((n6 >> 8) + 224);
                    array[n++] = (byte)(n8 - 7);
                }
                array[n++] = (byte)n6;
                ++n;
                i += n8;
                final int next = next(first(byteBuffer, i), byteBuffer, i);
                cachedHashTable[hash(next)] = i++;
                n4 = next(next, byteBuffer, i);
                cachedHashTable[hash(n4)] = i++;
            }
            else {
                array[n++] = byteBuffer.get(i++);
                if (++n3 != 32) {
                    continue;
                }
                array[n - n3 - 1] = (byte)(n3 - 1);
                n3 = 0;
                ++n;
            }
        }
        while (i < capacity) {
            array[n++] = byteBuffer.get(i++);
            if (++n3 == 32) {
                array[n - n3 - 1] = (byte)(n3 - 1);
                n3 = 0;
                ++n;
            }
        }
        array[n - n3 - 1] = (byte)(n3 - 1);
        if (n3 == 0) {
            --n;
        }
        return n;
    }
    
    @Override
    public void expand(final byte[] array, int n, final int n2, final byte[] array2, int i, final int n3) {
        if (n < 0 || i < 0 || n3 < 0) {
            throw new IllegalArgumentException();
        }
        do {
            int n4 = array[n++] & 0xFF;
            if (n4 < 32) {
                ++n4;
                System.arraycopy(array, n, array2, i, n4);
                i += n4;
                n += n4;
            }
            else {
                int n5 = n4 >> 5;
                if (n5 == 7) {
                    n5 += (array[n++] & 0xFF);
                }
                n5 += 2;
                int n6 = -((n4 & 0x1F) << 8) - 1 - (array[n++] & 0xFF) + i;
                if (i + n5 >= array2.length) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                for (int j = 0; j < n5; ++j) {
                    array2[i++] = array2[n6++];
                }
            }
        } while (i < n3);
    }
    
    public static void expand(final ByteBuffer byteBuffer, final ByteBuffer byteBuffer2) {
        do {
            int n = byteBuffer.get() & 0xFF;
            if (n < 32) {
                ++n;
                for (int i = 0; i < n; ++i) {
                    byteBuffer2.put(byteBuffer.get());
                }
            }
            else {
                int n2 = n >> 5;
                if (n2 == 7) {
                    n2 += (byteBuffer.get() & 0xFF);
                }
                n2 += 2;
                int n3 = -((n & 0x1F) << 8) - 1 - (byteBuffer.get() & 0xFF) + byteBuffer2.position();
                for (int j = 0; j < n2; ++j) {
                    byteBuffer2.put(byteBuffer2.get(n3++));
                }
            }
        } while (byteBuffer2.position() < byteBuffer2.capacity());
    }
    
    @Override
    public int getAlgorithm() {
        return 1;
    }
}
