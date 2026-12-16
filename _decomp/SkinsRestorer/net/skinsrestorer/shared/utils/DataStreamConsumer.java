// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.utils;

import java.io.IOException;
import java.io.OutputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;

public interface DataStreamConsumer extends IOExceptionConsumer<DataOutputStream>
{
    default byte[] toByteArray() {
        final ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        final DataOutputStream out = new DataOutputStream(bytes);
        try {
            this.accept(out);
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
        return bytes.toByteArray();
    }
}
