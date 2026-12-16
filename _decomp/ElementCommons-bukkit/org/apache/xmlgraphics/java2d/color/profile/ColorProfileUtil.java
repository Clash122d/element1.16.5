// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.java2d.color.profile;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.awt.color.ICC_ProfileRGB;
import java.io.UnsupportedEncodingException;
import java.awt.color.ICC_Profile;

public final class ColorProfileUtil
{
    private ColorProfileUtil() {
    }
    
    public static String getICCProfileDescription(final ICC_Profile profile) {
        final byte[] data = profile.getData(1684370275);
        if (data == null) {
            return null;
        }
        int length = data[8] << 24 | data[9] << 16 | data[10] << 8 | data[11];
        --length;
        try {
            return new String(data, 12, length, "US-ASCII");
        }
        catch (final UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Incompatible VM");
        }
    }
    
    public static boolean isDefaultsRGB(final ICC_Profile profile) {
        if (!(profile instanceof ICC_ProfileRGB)) {
            return false;
        }
        final ICC_Profile sRGBProfile = ICC_Profile.getInstance(1000);
        return profile.getProfileClass() == sRGBProfile.getProfileClass() && profile.getMajorVersion() == sRGBProfile.getMajorVersion() && profile.getMinorVersion() == sRGBProfile.getMinorVersion() && Arrays.equals(profile.getData(), sRGBProfile.getData());
    }
    
    public static ICC_Profile getICC_Profile(final byte[] data) {
        synchronized (ICC_Profile.class) {
            return ICC_Profile.getInstance(data);
        }
    }
    
    public static ICC_Profile getICC_Profile(final int colorSpace) {
        synchronized (ICC_Profile.class) {
            return ICC_Profile.getInstance(colorSpace);
        }
    }
    
    public static ICC_Profile getICC_Profile(final InputStream in) throws IOException {
        synchronized (ICC_Profile.class) {
            return ICC_Profile.getInstance(in);
        }
    }
    
    public static ICC_Profile getICC_Profile(final String fileName) throws IOException {
        synchronized (ICC_Profile.class) {
            return ICC_Profile.getInstance(fileName);
        }
    }
}
