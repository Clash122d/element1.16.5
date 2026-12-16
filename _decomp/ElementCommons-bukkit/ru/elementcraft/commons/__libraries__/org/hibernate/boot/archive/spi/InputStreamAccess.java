// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi;

import java.io.IOException;
import java.util.function.Function;
import java.io.InputStream;

public interface InputStreamAccess
{
    String getStreamName();
    
    InputStream accessInputStream();
    
    default <X> X fromStream(final Function<InputStream, X> action) {
        final InputStream inputStream = this.accessInputStream();
        try {
            return action.apply(inputStream);
        }
        finally {
            try {
                inputStream.close();
            }
            catch (final IOException ex) {}
        }
    }
}
