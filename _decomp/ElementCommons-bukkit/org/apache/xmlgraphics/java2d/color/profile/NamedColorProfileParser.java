// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.java2d.color.profile;

import org.apache.xmlgraphics.java2d.color.CIELabColorSpace;
import java.io.DataInput;
import org.apache.xmlgraphics.java2d.color.ColorSpaces;
import java.io.InputStream;
import java.io.DataInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import org.apache.xmlgraphics.java2d.color.NamedColorSpace;
import org.apache.xmlgraphics.java2d.color.RenderingIntent;
import java.awt.color.ICC_Profile;

public class NamedColorProfileParser
{
    private static final int MLUC = 1835824483;
    private static final int NCL2 = 1852009522;
    
    public static boolean isNamedColorProfile(final ICC_Profile profile) {
        return profile.getProfileClass() == 6;
    }
    
    public NamedColorProfile parseProfile(final ICC_Profile profile, final String profileName, final String profileURI) throws IOException {
        if (!isNamedColorProfile(profile)) {
            throw new IllegalArgumentException("Given profile is not a named color profile (NCP)");
        }
        final String profileDescription = this.getProfileDescription(profile);
        final String copyright = this.getCopyright(profile);
        final RenderingIntent intent = this.getRenderingIntent(profile);
        final NamedColorSpace[] ncs = this.readNamedColors(profile, profileName, profileURI);
        return new NamedColorProfile(profileDescription, copyright, ncs, intent);
    }
    
    public NamedColorProfile parseProfile(final ICC_Profile profile) throws IOException {
        return this.parseProfile(profile, null, null);
    }
    
    private String getProfileDescription(final ICC_Profile profile) throws IOException {
        final byte[] tag = profile.getData(1684370275);
        return this.readSimpleString(tag);
    }
    
    private String getCopyright(final ICC_Profile profile) throws IOException {
        final byte[] tag = profile.getData(1668313716);
        return this.readSimpleString(tag);
    }
    
    private RenderingIntent getRenderingIntent(final ICC_Profile profile) throws IOException {
        final byte[] hdr = profile.getData(1751474532);
        final int value = hdr[64];
        return RenderingIntent.fromICCValue(value);
    }
    
    private NamedColorSpace[] readNamedColors(final ICC_Profile profile, final String profileName, final String profileURI) throws IOException {
        final byte[] tag = profile.getData(1852009522);
        final DataInput din = new DataInputStream(new ByteArrayInputStream(tag));
        final int sig = din.readInt();
        if (sig != 1852009522) {
            throw new UnsupportedOperationException("Unsupported structure type: " + this.toSignatureString(sig) + ". Expected " + this.toSignatureString(1852009522));
        }
        din.skipBytes(8);
        final int numColors = din.readInt();
        final NamedColorSpace[] result = new NamedColorSpace[numColors];
        final int numDeviceCoord = din.readInt();
        final String prefix = this.readAscii(din, 32);
        final String suffix = this.readAscii(din, 32);
        for (int i = 0; i < numColors; ++i) {
            final String name = prefix + this.readAscii(din, 32) + suffix;
            final int[] pcs = this.readUInt16Array(din, 3);
            final float[] colorvalue = new float[3];
            for (int j = 0; j < pcs.length; ++j) {
                colorvalue[j] = pcs[j] / 32768.0f;
            }
            this.readUInt16Array(din, numDeviceCoord);
            switch (profile.getPCSType()) {
                case 0: {
                    result[i] = new NamedColorSpace(name, colorvalue, profileName, profileURI);
                    break;
                }
                case 1: {
                    final CIELabColorSpace labCS = ColorSpaces.getCIELabColorSpaceD50();
                    result[i] = new NamedColorSpace(name, labCS.toColor(colorvalue, 1.0f), profileName, profileURI);
                    break;
                }
                default: {
                    throw new UnsupportedOperationException("PCS type is not supported: " + profile.getPCSType());
                }
            }
        }
        return result;
    }
    
    private int[] readUInt16Array(final DataInput din, final int count) throws IOException {
        if (count == 0) {
            return new int[0];
        }
        final int[] result = new int[count];
        for (int i = 0; i < count; ++i) {
            final int v = din.readUnsignedShort();
            result[i] = v;
        }
        return result;
    }
    
    private String readAscii(final DataInput in, final int maxLength) throws IOException {
        final byte[] data = new byte[maxLength];
        in.readFully(data);
        String result = new String(data, "US-ASCII");
        final int idx = result.indexOf(0);
        if (idx >= 0) {
            result = result.substring(0, idx);
        }
        return result;
    }
    
    private String readSimpleString(final byte[] tag) throws IOException {
        final DataInput din = new DataInputStream(new ByteArrayInputStream(tag));
        final int sig = din.readInt();
        if (sig == 1835824483) {
            return this.readMLUC(din);
        }
        return null;
    }
    
    private String readMLUC(final DataInput din) throws IOException {
        din.skipBytes(16);
        final int firstLength = din.readInt();
        final int firstOffset = din.readInt();
        final int offset = 28;
        din.skipBytes(firstOffset - offset);
        final byte[] utf16 = new byte[firstLength];
        din.readFully(utf16);
        return new String(utf16, "UTF-16BE");
    }
    
    private String toSignatureString(final int sig) {
        final StringBuffer sb = new StringBuffer();
        sb.append((char)(sig >> 24 & 0xFF));
        sb.append((char)(sig >> 16 & 0xFF));
        sb.append((char)(sig >> 8 & 0xFF));
        sb.append((char)(sig & 0xFF));
        return sb.toString();
    }
}
