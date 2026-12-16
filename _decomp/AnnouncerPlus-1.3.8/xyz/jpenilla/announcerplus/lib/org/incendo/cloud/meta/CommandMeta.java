// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.meta;

import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.key.CloudKeyContainer;

@API(status = API.Status.STABLE)
public abstract class CommandMeta implements CloudKeyContainer
{
    public static CommandMetaBuilder builder() {
        return new CommandMetaBuilder();
    }
    
    @API(status = API.Status.STABLE)
    public static CommandMeta empty() {
        return builder().build();
    }
    
    @Override
    public final String toString() {
        return "";
    }
}
