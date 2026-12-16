// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.io.BufferedInputStream;
import java.util.Objects;
import java.io.InputStream;
import java.io.DataInputStream;
import java.util.ArrayList;
import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.nio.charset.StandardCharsets;

class Utils
{
    static final byte[] INIT_METHOD_NAME;
    static final byte[] CLINIT_METHOD_NAME;
    
    static byte[] toUTF8(final String string) {
        return string.getBytes(StandardCharsets.UTF_8);
    }
    
    static String fromUTF8(final byte[] bytes) {
        return new String(bytes, StandardCharsets.UTF_8);
    }
    
    static <K, V> Map<K, V[]> unfold(final Map<K, List<V>> map, final Class<V> listElementType) {
        if (map.isEmpty()) {
            return Collections.emptyMap();
        }
        final Map<K, V[]> result = new HashMap<K, V[]>();
        map.forEach((key, value) -> {
            final Object[] array = (Object[])Array.newInstance(listElementType, value.size());
            result.put(key, value.toArray(array));
            return;
        });
        return result;
    }
    
    static <T> List<T> listOfCapacity(final int capacity) {
        return (capacity > 0) ? new ArrayList<T>(capacity) : Collections.emptyList();
    }
    
    static {
        INIT_METHOD_NAME = toUTF8("<init>");
        CLINIT_METHOD_NAME = toUTF8("<clinit>");
    }
    
    static final class ReusableBufferedDataInputStream extends DataInputStream
    {
        private ReusableBufferedInputStream reusableBuffered;
        
        ReusableBufferedDataInputStream() {
            super(null);
            this.reusableBuffered = null;
        }
        
        void setInputStream(final InputStream in) {
            Objects.requireNonNull(in);
            if (in instanceof BufferedInputStream) {
                assert !(in instanceof ReusableBufferedInputStream);
                this.in = in;
            }
            else {
                if (this.in == null) {
                    if (this.reusableBuffered == null) {
                        this.reusableBuffered = new ReusableBufferedInputStream();
                    }
                    this.in = this.reusableBuffered;
                }
                this.reusableBuffered.setInputStream(in);
            }
        }
        
        @Override
        public void close() {
            if (this.in == this.reusableBuffered) {
                this.reusableBuffered.close();
            }
            else {
                this.in = null;
            }
        }
        
        @Override
        public boolean markSupported() {
            return false;
        }
        
        @Deprecated
        @Override
        public synchronized void mark(final int readlimit) {
            throw new UnsupportedOperationException("mark/reset not supported");
        }
        
        @Deprecated
        @Override
        public synchronized void reset() {
            throw new UnsupportedOperationException("mark/reset not supported");
        }
    }
    
    private static final class ReusableBufferedInputStream extends BufferedInputStream
    {
        private ReusableBufferedInputStream() {
            super(null);
        }
        
        void setInputStream(final InputStream in) {
            Objects.requireNonNull(in);
            if (this.pos != 0 && this.in != null) {
                throw new IllegalStateException("the stream cannot be reused");
            }
            this.in = in;
        }
        
        @Override
        public void close() {
            this.in = null;
            this.count = 0;
            this.pos = 0;
        }
        
        @Override
        public boolean markSupported() {
            return false;
        }
        
        @Deprecated
        @Override
        public synchronized void mark(final int readlimit) {
            throw new UnsupportedOperationException("mark/reset not supported");
        }
        
        @Deprecated
        @Override
        public synchronized void reset() {
            throw new UnsupportedOperationException("mark/reset not supported");
        }
    }
}
