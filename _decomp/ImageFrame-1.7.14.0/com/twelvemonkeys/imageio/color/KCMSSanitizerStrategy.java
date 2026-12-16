// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.color;

import com.twelvemonkeys.lang.Validate;
import java.awt.color.ICC_Profile;

final class KCMSSanitizerStrategy implements ICCProfileSanitizer
{
    private static final int CORBIS_RGB_ALTERNATE_XYZ = 396690872;
    
    @Override
    public void fixProfile(final ICC_Profile icc_Profile) {
        Validate.notNull(icc_Profile, "profile");
        final byte[] data = icc_Profile.getData(1751474532);
        if (intFromBigEndian(data, 64) != 0) {
            intToBigEndian(0, data, 64);
            icc_Profile.setData(1751474532, data);
        }
        if (fixProfileXYZTag(icc_Profile, 2004119668)) {
            fixProfileXYZTag(icc_Profile, 1918392666);
            fixProfileXYZTag(icc_Profile, 1733843290);
            fixProfileXYZTag(icc_Profile, 1649957210);
        }
    }
    
    @Override
    public boolean validationAltersProfileHeader() {
        return false;
    }
    
    private static boolean fixProfileXYZTag(final ICC_Profile icc_Profile, final int n) {
        final byte[] data = icc_Profile.getData(n);
        if (data != null && intFromBigEndian(data, 0) == 396690872) {
            intToBigEndian(1482250784, data, 0);
            icc_Profile.setData(n, data);
            return true;
        }
        return false;
    }
    
    private static int intFromBigEndian(final byte[] array, final int n) {
        return (array[n] & 0xFF) << 24 | (array[n + 1] & 0xFF) << 16 | (array[n + 2] & 0xFF) << 8 | (array[n + 3] & 0xFF);
    }
    
    private static void intToBigEndian(final int n, final byte[] array, final int n2) {
        array[n2] = (byte)(n >> 24);
        array[n2 + 1] = (byte)(n >> 16);
        array[n2 + 2] = (byte)(n >> 8);
        array[n2 + 3] = (byte)n;
    }
}
