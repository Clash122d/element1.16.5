// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.util;

import org.bukkit.ChatColor;
import org.bukkit.Bukkit;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import org.bukkit.command.CommandSender;

public final class Msg
{
    public static void msg(@NotNull final CommandSender sender, @NotNull final String... messages) {
        if (messages.length == 0) {
            return;
        }
        sender.sendMessage((String)Arrays.stream(messages).map((Function<? super String, ?>)Msg::color).collect((Collector<? super Object, ?, String>)Collectors.joining("\n")));
    }
    
    public static void broadcast(@NotNull final String... messages) {
        if (messages.length == 0) {
            return;
        }
        Bukkit.broadcastMessage((String)Arrays.stream(messages).map((Function<? super String, ?>)Msg::color).collect((Collector<? super Object, ?, String>)Collectors.joining("\n")));
    }
    
    public static String color(@NotNull final String text) {
        return ChatColor.translateAlternateColorCodes('&', text);
    }
}
