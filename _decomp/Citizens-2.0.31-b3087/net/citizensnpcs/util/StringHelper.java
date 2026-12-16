// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.util;

public class StringHelper
{
    public static String wrap(final Object string) {
        return "<yellow>" + string.toString() + "</yellow>";
    }
    
    public static String wrap(final Object string, final String colour) {
        return "[[" + string.toString() + colour;
    }
    
    public static String wrapHeader(final Object string) {
        return "<yellow>=====[ </yellow>" + string.toString() + "<yellow> ]=====";
    }
}
