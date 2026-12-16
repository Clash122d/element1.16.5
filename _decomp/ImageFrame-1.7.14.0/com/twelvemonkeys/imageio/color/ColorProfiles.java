// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.color;

import java.util.Map;
import com.twelvemonkeys.lang.SystemUtil;
import com.twelvemonkeys.lang.Platform;
import java.util.Properties;
import com.twelvemonkeys.io.FileUtil;
import java.io.EOFException;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.awt.color.ICC_ColorSpace;
import com.twelvemonkeys.lang.Validate;
import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;
import java.util.Arrays;
import java.awt.color.ICC_Profile;

public final class ColorProfiles
{
    private static final ICCProfileSanitizer profileCleaner;
    static final int ICC_PROFILE_MAGIC = 1633907568;
    static final int ICC_PROFILE_HEADER_SIZE = 128;
    
    private ColorProfiles() {
    }
    
    static byte[] getProfileHeaderWithProfileId(final ICC_Profile icc_Profile) {
        return getProfileHeaderWithProfileId(icc_Profile.getData());
    }
    
    static byte[] getProfileHeaderWithProfileId(final byte[] original) {
        final byte[] copy = Arrays.copyOf(original, 128);
        Arrays.fill(copy, 4, 8, (byte)0);
        Arrays.fill(copy, 40, 44, (byte)0);
        Arrays.fill(copy, 64, 68, (byte)0);
        Arrays.fill(copy, 80, 84, (byte)0);
        Arrays.fill(copy, 84, 100, (byte)0);
        final byte[] computeMD5 = computeMD5(copy, original);
        System.arraycopy(computeMD5, 0, copy, 84, computeMD5.length);
        return copy;
    }
    
    private static byte[] computeMD5(final byte[] input, final byte[] input2) {
        try {
            final MessageDigest instance = MessageDigest.getInstance("MD5");
            instance.update(input, 0, 128);
            instance.update(input2, 128, input2.length - 128);
            return instance.digest();
        }
        catch (final NoSuchAlgorithmException ex) {
            throw new IllegalStateException("Missing MD5 MessageDigest");
        }
    }
    
    public static boolean isCS_sRGB(final ICC_Profile icc_Profile) {
        Validate.notNull(icc_Profile, "profile");
        return icc_Profile.getColorSpaceType() == 5 && Arrays.equals(getProfileHeaderWithProfileId(icc_Profile), sRGB.header);
    }
    
    public static boolean isCS_GRAY(final ICC_Profile icc_Profile) {
        Validate.notNull(icc_Profile, "profile");
        return icc_Profile.getColorSpaceType() == 6 && Arrays.equals(getProfileHeaderWithProfileId(icc_Profile), GRAY.header);
    }
    
    static boolean isOffendingColorProfile(final ICC_Profile icc_Profile) {
        Validate.notNull(icc_Profile, "profile");
        final byte[] data = icc_Profile.getData(1751474532);
        return data[64] != 0 || data[65] != 0 || data[66] != 0 || data[67] > 3;
    }
    
    public static ICC_Profile validateProfile(final ICC_Profile profile) {
        ColorProfiles.profileCleaner.fixProfile(profile);
        ColorSpaces.validateColorSpace(new ICC_ColorSpace(profile));
        return profile;
    }
    
    public static ICC_Profile readProfileRaw(final InputStream s) throws IOException {
        Validate.notNull(s, "input");
        return ICC_Profile.getInstance(s);
    }
    
    public static ICC_Profile readProfile(final InputStream in) throws IOException {
        Validate.notNull(in, "input");
        final DataInputStream dataInputStream = new DataInputStream(in);
        final byte[] array = new byte[128];
        try {
            dataInputStream.readFully(array);
            final int validateHeaderAndGetSize = validateHeaderAndGetSize(array);
            final byte[] copy = Arrays.copyOf(array, validateHeaderAndGetSize);
            dataInputStream.readFully(copy, array.length, validateHeaderAndGetSize - array.length);
            return createProfile(copy);
        }
        catch (final EOFException cause) {
            throw new IllegalArgumentException("Truncated ICC Profile data", cause);
        }
    }
    
