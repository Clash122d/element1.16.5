// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.paper.suggestion;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.CraftBukkitReflection;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.paper.LegacyPaperCommandManager;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL, since = "2.0.0")
public interface SuggestionListenerFactory<C>
{
    default <C> SuggestionListenerFactory<C> create(final LegacyPaperCommandManager<C> commandManager) {
        return new SuggestionListenerFactoryImpl<C>((LegacyPaperCommandManager)commandManager);
    }
    
    SuggestionListener<C> createListener();
    
    public static final class SuggestionListenerFactoryImpl<C> implements SuggestionListenerFactory<C>
    {
        private final LegacyPaperCommandManager<C> commandManager;
        
        private SuggestionListenerFactoryImpl(final LegacyPaperCommandManager<C> commandManager) {
            this.commandManager = commandManager;
        }
        
        @Override
        public SuggestionListener<C> createListener() {
            final Class<?> completionCls = CraftBukkitReflection.findClass("com.destroystokyo.paper.event.server.AsyncTabCompleteEvent$Completion");
            if (completionCls != null) {
                return new BrigadierAsyncCommandSuggestionListener<C>(this.commandManager);
            }
            return new AsyncCommandSuggestionListener<C>(this.commandManager);
        }
    }
}
