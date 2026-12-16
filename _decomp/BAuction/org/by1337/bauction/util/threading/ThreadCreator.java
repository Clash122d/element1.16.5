// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.util.threading;

import java.util.concurrent.ThreadFactory;
import ru.elementcraft.commons.__libraries__.com.google.common.util.concurrent.ThreadFactoryBuilder;

public class ThreadCreator
{
    public static ThreadFactoryBuilder createBuilder() {
        return new ThreadFactoryBuilder();
    }
    
    public static ThreadFactory createWithName(final String nameFormat) {
        return createBuilder().setNameFormat(nameFormat).build();
    }
    
    public static Thread createThreadWithName(final String nameFormat, final Runnable runnable) {
        return createWithName(nameFormat).newThread(runnable);
    }
}
