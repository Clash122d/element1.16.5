// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.paper.suggestion.tooltips;

import com.mojang.brigadier.Message;
import io.papermc.paper.brigadier.PaperBrigadier;
import org.jetbrains.annotations.NotNull;
import io.papermc.paper.command.brigadier.MessageComponentSerializer;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.CraftBukkitReflection;
import com.destroystokyo.paper.event.server.AsyncTabCompleteEvent;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.suggestion.TooltipSuggestion;

final class NativeCompletionMapper implements CompletionMapper
{
    @Override
    public AsyncTabCompleteEvent.Completion map(final TooltipSuggestion suggestion) {
        if (!CraftBukkitReflection.classExists("io.papermc.paper.command.brigadier.MessageComponentSerializer")) {
            return mapLegacy(suggestion);
        }
        return AsyncTabCompleteEvent.Completion.completion(suggestion.suggestion(), MessageComponentSerializer.message().deserializeOrNull((Object)suggestion.tooltip()));
    }
    
    private static AsyncTabCompleteEvent.Completion mapLegacy(@NotNull final TooltipSuggestion suggestion) {
        final Message tooltip = suggestion.tooltip();
        if (tooltip == null) {
            return AsyncTabCompleteEvent.Completion.completion(suggestion.suggestion());
        }
        return AsyncTabCompleteEvent.Completion.completion(suggestion.suggestion(), PaperBrigadier.componentFromMessage(tooltip));
    }
}
