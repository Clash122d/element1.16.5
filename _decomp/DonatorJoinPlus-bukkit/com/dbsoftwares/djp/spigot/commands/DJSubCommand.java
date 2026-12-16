// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.djp.spigot.commands;

import com.dbsoftwares.djp.spigot.DonatorJoinPlus;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.Arrays;
import com.dbsoftwares.djp.utils.Utils;
import com.dbsoftwares.djp.spigot.utils.XSound;
import org.bukkit.command.CommandSender;
import java.util.Iterator;
import org.bukkit.util.StringUtil;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import java.util.List;
import com.dbsoftwares.commandapi.command.SubCommand;

public abstract class DJSubCommand extends SubCommand
{
    public DJSubCommand(final String name) {
        super(name);
    }
    
    public DJSubCommand(final String name, final int minimumArgs) {
        super(name, minimumArgs);
    }
    
    public DJSubCommand(final String name, final int minimumArgs, final int maximumArgs) {
        super(name, minimumArgs, maximumArgs);
    }
    
    protected List<String> getPlayerCompletions(final String[] args) {
        if (args.length > 0) {
            final String lastWord = args[args.length - 1];
            final List<String> list = Lists.newArrayList();
            for (final Player p : Bukkit.getOnlinePlayers()) {
                if (StringUtil.startsWithIgnoreCase(p.getName(), lastWord)) {
                    list.add(p.getName());
                }
            }
            return list;
        }
        final List<String> list2 = Lists.newArrayList();
        for (final Player p2 : Bukkit.getOnlinePlayers()) {
            list2.add(p2.getName());
        }
        return list2;
    }
    
    protected boolean validateSound(final String sound, final CommandSender sender) {
        if (!XSound.matchXSound(sound).isPresent() || !XSound.matchXSound(sound).get().isSupported()) {
            sender.sendMessage(Utils.getMessage("sound.invalid-sound"));
            return false;
        }
        if (!this.isAllowedSound(sound)) {
            sender.sendMessage(Utils.getMessage("sound.unallowed-sound"));
            return false;
        }
        return true;
    }
    
    protected List<String> getAllowedSounds() {
        return Arrays.stream(XSound.values()).filter(XSound::isSupported).map((Function<? super XSound, ?>)Enum::name).filter((Predicate<? super Object>)this::isAllowedSound).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
    
    private boolean isAllowedSound(final String sound) {
        final List<String> sounds = DonatorJoinPlus.i().getConfiguration().getStringList("sounds.list");
        if (DonatorJoinPlus.i().getConfiguration().getString("sounds.mode").equalsIgnoreCase("WHITELIST")) {
            return sounds.stream().anyMatch(s -> s.equalsIgnoreCase(sound));
        }
        return sounds.stream().noneMatch(s -> s.equalsIgnoreCase(sound));
    }
}
