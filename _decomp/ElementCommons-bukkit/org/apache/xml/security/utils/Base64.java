// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.utils;

import java.io.InputStream;
import java.io.OutputStream;
import java.io.IOException;
import java.io.BufferedReader;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.Text;
import org.apache.xml.security.exceptions.Base64DecodingException;
import org.w3c.dom.Element;
import java.math.BigInteger;

@Deprecated
public final class Base64
{
    public static final int BASE64DEFAULTLENGTH = 76;
    private static final int BASELENGTH = 255;
    private static final int LOOKUPLENGTH = 64;
    private static final int TWENTYFOURBITGROUP = 24;
    private static final int EIGHTBIT = 8;
    private static final int SIXTEENBIT = 16;
    private static final int FOURBYTE = 4;
    private static final int SIGN = -128;
    private static final char PAD = '=';
    private static final byte[] base64Alphabet;
    private static final char[] lookUpBase64Alphabet;
    
    private Base64() {
    }
    
    static final byte[] getBytes(final BigInteger big, int bitlen) {
        bitlen = bitlen + 7 >> 3 << 3;
        if (bitlen < big.bitLength()) {
            throw new IllegalArgumentException(I18n.translate("utils.Base64.IllegalBitlength"));
        }
        final byte[] bigBytes = big.toByteArray();
        if (big.bitLength() % 8 != 0 && big.bitLength() / 8 + 1 == bitlen / 8) {
            return bigBytes;
        }
        int startSrc = 0;
        int bigLen = bigBytes.length;
        if (big.bitLength() % 8 == 0) {
            startSrc = 1;
            --bigLen;
        }
        final int startDst = bitlen / 8 - bigLen;
        final byte[] resizedBytes = new byte[bitlen / 8];
        System.arraycopy(bigBytes, startSrc, resizedBytes, startDst, bigLen);
        return resizedBytes;
    }
    
    public static final String encode(final BigInteger big) {
        final byte[] bytes = XMLUtils.getBytes(big, big.bitLength());
        return XMLUtils.encodeToString(bytes);
    }
    
    public static final byte[] encode(final BigInteger big, int bitlen) {
        bitlen = bitlen + 7 >> 3 << 3;
        if (bitlen < big.bitLength()) {
            throw new IllegalArgumentException(I18n.translate("utils.Base64.IllegalBitlength"));
        }
        final byte[] bigBytes = big.toByteArray();
        if (big.bitLength() % 8 != 0 && big.bitLength() / 8 + 1 == bitlen / 8) {
            return bigBytes;
        }
        int startSrc = 0;
        int bigLen = bigBytes.length;
        if (big.bitLength() % 8 == 0) {
            startSrc = 1;
            --bigLen;
        }
        final int startDst = bitlen / 8 - bigLen;
        final byte[] resizedBytes = new byte[bitlen / 8];
        System.arraycopy(bigBytes, startSrc, resizedBytes, startDst, bigLen);
        return resizedBytes;
    }
    
    public static final BigInteger decodeBigIntegerFromElement(final Element element) throws Base64DecodingException {
        return new BigInteger(1, decode(element));
    }
    
    public static final BigInteger decodeBigIntegerFromText(final Text text) throws Base64DecodingException {
        return new BigInteger(1, decode(text.getData()));
    }
    
    public static final void fillElementWithBigInteger(final Element element, final BigInteger biginteger) {
        String encodedInt = encode(biginteger);
        if (!XMLUtils.ignoreLineBreaks() && encodedInt.length() > 76) {
            encodedInt = "\n" + encodedInt + "\n";
        }
        final Document doc = element.getOwnerDocument();
        final Text text = doc.createTextNode(encodedInt);
        element.appendChild(text);
    }
    
    public static final byte[] decode(final Element element) throws Base64DecodingException {
        Node sibling = element.getFirstChild();
        final StringBuilder sb = new StringBuilder();
        while (sibling != null) {
            if (sibling.getNodeType() == 3) {
                final Text t = (Text)sibling;
                sb.append(t.getData());
            }
            sibling = sibling.getNextSibling();
        }
        return decode(sb.toString());
    }
    
    public static final Element encodeToElement(final Document doc, final String localName, final byte[] bytes) {
        final Element el = XMLUtils.createElementInSignatureSpace(doc, localName);
        final Text text = doc.createTextNode(encode(bytes));
        el.appendChild(text);
        return el;
    }
    
