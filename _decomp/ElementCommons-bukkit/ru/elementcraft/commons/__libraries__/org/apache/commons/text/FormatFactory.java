// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text;

import java.text.Format;
import java.util.Locale;

@FunctionalInterface
public interface FormatFactory
{
    Format getFormat(final String p0, final String p1, final Locale p2);
}
