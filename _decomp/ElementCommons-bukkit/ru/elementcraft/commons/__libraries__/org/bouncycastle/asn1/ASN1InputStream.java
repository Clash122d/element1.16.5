// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1;

import java.io.EOFException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.io.Streams;
import java.io.IOException;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.FilterInputStream;

public class ASN1InputStream extends FilterInputStream implements BERTags
{
    private final int limit;
    private final boolean lazyEvaluate;
    private final byte[][] tmpBuffers;
    
    public ASN1InputStream(final InputStream inputStream) {
        this(inputStream, StreamUtil.findLimit(inputStream));
    }
    
    public ASN1InputStream(final byte[] buf) {
        this(new ByteArrayInputStream(buf), buf.length);
    }
    
    public ASN1InputStream(final byte[] buf, final boolean b) {
        this(new ByteArrayInputStream(buf), buf.length, b);
    }
    
    public ASN1InputStream(final InputStream inputStream, final int n) {
        this(inputStream, n, false);
    }
    
    public ASN1InputStream(final InputStream inputStream, final boolean b) {
        this(inputStream, StreamUtil.findLimit(inputStream), b);
    }
    
    public ASN1InputStream(final InputStream in, final int limit, final boolean lazyEvaluate) {
        super(in);
        this.limit = limit;
        this.lazyEvaluate = lazyEvaluate;
        this.tmpBuffers = new byte[11][];
    }
    
    int getLimit() {
        return this.limit;
    }
    
    protected int readLength() throws IOException {
        return readLength(this, this.limit, false);
    }
    
    protected void readFully(final byte[] array) throws IOException {
        if (Streams.readFully(this, array) != array.length) {
            throw new EOFException("EOF encountered in middle of object");
        }
    }
    
    protected ASN1Primitive buildObject(final int n, final int i, final int n2) throws IOException {
        final boolean b = (n & 0x20) != 0x0;
        final DefiniteLengthInputStream definiteLengthInputStream = new DefiniteLengthInputStream(this, n2, this.limit);
        if ((n & 0x40) != 0x0) {
            return new DLApplicationSpecific(b, i, definiteLengthInputStream.toByteArray());
        }
        if ((n & 0x80) != 0x0) {
            return new ASN1StreamParser(definiteLengthInputStream).readTaggedObject(b, i);
        }
        if (!b) {
            return createPrimitiveDERObject(i, definiteLengthInputStream, this.tmpBuffers);
        }
        switch (i) {
            case 4: {
                final ASN1EncodableVector vector = this.readVector(definiteLengthInputStream);
                final ASN1OctetString[] array = new ASN1OctetString[vector.size()];
                for (int j = 0; j != array.length; ++j) {
                    final ASN1Encodable value = vector.get(j);
                    if (!(value instanceof ASN1OctetString)) {
                        throw new ASN1Exception("unknown object encountered in constructed OCTET STRING: " + ((ASN1OctetString)value).getClass());
                    }
                    array[j] = (ASN1OctetString)value;
                }
                return new BEROctetString(array);
            }
            case 16: {
                if (this.lazyEvaluate) {
                    return new LazyEncodedSequence(definiteLengthInputStream.toByteArray());
                }
                return DLFactory.createSequence(this.readVector(definiteLengthInputStream));
            }
            case 17: {
                return DLFactory.createSet(this.readVector(definiteLengthInputStream));
            }
            case 8: {
                return new DLExternal(this.readVector(definiteLengthInputStream));
            }
            default: {
                throw new IOException("unknown tag " + i + " encountered");
            }
        }
    }
    
    ASN1EncodableVector readVector(final DefiniteLengthInputStream definiteLengthInputStream) throws IOException {
        if (definiteLengthInputStream.getRemaining() < 1) {
            return new ASN1EncodableVector(0);
        }
        final ASN1InputStream asn1InputStream = new ASN1InputStream(definiteLengthInputStream);
        final ASN1EncodableVector asn1EncodableVector = new ASN1EncodableVector();
        ASN1Primitive object;
        while ((object = asn1InputStream.readObject()) != null) {
            asn1EncodableVector.add(object);
        }
        return asn1EncodableVector;
    }
    