    public static final byte[] decode(final byte[] base64) throws Base64DecodingException {
        return decodeInternal(base64, -1);
    }
    
    public static final String encode(final byte[] binaryData) {
        return XMLUtils.ignoreLineBreaks() ? encode(binaryData, Integer.MAX_VALUE) : encode(binaryData, 76);
    }
    
    public static final byte[] decode(final BufferedReader reader) throws IOException, Base64DecodingException {
        byte[] retBytes = null;
        final UnsyncByteArrayOutputStream baos = new UnsyncByteArrayOutputStream();
        try {
            String line;
            while (null != (line = reader.readLine())) {
                final byte[] bytes = decode(line);
                baos.write(bytes);
            }
            retBytes = baos.toByteArray();
        }
        finally {
            baos.close();
        }
        return retBytes;
    }
    
    protected static final boolean isWhiteSpace(final byte octet) {
        return octet == 32 || octet == 13 || octet == 10 || octet == 9;
    }
    
    protected static final boolean isPad(final byte octet) {
        return octet == 61;
    }
    
    public static final String encode(final byte[] binaryData, int length) {
        if (length < 4) {
            length = Integer.MAX_VALUE;
        }
        if (binaryData == null) {
            return null;
        }
        final long lengthDataBits = binaryData.length * 8L;
        if (lengthDataBits == 0L) {
            return "";
        }
        final long fewerThan24bits = lengthDataBits % 24L;
        final int numberTriplets = (int)(lengthDataBits / 24L);
        final int numberQuartet = (fewerThan24bits != 0L) ? (numberTriplets + 1) : numberTriplets;
        final int quartesPerLine = length / 4;
        final int numberLines = (numberQuartet - 1) / quartesPerLine;
        char[] encodedData = null;
        encodedData = new char[numberQuartet * 4 + numberLines * 2];
        byte k = 0;
        byte l = 0;
        byte b1 = 0;
        byte b2 = 0;
        byte b3 = 0;
        int encodedIndex = 0;
        int dataIndex = 0;
        int i = 0;
        for (int line = 0; line < numberLines; ++line) {
            for (int quartet = 0; quartet < 19; ++quartet) {
                b1 = binaryData[dataIndex++];
                b2 = binaryData[dataIndex++];
                b3 = binaryData[dataIndex++];
                l = (byte)(b2 & 0xF);
                k = (byte)(b1 & 0x3);
                final byte val1 = ((b1 & 0xFFFFFF80) == 0x0) ? ((byte)(b1 >> 2)) : ((byte)(b1 >> 2 ^ 0xC0));
                final byte val2 = ((b2 & 0xFFFFFF80) == 0x0) ? ((byte)(b2 >> 4)) : ((byte)(b2 >> 4 ^ 0xF0));
                final byte val3 = ((b3 & 0xFFFFFF80) == 0x0) ? ((byte)(b3 >> 6)) : ((byte)(b3 >> 6 ^ 0xFC));
                encodedData[encodedIndex++] = Base64.lookUpBase64Alphabet[val1];
                encodedData[encodedIndex++] = Base64.lookUpBase64Alphabet[val2 | k << 4];
                encodedData[encodedIndex++] = Base64.lookUpBase64Alphabet[l << 2 | val3];
                encodedData[encodedIndex++] = Base64.lookUpBase64Alphabet[b3 & 0x3F];
                ++i;
            }
            encodedData[encodedIndex++] = '\r';
            encodedData[encodedIndex++] = '\n';
        }
        while (i < numberTriplets) {
            b1 = binaryData[dataIndex++];
            b2 = binaryData[dataIndex++];
            b3 = binaryData[dataIndex++];
            l = (byte)(b2 & 0xF);
            k = (byte)(b1 & 0x3);
            final byte val4 = ((b1 & 0xFFFFFF80) == 0x0) ? ((byte)(b1 >> 2)) : ((byte)(b1 >> 2 ^ 0xC0));
            final byte val5 = ((b2 & 0xFFFFFF80) == 0x0) ? ((byte)(b2 >> 4)) : ((byte)(b2 >> 4 ^ 0xF0));
            final byte val6 = ((b3 & 0xFFFFFF80) == 0x0) ? ((byte)(b3 >> 6)) : ((byte)(b3 >> 6 ^ 0xFC));
            encodedData[encodedIndex++] = Base64.lookUpBase64Alphabet[val4];
            encodedData[encodedIndex++] = Base64.lookUpBase64Alphabet[val5 | k << 4];
            encodedData[encodedIndex++] = Base64.lookUpBase64Alphabet[l << 2 | val6];
            encodedData[encodedIndex++] = Base64.lookUpBase64Alphabet[b3 & 0x3F];
            ++i;
        }
        if (fewerThan24bits == 8L) {
            b1 = binaryData[dataIndex];
            k = (byte)(b1 & 0x3);
            final byte val4 = ((b1 & 0xFFFFFF80) == 0x0) ? ((byte)(b1 >> 2)) : ((byte)(b1 >> 2 ^ 0xC0));
            encodedData[encodedIndex++] = Base64.lookUpBase64Alphabet[val4];
            encodedData[encodedIndex++] = Base64.lookUpBase64Alphabet[k << 4];
            encodedData[encodedIndex++] = '=';
            encodedData[encodedIndex++] = '=';
        }
        else if (fewerThan24bits == 16L) {
            b1 = binaryData[dataIndex];
            b2 = binaryData[dataIndex + 1];
            l = (byte)(b2 & 0xF);
            k = (byte)(b1 & 0x3);
            final byte val4 = ((b1 & 0xFFFFFF80) == 0x0) ? ((byte)(b1 >> 2)) : ((byte)(b1 >> 2 ^ 0xC0));
            final byte val5 = ((b2 & 0xFFFFFF80) == 0x0) ? ((byte)(b2 >> 4)) : ((byte)(b2 >> 4 ^ 0xF0));
            encodedData[encodedIndex++] = Base64.lookUpBase64Alphabet[val4];
            encodedData[encodedIndex++] = Base64.lookUpBase64Alphabet[val5 | k << 4];
            encodedData[encodedIndex++] = Base64.lookUpBase64Alphabet[l << 2];
            encodedData[encodedIndex++] = '=';
        }
        return new String(encodedData);
    }
    