    public static ICC_Profile createProfileRaw(final byte[] array) {
        return ICC_Profile.getInstance(limit(array, validateHeaderAndGetSize(array)));
    }
    
    public static ICC_Profile createProfile(final byte[] array) {
        final int validateAndGetSize = validateAndGetSize(array);
        final byte[] profileHeaderWithProfileId = getProfileHeaderWithProfileId(array);
        final ICC_Profile internalProfile = getInternalProfile(profileHeaderWithProfileId);
        if (internalProfile != null) {
            return internalProfile;
        }
        final ICC_ColorSpace cachedCS = ColorSpaces.getCachedCS(profileHeaderWithProfileId);
        if (cachedCS != null) {
            return cachedCS.getProfile();
        }
        return ColorSpaces.createColorSpace(ICC_Profile.getInstance(limit(array, validateAndGetSize))).getProfile();
    }
    
    private static byte[] limit(final byte[] original, final int newLength) {
        return (original.length == newLength) ? original : Arrays.copyOf(original, newLength);
    }
    
    private static int validateAndGetSize(final byte[] array) {
        final int validateHeaderAndGetSize = validateHeaderAndGetSize(array);
        if (validateHeaderAndGetSize < 0 || validateHeaderAndGetSize > array.length) {
            throw new IllegalArgumentException("Truncated ICC profile data, length < " + validateHeaderAndGetSize + ": " + array.length);
        }
        return validateHeaderAndGetSize;
    }
    
    private static int validateHeaderAndGetSize(final byte[] array) {
        Validate.notNull(array, "input");
        if (array.length < 128) {
            throw new IllegalArgumentException("Truncated ICC profile data, length < 128: " + array.length);
        }
        final int intBigEndian = intBigEndian(array, 0);
        if (intBigEndian(array, 36) != 1633907568) {
            throw new IllegalArgumentException("Not an ICC profile, missing file signature");
        }
        return intBigEndian;
    }
    
    private static ICC_Profile getInternalProfile(final byte[] a) {
        final int csType = getCsType(a);
        if (csType == 5 && Arrays.equals(a, sRGB.header)) {
            return ICC_Profile.getInstance(1000);
        }
        if (csType == 6 && Arrays.equals(a, GRAY.header)) {
            return ICC_Profile.getInstance(1003);
        }
        if (csType == 13 && Arrays.equals(a, PYCC.header)) {
            return ICC_Profile.getInstance(1002);
        }
        if (csType == 5 && Arrays.equals(a, LINEAR_RGB.header)) {
            return ICC_Profile.getInstance(1004);
        }
        if (csType == 0 && Arrays.equals(a, CIEXYZ.header)) {
            return ICC_Profile.getInstance(1001);
        }
        return null;
    }
    
    private static int intBigEndian(final byte[] array, final int n) {
        return (array[n] & 0xFF) << 24 | (array[n + 1] & 0xFF) << 16 | (array[n + 2] & 0xFF) << 8 | (array[n + 3] & 0xFF);
    }
    
    private static int getCsType(final byte[] array) {
        final int intBigEndian = intBigEndian(array, 16);
        switch (intBigEndian) {
            case 1482250784: {
                return 0;
            }
            case 1281450528: {
                return 1;
            }
            case 1282766368: {
                return 2;
            }
            case 1497588338: {
                return 3;
            }
            case 1501067552: {
                return 4;
            }
            case 1380401696: {
                return 5;
            }
            case 1196573017: {
                return 6;
            }
            case 1213421088: {
                return 7;
            }
            case 1212961568: {
                return 8;
            }
            case 1129142603: {
                return 9;
            }
            case 1129142560: {
                return 11;
            }
            case 843271250: {
                return 12;
            }
            case 860048466: {
                return 13;
            }
            case 876825682: {
                return 14;
            }
            case 893602898: {
                return 15;
            }
            case 910380114: {
                return 16;
            }
            case 927157330: {
                return 17;
            }
            case 943934546: {
                return 18;
            }
            case 960711762: {
                return 19;
            }
            case 1094929490: {
                return 20;
            }
            case 1111706706: {
                return 21;
            }
            case 1128483922: {
                return 22;
            }
            case 1145261138: {
                return 23;
            }
            case 1162038354: {
                return 24;
            }
            case 1178815570: {
                return 25;
            }
            default: {
                throw new IllegalArgumentException("Invalid ICC color space signature: " + intBigEndian);
            }
        }
    }
    
