// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.l10n;

import java.util.Set;

public interface LocalizationRepository
{
    String getEntry(final String p0, final String p1);
    
    Set<String> getAvailableLocales();
}
