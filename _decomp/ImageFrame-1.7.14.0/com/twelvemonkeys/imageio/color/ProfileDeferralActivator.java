// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.color;

import javax.imageio.stream.ImageInputStream;
import java.io.File;
import java.util.Locale;
import javax.imageio.spi.IIOServiceProvider;
import com.twelvemonkeys.imageio.util.IIOUtil;
import javax.imageio.spi.ServiceRegistry;
import javax.imageio.spi.ImageInputStreamSpi;

final class ProfileDeferralActivator
{
    private static void activateProfilesInternal() {
        try {
            Class.forName("java.awt.image.ColorConvertOp");
        }
        catch (final Throwable t) {
            System.err.println("ProfileDeferralMgr.activateProfiles() failed. ICC Color Profiles may not work properly, see stack trace below.");
            System.err.println("For more information, see https://bugs.openjdk.java.net/browse/JDK-6986863");
            System.err.println("Please upgrade to Java 17 or later where this bug is fixed, or ask your JRE provider to backport the fix.");
            System.err.println();
            System.err.println("If you can't update to Java 17, a possible workaround is to add");
            System.err.println("\tClass.forName(\"java.awt.image.ColorConvertOp\");");
            System.err.println("*early* in your application startup code, to force profile activation before profiles are accessed.");
            System.err.println();
            t.printStackTrace();
        }
    }
    
    static void activateProfiles() {
    }
    
    static {
        activateProfilesInternal();
    }
    
    public static final class Spi extends ImageInputStreamSpi
    {
        @Override
        public void onRegistration(final ServiceRegistry serviceRegistry, final Class<?> clazz) {
            ProfileDeferralActivator.activateProfiles();
            IIOUtil.deregisterProvider(serviceRegistry, this, clazz);
        }
        
        @Override
        public String getDescription(final Locale locale) {
            return this.getClass().getName();
        }
        
        @Override
        public ImageInputStream createInputStreamInstance(final Object o, final boolean b, final File file) {
            throw new UnsupportedOperationException();
        }
    }
}