    public static final byte[] decode(final String encoded) throws Base64DecodingException {
        if (encoded == null) {
            return null;
        }
        final byte[] bytes = new byte[encoded.length()];
        final int len = getBytesInternal(encoded, bytes);
        return decodeInternal(bytes, len);
    }
    
    protected static final int getBytesInternal(final String s, final byte[] result) {
        final int length = s.length();
        int newSize = 0;
        for (int i = 0; i < length; ++i) {
            final byte dataS = (byte)s.charAt(i);
            if (!isWhiteSpace(dataS)) {
                result[newSize++] = dataS;
            }
        }
        return newSize;
    }
    
    protected static final byte[] decodeInternal(final byte[] base64Data, int len) throws Base64DecodingException {
        if (len == -1) {
            len = removeWhiteSpace(base64Data);
        }
        if (len % 4 != 0) {
            throw new Base64DecodingException("decoding.divisible.four");
        }
        final int numberQuadruple = len / 4;
        if (numberQuadruple == 0) {
            return new byte[0];
        }
        byte[] decodedData = null;
        byte b1 = 0;
        byte b2 = 0;
        byte b3 = 0;
        byte b4 = 0;
        int i = 0;
        int encodedIndex = 0;
        int dataIndex = 0;
        dataIndex = (numberQuadruple - 1) * 4;
        encodedIndex = (numberQuadruple - 1) * 3;
        b1 = Base64.base64Alphabet[base64Data[dataIndex++]];
        b2 = Base64.base64Alphabet[base64Data[dataIndex++]];
        if (b1 == -1 || b2 == -1) {
            throw new Base64DecodingException("decoding.general");
        }
        final byte d3;
        b3 = Base64.base64Alphabet[d3 = base64Data[dataIndex++]];
        final byte d4;
        b4 = Base64.base64Alphabet[d4 = base64Data[dataIndex++]];
        if (b3 == -1 || b4 == -1) {
            if (isPad(d3) && isPad(d4)) {
                if ((b2 & 0xF) != 0x0) {
                    throw new Base64DecodingException("decoding.general");
                }
                decodedData = new byte[encodedIndex + 1];
                decodedData[encodedIndex] = (byte)(b1 << 2 | b2 >> 4);
            }
            else {
                if (isPad(d3) || !isPad(d4)) {
                    throw new Base64DecodingException("decoding.general");
                }
                if ((b3 & 0x3) != 0x0) {
                    throw new Base64DecodingException("decoding.general");
                }
                decodedData = new byte[encodedIndex + 2];
                decodedData[encodedIndex++] = (byte)(b1 << 2 | b2 >> 4);
                decodedData[encodedIndex] = (byte)((b2 & 0xF) << 4 | (b3 >> 2 & 0xF));
            }
        }
        else {
            decodedData = new byte[encodedIndex + 3];
            decodedData[encodedIndex++] = (byte)(b1 << 2 | b2 >> 4);
            decodedData[encodedIndex++] = (byte)((b2 & 0xF) << 4 | (b3 >> 2 & 0xF));
            decodedData[encodedIndex++] = (byte)(b3 << 6 | b4);
        }
        encodedIndex = 0;
        dataIndex = 0;
        for (i = numberQuadruple - 1; i > 0; --i) {
            b1 = Base64.base64Alphabet[base64Data[dataIndex++]];
            b2 = Base64.base64Alphabet[base64Data[dataIndex++]];
            b3 = Base64.base64Alphabet[base64Data[dataIndex++]];
            b4 = Base64.base64Alphabet[base64Data[dataIndex++]];
            if (b1 == -1 || b2 == -1 || b3 == -1 || b4 == -1) {
                throw new Base64DecodingException("decoding.general");
            }
            decodedData[encodedIndex++] = (byte)(b1 << 2 | b2 >> 4);
            decodedData[encodedIndex++] = (byte)((b2 & 0xF) << 4 | (b3 >> 2 & 0xF));
            decodedData[encodedIndex++] = (byte)(b3 << 6 | b4);
        }
        return decodedData;
    }
    