    public ASN1Primitive readObject() throws IOException {
        final int read = this.read();
        if (read <= 0) {
            if (read == 0) {
                throw new IOException("unexpected end-of-contents marker");
            }
            return null;
        }
        else {
            final int tagNumber = readTagNumber(this, read);
            final boolean b = (read & 0x20) != 0x0;
            final int length = this.readLength();
            if (length < 0) {
                if (!b) {
                    throw new IOException("indefinite-length primitive encoding encountered");
                }
                final ASN1StreamParser asn1StreamParser = new ASN1StreamParser(new IndefiniteLengthInputStream(this, this.limit), this.limit);
                if ((read & 0x40) != 0x0) {
                    return new BERApplicationSpecificParser(tagNumber, asn1StreamParser).getLoadedObject();
                }
                if ((read & 0x80) != 0x0) {
                    return new BERTaggedObjectParser(true, tagNumber, asn1StreamParser).getLoadedObject();
                }
                switch (tagNumber) {
                    case 4: {
                        return new BEROctetStringParser(asn1StreamParser).getLoadedObject();
                    }
                    case 16: {
                        return new BERSequenceParser(asn1StreamParser).getLoadedObject();
                    }
                    case 17: {
                        return new BERSetParser(asn1StreamParser).getLoadedObject();
                    }
                    case 8: {
                        return new DERExternalParser(asn1StreamParser).getLoadedObject();
                    }
                    default: {
                        throw new IOException("unknown BER object encountered");
                    }
                }
            }
            else {
                try {
                    return this.buildObject(read, tagNumber, length);
                }
                catch (final IllegalArgumentException ex) {
                    throw new ASN1Exception("corrupted stream detected", ex);
                }
            }
        }
    }
    
    static int readTagNumber(final InputStream inputStream, final int n) throws IOException {
        int n2 = n & 0x1F;
        if (n2 == 31) {
            int n3 = 0;
            int n4 = inputStream.read();
            if ((n4 & 0x7F) == 0x0) {
                throw new IOException("corrupted stream - invalid high tag number found");
            }
            while (n4 >= 0 && (n4 & 0x80) != 0x0) {
                n3 = (n3 | (n4 & 0x7F)) << 7;
                n4 = inputStream.read();
            }
            if (n4 < 0) {
                throw new EOFException("EOF found inside tag value.");
            }
            n2 = (n3 | (n4 & 0x7F));
        }
        return n2;
    }
    
    static int readLength(final InputStream inputStream, final int i, final boolean b) throws IOException {
        int read = inputStream.read();
        if (read < 0) {
            throw new EOFException("EOF found when length expected");
        }
        if (read == 128) {
            return -1;
        }
        if (read > 127) {
            final int j = read & 0x7F;
            if (j > 4) {
                throw new IOException("DER length more than 4 bytes: " + j);
            }
            read = 0;
            for (int k = 0; k < j; ++k) {
                final int read2 = inputStream.read();
                if (read2 < 0) {
                    throw new EOFException("EOF found reading length");
                }
                read = (read << 8) + read2;
            }
            if (read < 0) {
                throw new IOException("corrupted stream - negative length found");
            }
            if (read >= i && !b) {
                throw new IOException("corrupted stream - out of bounds length found: " + read + " >= " + i);
            }
        }
        return read;
    }
    
    private static byte[] getBuffer(final DefiniteLengthInputStream definiteLengthInputStream, final byte[][] array) throws IOException {
        final int remaining = definiteLengthInputStream.getRemaining();
        if (remaining >= array.length) {
            return definiteLengthInputStream.toByteArray();
        }
        byte[] array2 = array[remaining];
        if (array2 == null) {
            final int n = remaining;
            final byte[] array3 = new byte[remaining];
            array[n] = array3;
            array2 = array3;
        }
        definiteLengthInputStream.readAllIntoByteArray(array2);
        return array2;
    }
    
