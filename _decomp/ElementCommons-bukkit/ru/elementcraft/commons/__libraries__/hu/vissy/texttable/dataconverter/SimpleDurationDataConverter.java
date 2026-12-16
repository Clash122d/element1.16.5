// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.hu.vissy.texttable.dataconverter;

import java.time.Duration;

public class SimpleDurationDataConverter implements DataConverter<Duration>
{
    @Override
    public String convert(final Duration data) {
        if (data == null) {
            return null;
        }
        final long s = data.getSeconds();
        return String.format("%d:%02d:%02d", s / 3600L, (int)(s % 3600L / 60L), (int)(s % 60L));
    }
}