    public static final void decode(final String base64Data, final OutputStream os) throws Base64DecodingException, IOException {
        final byte[] bytes = new byte[base64Data.length()];
        final int len = getBytesInternal(base64Data, bytes);
        decode(bytes, os, len);
    }
    
    public static final void decode(final byte[] base64Data, final OutputStream os) throws Base64DecodingException, IOException {
        decode(base64Data, os, -1);
    }
    
    protected static final void decode(final byte[] base64Data, final OutputStream os, int len) throws Base64DecodingException, IOException {
        if (len == -1) {
            len = removeWhiteSpace(base64Data);
        }
        if (len % 4 != 0) {
            throw new Base64DecodingException("decoding.divisible.four");
        }
        final int numberQuadruple = len / 4;
        if (numberQuadruple == 0) {
            return;
        }
        byte b1 = 0;
        byte b2 = 0;
        byte b3 = 0;
        byte b4 = 0;
        int i = 0;
        int dataIndex = 0;
        for (i = numberQuadruple - 1; i > 0; --i) {
            b1 = Base64.base64Alphabet[base64Data[dataIndex++]];
            b2 = Base64.base64Alphabet[base64Data[dataIndex++]];
            b3 = Base64.base64Alphabet[base64Data[dataIndex++]];
            b4 = Base64.base64Alphabet[base64Data[dataIndex++]];
            if (b1 == -1 || b2 == -1 || b3 == -1 || b4 == -1) {
                throw new Base64DecodingException("decoding.general");
            }
            os.write((byte)(b1 << 2 | b2 >> 4));
            os.write((byte)((b2 & 0xF) << 4 | (b3 >> 2 & 0xF)));
            os.write((byte)(b3 << 6 | b4));
        }
        b1 = Base64.base64Alphabet[base64Data[dataIndex++]];
        b2 = Base64.base64Alphabet[base64Data[dataIndex++]];
        if (b1 == -1 || b2 == -1) {
            throw new Base64DecodingException("decoding.general");
        }
        final byte d3;
        b3 = Base64.base64Alphabet[d3 = base64Data[dataIndex++]];
        final byte d4;
        b4 = Base64.base64Alphabet[d4 = base64Data[dataIndex++]];
        if (b3 == -1 || b4 == -1) {
            if (isPad(d3) && isPad(d4)) {
                if ((b2 & 0xF) != 0x0) {
                    throw new Base64DecodingException("decoding.general");
                }
                os.write((byte)(b1 << 2 | b2 >> 4));
            }
            else {
                if (isPad(d3) || !isPad(d4)) {
                    throw new Base64DecodingException("decoding.general");
                }
                if ((b3 & 0x3) != 0x0) {
                    throw new Base64DecodingException("decoding.general");
                }
                os.write((byte)(b1 << 2 | b2 >> 4));
                os.write((byte)((b2 & 0xF) << 4 | (b3 >> 2 & 0xF)));
            }
        }
        else {
            os.write((byte)(b1 << 2 | b2 >> 4));
            os.write((byte)((b2 & 0xF) << 4 | (b3 >> 2 & 0xF)));
            os.write((byte)(b3 << 6 | b4));
        }
    }
    
