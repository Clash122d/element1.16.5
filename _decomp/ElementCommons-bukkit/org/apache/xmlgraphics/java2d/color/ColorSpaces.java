// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.java2d.color;

import java.awt.color.ColorSpace;

public final class ColorSpaces
{
    private static DeviceCMYKColorSpace deviceCMYK;
    private static CIELabColorSpace cieLabD50;
    private static CIELabColorSpace cieLabD65;
    private static final ColorSpaceOrigin UNKNOWN_ORIGIN;
    
    private ColorSpaces() {
    }
    
    public static synchronized DeviceCMYKColorSpace getDeviceCMYKColorSpace() {
        if (ColorSpaces.deviceCMYK == null) {
            ColorSpaces.deviceCMYK = new DeviceCMYKColorSpace();
        }
        return ColorSpaces.deviceCMYK;
    }
    
    public static boolean isDeviceColorSpace(final ColorSpace cs) {
        return cs instanceof AbstractDeviceSpecificColorSpace;
    }
    
    public static synchronized CIELabColorSpace getCIELabColorSpaceD50() {
        if (ColorSpaces.cieLabD50 == null) {
            ColorSpaces.cieLabD50 = new CIELabColorSpace(CIELabColorSpace.getD50WhitePoint());
        }
        return ColorSpaces.cieLabD50;
    }
    
    public static synchronized CIELabColorSpace getCIELabColorSpaceD65() {
        if (ColorSpaces.cieLabD65 == null) {
            ColorSpaces.cieLabD65 = new CIELabColorSpace(CIELabColorSpace.getD65WhitePoint());
        }
        return ColorSpaces.cieLabD65;
    }
    
    public static ColorSpaceOrigin getColorSpaceOrigin(final ColorSpace cs) {
        if (cs instanceof ColorSpaceOrigin) {
            return (ColorSpaceOrigin)cs;
        }
        return ColorSpaces.UNKNOWN_ORIGIN;
    }
    
    static {
        UNKNOWN_ORIGIN = new ColorSpaceOrigin() {
            @Override
            public String getProfileURI() {
                return null;
            }
            
            @Override
            public String getProfileName() {
                return null;
            }
        };
    }
}
