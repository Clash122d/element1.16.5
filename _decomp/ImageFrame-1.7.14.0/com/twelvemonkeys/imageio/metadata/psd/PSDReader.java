// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.metadata.psd;

import com.twelvemonkeys.imageio.stream.SubImageInputStream;
import com.twelvemonkeys.lang.StringUtil;
import java.io.DataInput;
import java.io.IOException;
import java.io.EOFException;
import com.twelvemonkeys.imageio.metadata.Entry;
import java.util.Collection;
import javax.imageio.IIOException;
import java.util.ArrayList;
import com.twelvemonkeys.lang.Validate;
import com.twelvemonkeys.imageio.metadata.Directory;
import javax.imageio.stream.ImageInputStream;
import com.twelvemonkeys.imageio.metadata.MetadataReader;

public final class PSDReader extends MetadataReader
{
    @Override
    public Directory read(final ImageInputStream imageInputStream) throws IOException {
        Validate.notNull(imageInputStream, "input");
        final ArrayList list = new ArrayList();
        try {
            while (true) {
                final int int1 = imageInputStream.readInt();
                switch (int1) {
                    case 943868237:
                    case 1097287783:
                    case 1145262930:
                    case 1298486113:
                    case 1346917716: {
                        final short short1 = imageInputStream.readShort();
                        final PSDResource psdResource = new PSDResource(short1, imageInputStream);
                        list.add(new PSDEntry(short1, psdResource.name(), psdResource.data()));
                        continue;
                    }
                    default: {
                        throw new IIOException(String.format("Wrong image resource type, expected '8BIM': '%08x'", int1));
                    }
                }
            }
        }
        catch (final EOFException ex) {
            return new PSDDirectory(list);
        }
    }
    
    protected static class PSDResource
    {
        final short id;
        final String name;
        final long size;
        byte[] data;
        
        static String readPascalString(final DataInput dataInput) throws IOException {
            final int unsignedByte = dataInput.readUnsignedByte();
            if (unsignedByte == 0) {
                return "";
            }
            final byte[] array = new byte[unsignedByte];
            dataInput.readFully(array);
            return StringUtil.decode(array, 0, array.length, "ASCII");
        }
        
        PSDResource(final short id, final ImageInputStream imageInputStream) throws IOException {
            this.id = id;
            this.name = readPascalString(imageInputStream);
            if ((this.name.length() + 1) % 2 != 0) {
                imageInputStream.readByte();
            }
            this.size = imageInputStream.readUnsignedInt();
            final long streamPosition = imageInputStream.getStreamPosition();
            this.readData(new SubImageInputStream(imageInputStream, this.size));
            if (imageInputStream.getStreamPosition() != streamPosition + this.size) {
                imageInputStream.seek(streamPosition + this.size);
            }
            if (this.size % 2L != 0L) {
                imageInputStream.read();
            }
        }
        
        protected void readData(final ImageInputStream imageInputStream) throws IOException {
            imageInputStream.readFully(this.data = new byte[(int)this.size]);
        }
        
        public final int id() {
            return this.id;
        }
        
        public final byte[] data() {
            return this.data;
        }
        
        public String name() {
            return this.name;
        }
        
        @Override
        public String toString() {
            final StringBuilder stringBuilder = this.toStringBuilder();
            stringBuilder.append(", data length: ");
            stringBuilder.append(this.size);
            stringBuilder.append("]");
            return stringBuilder.toString();
        }
        
        protected StringBuilder toStringBuilder() {
            final StringBuilder sb = new StringBuilder(this.getClass().getSimpleName());
            sb.append("[ID: 0x");
            sb.append(Integer.toHexString(this.id));
            if (this.name != null && this.name.trim().length() != 0) {
                sb.append(", name: \"");
                sb.append(this.name);
                sb.append("\"");
            }
            return sb;
        }
    }
}