    private static char[] getBMPCharBuffer(final DefiniteLengthInputStream definiteLengthInputStream) throws IOException {
        int i = definiteLengthInputStream.getRemaining();
        if (0x0 != (i & 0x1)) {
            throw new IOException("malformed BMPString encoding encountered");
        }
        final char[] array = new char[i / 2];
        int n = 0;
        final byte[] array2 = new byte[8];
        while (i >= 8) {
            if (Streams.readFully(definiteLengthInputStream, array2, 0, 8) != 8) {
                throw new EOFException("EOF encountered in middle of BMPString");
            }
            array[n] = (char)(array2[0] << 8 | (array2[1] & 0xFF));
            array[n + 1] = (char)(array2[2] << 8 | (array2[3] & 0xFF));
            array[n + 2] = (char)(array2[4] << 8 | (array2[5] & 0xFF));
            array[n + 3] = (char)(array2[6] << 8 | (array2[7] & 0xFF));
            n += 4;
            i -= 8;
        }
        if (i > 0) {
            if (Streams.readFully(definiteLengthInputStream, array2, 0, i) != i) {
                throw new EOFException("EOF encountered in middle of BMPString");
            }
            int j = 0;
            do {
                array[n++] = (char)(array2[j++] << 8 | (array2[j++] & 0xFF));
            } while (j < i);
        }
        if (0 != definiteLengthInputStream.getRemaining() || array.length != n) {
            throw new IllegalStateException();
        }
        return array;
    }
    
    static ASN1Primitive createPrimitiveDERObject(final int i, final DefiniteLengthInputStream definiteLengthInputStream, final byte[][] array) throws IOException {
        switch (i) {
            case 3: {
                return ASN1BitString.fromInputStream(definiteLengthInputStream.getRemaining(), definiteLengthInputStream);
            }
            case 30: {
                return new DERBMPString(getBMPCharBuffer(definiteLengthInputStream));
            }
            case 1: {
                return ASN1Boolean.fromOctetString(getBuffer(definiteLengthInputStream, array));
            }
            case 10: {
                return ASN1Enumerated.fromOctetString(getBuffer(definiteLengthInputStream, array));
            }
            case 24: {
                return new ASN1GeneralizedTime(definiteLengthInputStream.toByteArray());
            }
            case 27: {
                return new DERGeneralString(definiteLengthInputStream.toByteArray());
            }
            case 22: {
                return new DERIA5String(definiteLengthInputStream.toByteArray());
            }
            case 2: {
                return new ASN1Integer(definiteLengthInputStream.toByteArray(), false);
            }
            case 5: {
                return DERNull.INSTANCE;
            }
            case 18: {
                return new DERNumericString(definiteLengthInputStream.toByteArray());
            }
            case 6: {
                return ASN1ObjectIdentifier.fromOctetString(getBuffer(definiteLengthInputStream, array));
            }
            case 4: {
                return new DEROctetString(definiteLengthInputStream.toByteArray());
            }
            case 19: {
                return new DERPrintableString(definiteLengthInputStream.toByteArray());
            }
            case 20: {
                return new DERT61String(definiteLengthInputStream.toByteArray());
            }
            case 28: {
                return new DERUniversalString(definiteLengthInputStream.toByteArray());
            }
            case 23: {
                return new ASN1UTCTime(definiteLengthInputStream.toByteArray());
            }
            case 12: {
                return new DERUTF8String(definiteLengthInputStream.toByteArray());
            }
            case 26: {
                return new DERVisibleString(definiteLengthInputStream.toByteArray());
            }
            case 25: {
                return new DERGraphicString(definiteLengthInputStream.toByteArray());
            }
            case 21: {
                return new DERVideotexString(definiteLengthInputStream.toByteArray());
            }
            default: {
                throw new IOException("unknown tag " + i + " encountered");
            }
        }
    }
}
