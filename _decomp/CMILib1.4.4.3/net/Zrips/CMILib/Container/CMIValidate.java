// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Container;

public class CMIValidate
{
    public static int validate(final Integer value, final int defaultValue) {
        return (value == null) ? defaultValue : value;
    }
}
