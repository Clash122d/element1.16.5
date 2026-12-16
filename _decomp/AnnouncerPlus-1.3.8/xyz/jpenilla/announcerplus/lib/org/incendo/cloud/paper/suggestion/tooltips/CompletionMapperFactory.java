// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.paper.suggestion.tooltips;

import org.bukkit.entity.Player;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.audience.Audience;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL, since = "2.0.0")
public interface CompletionMapperFactory
{
    default CompletionMapperFactory detectingRelocation() {
        return new CompletionMapperFactoryImpl();
    }
    
    CompletionMapper createMapper();
    
    public static final class CompletionMapperFactoryImpl implements CompletionMapperFactory
    {
        private CompletionMapperFactoryImpl() {
        }
        
        @Override
        public CompletionMapper createMapper() {
            if (Audience.class.isAssignableFrom(Player.class)) {
                return new NativeCompletionMapper();
            }
            return new ReflectiveCompletionMapper();
        }
    }
}