    public static final void decode(final InputStream is, final OutputStream os) throws Base64DecodingException, IOException {
        byte b1 = 0;
        byte b2 = 0;
        byte b3 = 0;
        byte b4 = 0;
        int index = 0;
        final byte[] data = new byte[4];
        int read;
        while ((read = is.read()) > 0) {
            final byte readed = (byte)read;
            if (isWhiteSpace(readed)) {
                continue;
            }
            if (isPad(readed)) {
                data[index++] = readed;
                if (index == 3) {
                    data[index++] = (byte)is.read();
                    break;
                }
                break;
            }
            else {
                if ((data[index++] = readed) == -1) {
                    throw new Base64DecodingException("decoding.general");
                }
                if (index != 4) {
                    continue;
                }
                index = 0;
                b1 = Base64.base64Alphabet[data[0]];
                b2 = Base64.base64Alphabet[data[1]];
                b3 = Base64.base64Alphabet[data[2]];
                b4 = Base64.base64Alphabet[data[3]];
                os.write((byte)(b1 << 2 | b2 >> 4));
                os.write((byte)((b2 & 0xF) << 4 | (b3 >> 2 & 0xF)));
                os.write((byte)(b3 << 6 | b4));
            }
        }
        final byte d1 = data[0];
        final byte d2 = data[1];
        final byte d3 = data[2];
        final byte d4 = data[3];
        b1 = Base64.base64Alphabet[d1];
        b2 = Base64.base64Alphabet[d2];
        b3 = Base64.base64Alphabet[d3];
        b4 = Base64.base64Alphabet[d4];
        if (b3 == -1 || b4 == -1) {
            if (isPad(d3) && isPad(d4)) {
                if ((b2 & 0xF) != 0x0) {
                    throw new Base64DecodingException("decoding.general");
                }
                os.write((byte)(b1 << 2 | b2 >> 4));
            }
            else {
                if (isPad(d3) || !isPad(d4)) {
                    throw new Base64DecodingException("decoding.general");
                }
                b3 = Base64.base64Alphabet[d3];
                if ((b3 & 0x3) != 0x0) {
                    throw new Base64DecodingException("decoding.general");
                }
                os.write((byte)(b1 << 2 | b2 >> 4));
                os.write((byte)((b2 & 0xF) << 4 | (b3 >> 2 & 0xF)));
            }
        }
        else {
            os.write((byte)(b1 << 2 | b2 >> 4));
            os.write((byte)((b2 & 0xF) << 4 | (b3 >> 2 & 0xF)));
            os.write((byte)(b3 << 6 | b4));
        }
    }
    
    protected static final int removeWhiteSpace(final byte[] data) {
        if (data == null) {
            return 0;
        }
        int newSize = 0;
        for (final byte dataS : data) {
            if (!isWhiteSpace(dataS)) {
                data[newSize++] = dataS;
            }
        }
        return newSize;
    }
    
    static {
        base64Alphabet = new byte[255];
        lookUpBase64Alphabet = new char[64];
        for (int i = 0; i < 255; ++i) {
            Base64.base64Alphabet[i] = -1;
        }
        for (int i = 90; i >= 65; --i) {
            Base64.base64Alphabet[i] = (byte)(i - 65);
        }
        for (int i = 122; i >= 97; --i) {
            Base64.base64Alphabet[i] = (byte)(i - 97 + 26);
        }
        for (int i = 57; i >= 48; --i) {
            Base64.base64Alphabet[i] = (byte)(i - 48 + 52);
        }
        Base64.base64Alphabet[43] = 62;
        Base64.base64Alphabet[47] = 63;
        for (int i = 0; i <= 25; ++i) {
            Base64.lookUpBase64Alphabet[i] = (char)(65 + i);
        }
        for (int i = 26, j = 0; i <= 51; ++i, ++j) {
            Base64.lookUpBase64Alphabet[i] = (char)(97 + j);
        }
        for (int i = 52, j = 0; i <= 61; ++i, ++j) {
            Base64.lookUpBase64Alphabet[i] = (char)(48 + j);
        }
        Base64.lookUpBase64Alphabet[62] = '+';
        Base64.lookUpBase64Alphabet[63] = '/';
    }
}
