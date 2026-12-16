// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.guava;

import net.minecraft.util.com.google.common.collect.MapMaker;
import java.util.concurrent.ConcurrentMap;

class GuavaUtils_7
{
    static ConcurrentMap Vulcan_Y(final Object[] array) {
        return new MapMaker().weakValues().makeMap();
    }
}
