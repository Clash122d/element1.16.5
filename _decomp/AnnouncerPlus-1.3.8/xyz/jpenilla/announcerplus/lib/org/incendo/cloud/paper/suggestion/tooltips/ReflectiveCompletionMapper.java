// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.paper.suggestion.tooltips;

import java.lang.invoke.MethodHandles;
import io.papermc.paper.brigadier.PaperBrigadier;
import java.lang.invoke.MethodHandle;
import com.mojang.brigadier.Message;
import io.papermc.paper.command.brigadier.MessageComponentSerializer;
import java.lang.reflect.Method;
import com.destroystokyo.paper.event.server.AsyncTabCompleteEvent;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.suggestion.TooltipSuggestion;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.CraftBukkitReflection;

final class ReflectiveCompletionMapper implements CompletionMapper
{
    private final CompletionMapper wrapped;
    
    ReflectiveCompletionMapper() {
        if (CraftBukkitReflection.classExists("io.papermc.paper.command.brigadier.MessageComponentSerializer")) {
            this.wrapped = new Modern();
        }
        else {
            this.wrapped = new Legacy();
        }
    }
    
    @Override
    public AsyncTabCompleteEvent.Completion map(final TooltipSuggestion suggestion) {
        return this.wrapped.map(suggestion);
    }
    
    private static final class Modern implements CompletionMapper
    {
        private final Object serializer;
        private final Method deserializeOrNull;
        private final Method completionWithTooltipMethod;
        
        Modern() {
            final Method instance = CraftBukkitReflection.needMethod(MessageComponentSerializer.class, "message", (Class<?>[])new Class[0]);
            try {
                this.serializer = instance.invoke(null, new Object[0]);
                this.deserializeOrNull = CraftBukkitReflection.needMethod(MessageComponentSerializer.class, "deserializeOrNull", Message.class);
                this.completionWithTooltipMethod = CraftBukkitReflection.needMethod(AsyncTabCompleteEvent.Completion.class, "completion", String.class, this.deserializeOrNull.getReturnType());
            }
            catch (final ReflectiveOperationException e) {
                throw new RuntimeException(e);
            }
        }
        
        @Override
        public AsyncTabCompleteEvent.Completion map(final TooltipSuggestion suggestion) {
            try {
                return (AsyncTabCompleteEvent.Completion)this.completionWithTooltipMethod.invoke(suggestion.suggestion(), this.deserializeOrNull.invoke(this.serializer, suggestion.tooltip()));
            }
            catch (final ReflectiveOperationException e) {
                throw new RuntimeException(e);
            }
        }
    }
    
    private static final class Legacy implements CompletionMapper
    {
        private final MethodHandle completionWithTooltip;
        private final MethodHandle componentFromMessage;
        
        Legacy() {
            final Method componentFromMessageMethod = CraftBukkitReflection.needMethod(PaperBrigadier.class, "componentFromMessage", Message.class);
            final Method completionWithTooltipMethod = CraftBukkitReflection.needMethod(AsyncTabCompleteEvent.Completion.class, "completion", String.class, componentFromMessageMethod.getReturnType());
            try {
                this.componentFromMessage = MethodHandles.publicLookup().unreflect(componentFromMessageMethod);
                this.completionWithTooltip = MethodHandles.publicLookup().unreflect(completionWithTooltipMethod);
            }
            catch (final IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }
        
        @Override
        public AsyncTabCompleteEvent.Completion map(final TooltipSuggestion suggestion) {
            final Message tooltip = suggestion.tooltip();
            if (tooltip == null) {
                return AsyncTabCompleteEvent.Completion.completion(suggestion.suggestion());
            }
            try {
                final Object component = this.componentFromMessage.invoke(tooltip);
                return this.completionWithTooltip.invoke(suggestion.suggestion(), component);
            }
            catch (final Throwable e) {
                throw new RuntimeException(e);
            }
        }
    }
}