    static ICC_Profile readProfileFromClasspathResource(final String s) {
        final InputStream resourceAsStream = ColorSpaces.class.getResourceAsStream(s);
        if (resourceAsStream != null) {
            if (ColorSpaces.DEBUG) {
                System.out.println("Loading profile from classpath resource: " + s);
            }
            try {
                return ICC_Profile.getInstance(resourceAsStream);
            }
            catch (final IOException ex) {
                if (ColorSpaces.DEBUG) {
                    ex.printStackTrace();
                }
            }
            finally {
                FileUtil.close(resourceAsStream);
            }
        }
        return null;
    }
    
    static ICC_Profile readProfileFromPath(final String s) {
        if (s != null) {
            if (ColorSpaces.DEBUG) {
                System.out.println("Loading profile from: " + s);
            }
            try {
                return ICC_Profile.getInstance(s);
            }
            catch (final SecurityException | IOException ex) {
                if (ColorSpaces.DEBUG) {
                    ((Throwable)ex).printStackTrace();
                }
            }
        }
        return null;
    }
    
    static void fixProfile(final ICC_Profile icc_Profile) {
        ColorProfiles.profileCleaner.fixProfile(icc_Profile);
    }
    
    static boolean validationAltersProfileHeader() {
        return ColorProfiles.profileCleaner.validationAltersProfileHeader();
    }
    
    static {
        profileCleaner = ICCProfileSanitizer.Factory.get();
        ProfileDeferralActivator.activateProfiles();
    }
    
    static class sRGB
    {
        static final byte[] header;
        
        static {
            header = ColorProfiles.getProfileHeaderWithProfileId(ICC_Profile.getInstance(1000));
        }
    }
    
    static class CIEXYZ
    {
        static final byte[] header;
        
        static {
            header = ColorProfiles.getProfileHeaderWithProfileId(ICC_Profile.getInstance(1001));
        }
    }
    
    static class PYCC
    {
        static final byte[] header;
        
        static {
            header = ColorProfiles.getProfileHeaderWithProfileId(ICC_Profile.getInstance(1002));
        }
    }
    
    static class GRAY
    {
        static final byte[] header;
        
        static {
            header = ColorProfiles.getProfileHeaderWithProfileId(ICC_Profile.getInstance(1003));
        }
    }
    
    static class LINEAR_RGB
    {
        static final byte[] header;
        
        static {
            header = ColorProfiles.getProfileHeaderWithProfileId(ICC_Profile.getInstance(1004));
        }
    }
    
    static class Profiles
    {
        private static final Properties PROFILES;
        
        private static Properties loadProfiles() {
            Properties loadProperties;
            try {
                loadProperties = SystemUtil.loadProperties(ColorSpaces.class, "com/twelvemonkeys/imageio/color/icc_profiles_" + Platform.os().id());
            }
            catch (final SecurityException | IOException ex) {
                System.err.printf("Warning: Could not load system default ICC profile locations from %s, will use bundled fallback profiles.\n", ((Throwable)ex).getMessage());
                if (ColorSpaces.DEBUG) {
                    ((Exception)ex).printStackTrace();
                }
                loadProperties = null;
            }
            final Properties obj = new Properties(loadProperties);
            try {
                obj.putAll(SystemUtil.loadProperties(ColorSpaces.class, "com/twelvemonkeys/imageio/color/icc_profiles"));
            }
            catch (final SecurityException | IOException ex2) {}
            if (ColorSpaces.DEBUG) {
                System.out.println("User ICC profiles: " + obj);
                System.out.println("System ICC profiles : " + loadProperties);
            }
            return obj;
        }
        
        static String getPath(final String key) {
            return Profiles.PROFILES.getProperty(key);
        }
        
        static {
            PROFILES = loadProfiles();
        }
    }
}
