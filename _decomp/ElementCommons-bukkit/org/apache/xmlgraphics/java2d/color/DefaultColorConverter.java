// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.java2d.color;

import java.awt.Color;

public final class DefaultColorConverter implements ColorConverter
{
    private static final DefaultColorConverter SINGLETON;
    
    private DefaultColorConverter() {
    }
    
    public static DefaultColorConverter getInstance() {
        return DefaultColorConverter.SINGLETON;
    }
    
    @Override
    public Color convert(final Color color) {
        return color;
    }
    
    static {
        SINGLETON = new DefaultColorConverter();
    }
}
