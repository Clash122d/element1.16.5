// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.color;

import com.twelvemonkeys.util.LRUHashMap;
import java.awt.color.ColorSpace;
import java.util.Arrays;
import com.twelvemonkeys.lang.Validate;
import java.awt.color.ICC_ColorSpace;
import java.util.Map;
import java.awt.color.ICC_Profile;
import java.lang.ref.WeakReference;

public final class ColorSpaces
{
    static final boolean DEBUG;
    public static final int CS_ADOBE_RGB_1998 = 5000;
    public static final int CS_GENERIC_CMYK = 5001;
    private static WeakReference<ICC_Profile> adobeRGB1998;
    private static WeakReference<ICC_Profile> genericCMYK;
    private static final Map<Key, ICC_ColorSpace> cache;
    
    private ColorSpaces() {
    }
    
    public static ICC_ColorSpace createColorSpace(final ICC_Profile icc_Profile) {
        Validate.notNull(icc_Profile, "profile");
        ColorProfiles.fixProfile(icc_Profile);
        final byte[] profileHeaderWithProfileId = ColorProfiles.getProfileHeaderWithProfileId(icc_Profile);
        final ICC_ColorSpace internalCS = getInternalCS(icc_Profile.getColorSpaceType(), profileHeaderWithProfileId);
        if (internalCS != null) {
            return internalCS;
        }
        return getCachedOrCreateCS(icc_Profile, profileHeaderWithProfileId);
    }
    
    static ICC_ColorSpace getInternalCS(final int n, final byte[] a) {
        if (n == 5 && Arrays.equals(a, ColorProfiles.sRGB.header)) {
            return (ICC_ColorSpace)ColorSpace.getInstance(1000);
        }
        if (n == 6 && Arrays.equals(a, ColorProfiles.GRAY.header)) {
            return (ICC_ColorSpace)ColorSpace.getInstance(1003);
        }
        if (n == 13 && Arrays.equals(a, ColorProfiles.PYCC.header)) {
            return (ICC_ColorSpace)ColorSpace.getInstance(1002);
        }
        if (n == 5 && Arrays.equals(a, ColorProfiles.LINEAR_RGB.header)) {
            return (ICC_ColorSpace)ColorSpace.getInstance(1004);
        }
        if (n == 0 && Arrays.equals(a, ColorProfiles.CIEXYZ.header)) {
            return (ICC_ColorSpace)ColorSpace.getInstance(1001);
        }
        return null;
    }
    
    private static ICC_ColorSpace getCachedOrCreateCS(final ICC_Profile profile, final byte[] array) {
        final Key key = new Key(array);
        synchronized (ColorSpaces.cache) {
            ICC_ColorSpace cachedCS = getCachedCS(key);
            if (cachedCS == null) {
                cachedCS = new ICC_ColorSpace(profile);
                validateColorSpace(cachedCS);
                ColorSpaces.cache.put(key, cachedCS);
                if (ColorProfiles.validationAltersProfileHeader()) {
                    ColorSpaces.cache.put(new Key(ColorProfiles.getProfileHeaderWithProfileId(cachedCS.getProfile())), cachedCS);
                }
            }
            return cachedCS;
        }
    }
    
    private static ICC_ColorSpace getCachedCS(final Key key) {
        synchronized (ColorSpaces.cache) {
            return ColorSpaces.cache.get(key);
        }
    }
    
    static ICC_ColorSpace getCachedCS(final byte[] array) {
        return getCachedCS(new Key(array));
    }
    
    static void validateColorSpace(final ICC_ColorSpace icc_ColorSpace) {
        icc_ColorSpace.fromRGB(new float[] { 0.999f, 0.5f, 0.001f });
        icc_ColorSpace.getProfile().getData();
    }
    
    @Deprecated
    public static boolean isCS_sRGB(final ICC_Profile icc_Profile) {
        return ColorProfiles.isCS_sRGB(icc_Profile);
    }
    
    @Deprecated
    public static boolean isCS_GRAY(final ICC_Profile icc_Profile) {
        return ColorProfiles.isCS_GRAY(icc_Profile);
    }
    
    @Deprecated
    public static ICC_Profile validateProfile(final ICC_Profile icc_Profile) {
        return ColorProfiles.validateProfile(icc_Profile);
    }
    
    public static ColorSpace getColorSpace(final int cspace) {
        switch (cspace) {
            case 5000: {
                ICC_Profile referent;
                synchronized (ColorSpaces.class) {
                    referent = ColorSpaces.adobeRGB1998.get();
                    if (referent == null) {
                        referent = ColorProfiles.readProfileFromPath(ColorProfiles.Profiles.getPath("ADOBE_RGB_1998"));
                        if (referent == null) {
                            referent = ColorProfiles.readProfileFromClasspathResource("/profiles/ClayRGB1998.icc");
                            if (referent == null) {
                                throw new IllegalStateException("Could not read AdobeRGB1998 profile");
                            }
                        }
                        if (referent.getColorSpaceType() != 5) {
                            throw new IllegalStateException("Configured AdobeRGB1998 profile is not TYPE_RGB");
                        }
                        ColorSpaces.adobeRGB1998 = new WeakReference<ICC_Profile>(referent);
                    }
                }
                return createColorSpace(referent);
            }
            case 5001: {
                ICC_Profile profileFromPath;
                synchronized (ColorSpaces.class) {
                    profileFromPath = ColorSpaces.genericCMYK.get();
                    if (profileFromPath == null) {
                        profileFromPath = ColorProfiles.readProfileFromPath(ColorProfiles.Profiles.getPath("GENERIC_CMYK"));
                        if (profileFromPath == null) {
                            if (ColorSpaces.DEBUG) {
                                System.out.println("Using fallback profile");
                            }
                            return CMYKColorSpace.getInstance();
                        }
                        if (profileFromPath.getColorSpaceType() != 9) {
                            throw new IllegalStateException("Configured Generic CMYK profile is not TYPE_CMYK");
                        }
                        ColorSpaces.genericCMYK = new WeakReference<ICC_Profile>(profileFromPath);
                    }
                }
                return createColorSpace(profileFromPath);
            }
            default: {
                return ColorSpace.getInstance(cspace);
            }
        }
    }
    
    static {
        DEBUG = "true".equalsIgnoreCase(System.getProperty("com.twelvemonkeys.imageio.color.debug"));
        ColorSpaces.adobeRGB1998 = new WeakReference<ICC_Profile>(null);
        ColorSpaces.genericCMYK = new WeakReference<ICC_Profile>(null);
        cache = new LRUHashMap<Key, ICC_ColorSpace>(16);
        ProfileDeferralActivator.activateProfiles();
    }
    
    private static final class Key
    {
        private final byte[] data;
        
        Key(final byte[] data) {
            this.data = data;
        }
        
        @Override
        public boolean equals(final Object o) {
            return o instanceof Key && Arrays.equals(this.data, ((Key)o).data);
        }
        
        @Override
        public int hashCode() {
            return Arrays.hashCode(this.data);
        }
        
        @Override
        public String toString() {
            return this.getClass().getSimpleName() + "@" + Integer.toHexString(this.hashCode());
        }
    }
}
