// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.engine;

import ru.elementcraft.commons.__libraries__.h2.api.JavaObjectSerializer;
import ru.elementcraft.commons.__libraries__.h2.util.TimeZoneProvider;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimestampTimeZone;

public interface CastDataProvider
{
    ValueTimestampTimeZone currentTimestamp();
    
    TimeZoneProvider currentTimeZone();
    
    Mode getMode();
    
    JavaObjectSerializer getJavaObjectSerializer();
    
    boolean zeroBasedEnums();
}
