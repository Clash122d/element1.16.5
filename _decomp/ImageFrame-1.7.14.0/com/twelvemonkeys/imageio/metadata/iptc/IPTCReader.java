// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.metadata.iptc;

import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharacterCodingException;
import com.twelvemonkeys.lang.StringUtil;
import javax.imageio.IIOException;
import java.nio.ByteBuffer;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.Charset;
import java.lang.constant.Constable;
import java.util.Arrays;
import java.io.IOException;
import java.util.Collection;
import com.twelvemonkeys.imageio.metadata.Entry;
import java.util.LinkedHashMap;
import com.twelvemonkeys.lang.Validate;
import com.twelvemonkeys.imageio.metadata.Directory;
import javax.imageio.stream.ImageInputStream;
import com.twelvemonkeys.imageio.metadata.MetadataReader;

public final class IPTCReader extends MetadataReader
{
    private static final int ENCODING_UNKNOWN = -1;
    private static final int ENCODING_UNSPECIFIED = 0;
    private static final int ENCODING_UTF_8 = 1779015;
    private int encoding;
    
    public IPTCReader() {
        this.encoding = 0;
    }
    
    @Override
    public Directory read(final ImageInputStream imageInputStream) throws IOException {
        Validate.notNull(imageInputStream, "input");
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (imageInputStream.read() == 28) {
            final short short1 = imageInputStream.readShort();
            final int unsignedShort = imageInputStream.readUnsignedShort();
            final boolean array = IPTC.Tags.isArray(short1);
            final IPTCEntry entry = this.readEntry(imageInputStream, short1, unsignedShort, array, array ? ((Entry)linkedHashMap.get(short1)) : null);
            if (entry != null) {
                linkedHashMap.put(short1, entry);
            }
        }
        return new IPTCDirectory(linkedHashMap.values());
    }
    
    private IPTCEntry mergeEntries(final short n, final Object o, final Entry entry) {
        final Object[] original = (Object[])((entry != null) ? entry.getValue() : null);
        Object[] array;
        if (o instanceof String) {
            if (original == null) {
                array = new String[] { (String)o };
            }
            else {
                final String[] original2 = (String[])original;
                array = Arrays.copyOf(original2, original2.length + 1);
                array[array.length - 1] = o;
            }
        }
        else if (original == null) {
            array = new Object[] { o };
        }
        else {
            array = Arrays.copyOf(original, ((String[])original).length + 1);
            array[array.length - 1] = o;
        }
        return new IPTCEntry(n, array);
    }
    
    private IPTCEntry readEntry(final ImageInputStream imageInputStream, final short n, final int n2, final boolean b, final Entry entry) throws IOException {
        Constable constable = null;
        switch (n) {
            case 346: {
                this.encoding = this.parseEncoding(imageInputStream, n2);
                return null;
            }
            case 512: {
                constable = imageInputStream.readUnsignedShort();
                break;
            }
            default: {
                if ((n & 0xFF00) != 0x200) {
                    final byte[] array = new byte[n2];
                    imageInputStream.readFully(array);
                    constable = (Constable)(Object)array;
                    break;
                }
                if (n2 < 1) {
                    constable = null;
                    break;
                }
                constable = this.parseString(imageInputStream, n2);
                break;
            }
        }
        return b ? this.mergeEntries(n, constable, entry) : new IPTCEntry(n, constable);
    }
    
    private int parseEncoding(final ImageInputStream imageInputStream, final int n) throws IOException {
        return (n == 3 && (imageInputStream.readUnsignedByte() << 16 | imageInputStream.readUnsignedByte() << 8 | imageInputStream.readUnsignedByte()) == 0x1B2547) ? 1779015 : -1;
    }
    
    private String parseString(final ImageInputStream imageInputStream, final int n) throws IOException {
        final byte[] array = new byte[n];
        imageInputStream.readFully(array);
        final CharsetDecoder decoder = Charset.forName("UTF-8").newDecoder();
        try {
            return decoder.onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT).decode(ByteBuffer.wrap(array)).toString();
        }
        catch (final CharacterCodingException cause) {
            if (this.encoding == 1779015) {
                throw new IIOException("Wrong encoding of IPTC data, explicitly set to UTF-8 in DataSet 1:90", cause);
            }
            return StringUtil.decode(array, 0, array.length, "ISO8859_1");
        }
    }
}
