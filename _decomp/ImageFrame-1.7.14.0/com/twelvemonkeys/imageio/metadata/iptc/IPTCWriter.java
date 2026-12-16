// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.metadata.iptc;

import java.nio.charset.StandardCharsets;
import java.io.IOException;
import java.util.Iterator;
import com.twelvemonkeys.imageio.metadata.Entry;
import com.twelvemonkeys.lang.Validate;
import javax.imageio.stream.ImageOutputStream;
import com.twelvemonkeys.imageio.metadata.Directory;
import com.twelvemonkeys.imageio.metadata.MetadataWriter;

public final class IPTCWriter extends MetadataWriter
{
    @Override
    public boolean write(final Directory directory, final ImageOutputStream imageOutputStream) throws IOException {
        Validate.notNull(directory, "directory");
        Validate.notNull(imageOutputStream, "stream");
        for (final Entry entry : directory) {
            final int intValue = (int)entry.getIdentifier();
            final Object value = entry.getValue();
            if (IPTC.Tags.isArray((short)intValue)) {
                for (final Object o : (Object[])value) {
                    imageOutputStream.write(28);
                    imageOutputStream.writeShort(intValue);
                    this.writeValue(imageOutputStream, o);
                }
            }
            else {
                imageOutputStream.write(28);
                imageOutputStream.writeShort(intValue);
                this.writeValue(imageOutputStream, value);
            }
        }
        return false;
    }
    
    private void writeValue(final ImageOutputStream imageOutputStream, final Object o) throws IOException {
        if (o instanceof String) {
            final byte[] bytes = ((String)o).getBytes(StandardCharsets.UTF_8);
            imageOutputStream.writeShort(bytes.length);
            imageOutputStream.write(bytes);
        }
        else if (o instanceof byte[]) {
            final byte[] array = (byte[])o;
            imageOutputStream.writeShort(array.length);
            imageOutputStream.write(array);
        }
        else if (o instanceof Integer) {
            imageOutputStream.writeShort(2);
            imageOutputStream.writeShort((int)o);
        }
    }
}
