// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.color;

import com.twelvemonkeys.lang.SystemUtil;
import java.awt.color.ICC_Profile;

interface ICCProfileSanitizer
{
    void fixProfile(final ICC_Profile p0);
    
    boolean validationAltersProfileHeader();
    
    public static class Factory
    {
        static ICCProfileSanitizer get() {
            final String property = System.getProperty("sun.java2d.cmm");
            ICCProfileSanitizer iccProfileSanitizer;
            if ("sun.java2d.cmm.kcms.KcmsServiceProvider".equals(property) && SystemUtil.isClassAvailable("sun.java2d.cmm.kcms.CMM")) {
                iccProfileSanitizer = new KCMSSanitizerStrategy();
            }
            else if ("sun.java2d.cmm.lcms.LcmsServiceProvider".equals(property) && SystemUtil.isClassAvailable("sun.java2d.cmm.lcms.LCMS")) {
                iccProfileSanitizer = new LCMSSanitizerStrategy();
            }
            else if (SystemUtil.isClassAvailable("java.util.stream.Stream") || (SystemUtil.isClassAvailable("java.lang.invoke.CallSite") && !SystemUtil.isClassAvailable("sun.java2d.cmm.kcms.CMM"))) {
                iccProfileSanitizer = new LCMSSanitizerStrategy();
            }
            else {
                iccProfileSanitizer = new KCMSSanitizerStrategy();
            }
            if (ColorSpaces.DEBUG) {
                System.out.println("ICC ProfileCleaner instance: " + ((KCMSSanitizerStrategy)iccProfileSanitizer).getClass().getName());
            }
            return iccProfileSanitizer;
        }
    }
}
