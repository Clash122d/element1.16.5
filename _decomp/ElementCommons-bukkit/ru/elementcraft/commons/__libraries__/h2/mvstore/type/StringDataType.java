// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.type;

import ru.elementcraft.commons.__libraries__.h2.mvstore.WriteBuffer;
import ru.elementcraft.commons.__libraries__.h2.mvstore.DataUtils;
import java.nio.ByteBuffer;

public class StringDataType extends BasicDataType<String>
{
    public static final StringDataType INSTANCE;
    private static final String[] EMPTY_STRING_ARR;
    
    @Override
    public String[] createStorage(final int n) {
        return (n == 0) ? StringDataType.EMPTY_STRING_ARR : new String[n];
    }
    
    @Override
    public int compare(final String s, final String anotherString) {
        return s.compareTo(anotherString);
    }
    
    @Override
    public int binarySearch(final String s, final Object o, final int n, final int n2) {
        final String[] array = this.cast(o);
        int i = 0;
        int n3 = n - 1;
        int n4 = n2 - 1;
        if (n4 < 0 || n4 > n3) {
            n4 = n3 >>> 1;
        }
        while (i <= n3) {
            final int compareTo = s.compareTo(array[n4]);
            if (compareTo > 0) {
                i = n4 + 1;
            }
            else {
                if (compareTo >= 0) {
                    return n4;
                }
                n3 = n4 - 1;
            }
            n4 = i + n3 >>> 1;
        }
        return -(i + 1);
    }
    
    @Override
    public int getMemory(final String s) {
        return 24 + 2 * s.length();
    }
    
    @Override
    public String read(final ByteBuffer byteBuffer) {
        return DataUtils.readString(byteBuffer);
    }
    
    @Override
    public void write(final WriteBuffer writeBuffer, final String s) {
        final int length = s.length();
        writeBuffer.putVarInt(length).putStringData(s, length);
    }
    
    static {
        INSTANCE = new StringDataType();
        EMPTY_STRING_ARR = new String[0];
    }
}
