// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.cos;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.Arrays;
import org.apache.pdfbox.util.Hex;
import java.io.IOException;
import java.io.ByteArrayOutputStream;
import org.apache.pdfbox.util.Charsets;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public final class COSString extends COSBase
{
    private static final Log LOG;
    private byte[] bytes;
    private boolean forceHexForm;
    public static final boolean FORCE_PARSING;
    
    public COSString(final byte[] bytes) {
        this.setValue(bytes);
    }
    
    public COSString(final String text) {
        boolean isOnlyPDFDocEncoding = true;
        for (final char c : text.toCharArray()) {
            if (!PDFDocEncoding.containsChar(c)) {
                isOnlyPDFDocEncoding = false;
                break;
            }
        }
        if (isOnlyPDFDocEncoding) {
            this.bytes = PDFDocEncoding.getBytes(text);
        }
        else {
            final byte[] data = text.getBytes(Charsets.UTF_16BE);
            (this.bytes = new byte[data.length + 2])[0] = -2;
            this.bytes[1] = -1;
            System.arraycopy(data, 0, this.bytes, 2, data.length);
        }
    }
    
    public static COSString parseHex(final String hex) throws IOException {
        final ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        final StringBuilder hexBuffer = new StringBuilder(hex.trim());
        if (hexBuffer.length() % 2 != 0) {
            hexBuffer.append('0');
        }
        for (int length = hexBuffer.length(), i = 0; i < length; i += 2) {
            try {
                bytes.write(Integer.parseInt(hexBuffer.substring(), 16));
            }
            catch (final NumberFormatException e) {
                if (!COSString.FORCE_PARSING) {
                    throw new IOException("Invalid hex string: " + hex, e);
                }
                COSString.LOG.warn("Encountered a malformed hex string");
                bytes.write(63);
            }
        }
        return new COSString(bytes.toByteArray());
    }
    
    public void setValue(final byte[] value) {
        this.bytes = value.clone();
    }
    
    public void setForceHexForm(final boolean value) {
        this.forceHexForm = value;
    }
    
    public boolean getForceHexForm() {
        return this.forceHexForm;
    }
    
    public String getString() {
        if (this.bytes.length >= 2) {
            if ((this.bytes[0] & 0xFF) == 0xFE && (this.bytes[1] & 0xFF) == 0xFF) {
                return new String(this.bytes, 2, this.bytes.length - 2, Charsets.UTF_16BE);
            }
            if ((this.bytes[0] & 0xFF) == 0xFF && (this.bytes[1] & 0xFF) == 0xFE) {
                return new String(this.bytes, 2, this.bytes.length - 2, Charsets.UTF_16LE);
            }
        }
        return PDFDocEncoding.toString(this.bytes);
    }
    
    public String getASCII() {
        return new String(this.bytes, Charsets.US_ASCII);
    }
    
    public byte[] getBytes() {
        return this.bytes;
    }
    
    public String toHexString() {
        return Hex.getString(this.bytes);
    }
    
    @Override
    public Object accept(final ICOSVisitor visitor) throws IOException {
        return visitor.visitFromString(this);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj instanceof COSString) {
            final COSString strObj = (COSString)obj;
            return this.getString().equals(strObj.getString()) && this.forceHexForm == strObj.forceHexForm;
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        final int result = Arrays.hashCode(this.bytes);
        return result + (this.forceHexForm ? 17 : 0);
    }
    
    @Override
    public String toString() {
        return "COSString{" + this.getString() + "}";
    }
    
    static {
        LOG = LogFactory.getLog(COSString.class);
        FORCE_PARSING = Boolean.getBoolean("org.apache.pdfbox.forceParsing");
    }
}
