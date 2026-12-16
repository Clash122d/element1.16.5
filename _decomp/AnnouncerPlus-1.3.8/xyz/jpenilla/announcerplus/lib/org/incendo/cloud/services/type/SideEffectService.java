// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services.type;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services.State;

@FunctionalInterface
public interface SideEffectService<Context> extends Service<Context, State>
{
    State handle(final Context context) throws Exception;
}
