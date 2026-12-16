// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.utility;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public class StreamDrainer
{
    public static final int DEFAULT_BUFFER_SIZE = 1024;
    public static final StreamDrainer DEFAULT;
    private static final int END_OF_STREAM = -1;
    private static final int FROM_BEGINNING = 0;
    private final int bufferSize;
    
    public StreamDrainer() {
        this(1024);
    }
    
    public StreamDrainer(final int bufferSize) {
        this.bufferSize = bufferSize;
    }
    
    public byte[] drain(final InputStream inputStream) throws IOException {
        final List<byte[]> previousBytes = new ArrayList<byte[]>();
        byte[] currentArray = new byte[this.bufferSize];
        int currentIndex = 0;
        int currentRead;
        do {
            currentRead = inputStream.read(currentArray, currentIndex, this.bufferSize - currentIndex);
            currentIndex += Math.max(currentRead, 0);
            if (currentIndex == this.bufferSize) {
                previousBytes.add(currentArray);
                currentArray = new byte[this.bufferSize];
                currentIndex = 0;
            }
        } while (currentRead != -1);
        final byte[] result = new byte[previousBytes.size() * this.bufferSize + currentIndex];
        int arrayIndex = 0;
        for (final byte[] previousByte : previousBytes) {
            System.arraycopy(previousByte, 0, result, arrayIndex++ * this.bufferSize, this.bufferSize);
        }
        System.arraycopy(currentArray, 0, result, arrayIndex * this.bufferSize, currentIndex);
        return result;
    }
    
    static {
        DEFAULT = new StreamDrainer();
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.bufferSize == ((StreamDrainer)o).bufferSize);
    }
    
    @Override
    public int hashCode() {
        return this.getClass().hashCode() * 31 + this.bufferSize;
    }
}
