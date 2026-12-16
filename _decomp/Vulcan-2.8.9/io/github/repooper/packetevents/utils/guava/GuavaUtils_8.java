// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.guava;

import com.google.common.collect.MapMaker;
import java.util.concurrent.ConcurrentMap;

class GuavaUtils_8
{
    static ConcurrentMap Vulcan_n(final Object[] array) {
        return new MapMaker().weakValues().makeMap();
    }
}
