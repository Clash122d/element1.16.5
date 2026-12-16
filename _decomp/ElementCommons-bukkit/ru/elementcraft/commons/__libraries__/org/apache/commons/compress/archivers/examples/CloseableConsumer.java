// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.compress.archivers.examples;

import java.io.IOException;
import java.io.Closeable;

public interface CloseableConsumer
{
    public static final CloseableConsumer CLOSING_CONSUMER = new CloseableConsumer() {
        @Override
        public void accept(final Closeable c) throws IOException {
            c.close();
        }
    };
    public static final CloseableConsumer NULL_CONSUMER = new CloseableConsumer() {
        @Override
        public void accept(final Closeable c) {
        }
    };
    
    void accept(final Closeable p0) throws IOException;
}
