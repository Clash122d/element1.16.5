// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.java2d.color.profile;

import org.apache.xmlgraphics.java2d.color.RenderingIntent;
import org.apache.xmlgraphics.java2d.color.NamedColorSpace;

public class NamedColorProfile
{
    private String profileName;
    private String copyright;
    private NamedColorSpace[] namedColors;
    private RenderingIntent renderingIntent;
    
    public NamedColorProfile(final String profileName, final String copyright, final NamedColorSpace[] namedColors, final RenderingIntent intent) {
        this.renderingIntent = RenderingIntent.PERCEPTUAL;
        this.profileName = profileName;
        this.copyright = copyright;
        this.namedColors = namedColors;
        this.renderingIntent = intent;
    }
    
    public RenderingIntent getRenderingIntent() {
        return this.renderingIntent;
    }
    
    public NamedColorSpace[] getNamedColors() {
        final NamedColorSpace[] copy = new NamedColorSpace[this.namedColors.length];
        System.arraycopy(this.namedColors, 0, copy, 0, this.namedColors.length);
        return copy;
    }
    
    public NamedColorSpace getNamedColor(final String name) {
        if (this.namedColors != null) {
            for (final NamedColorSpace namedColor : this.namedColors) {
                if (namedColor.getColorName().equals(name)) {
                    return namedColor;
                }
            }
        }
        return null;
    }
    
    public String getProfileName() {
        return this.profileName;
    }
    
    public String getCopyright() {
        return this.copyright;
    }
    
    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("Named color profile: ");
        sb.append(this.getProfileName());
        sb.append(", ").append(this.namedColors.length).append(" colors");
        return sb.toString();
    }
}
