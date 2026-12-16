// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.nms.legacy;

import io.netty.util.concurrent.DefaultThreadFactory;
import java.util.concurrent.ThreadFactory;

public class ThreadFactoryProxy
{
    public static ThreadFactory getDefaultThreadFactory(final String name) {
        return (ThreadFactory)new DefaultThreadFactory(name);
    }
}
