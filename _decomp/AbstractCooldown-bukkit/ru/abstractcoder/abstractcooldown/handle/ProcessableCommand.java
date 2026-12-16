// 
// Decompiled by Procyon v0.6.0
// 

package ru.abstractcoder.abstractcooldown.handle;

import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import ru.abstractcoder.abstractcooldown.util.ColorUtils;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import ru.abstractcoder.abstractcooldown.util.StringUtils;
import ru.abstractcoder.abstractcooldown.util.CommandUtils;
import java.util.Map;
import java.time.Duration;
import java.util.List;

public class ProcessableCommand
{
    private final String label;
    private final boolean checkAliases;
    private final boolean saveOnStop;
    private final boolean notifyOnExpire;
    private final List<String> similarCommands;
    private final String permission;
    private final int minArgsLength;
    private final String customMessage;
    private final Duration defaultTime;
    private final Map<String, Duration> groupsDuration;
    
    ProcessableCommand(final String label, final boolean checkAliases, final boolean saveOnStop, final boolean notifyOnExpire, List<String> similarCommands, final String permission, final int minArgsLength, String customMessage, final Duration defaultTime, final Map<String, Duration> groupsDuration) {
        this.saveOnStop = saveOnStop;
        this.notifyOnExpire = notifyOnExpire;
        final String[] split = label.split(" ");
        final Command command = CommandUtils.getCommandByAlias(split[0]);
        if (command != null) {
            split[0] = command.getName();
        }
        this.label = StringUtils.combine(split).toLowerCase();
        this.checkAliases = checkAliases;
        if (similarCommands != null) {
            similarCommands = similarCommands.stream().map((Function<? super Object, ?>)String::toLowerCase).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
        }
        this.similarCommands = similarCommands;
        this.permission = permission;
        this.minArgsLength = minArgsLength;
        if (customMessage != null) {
            customMessage = ColorUtils.color(customMessage);
        }
        this.customMessage = customMessage;
        this.defaultTime = defaultTime;
        this.groupsDuration = groupsDuration;
    }
    
    public boolean isAn(final String cmd) {
        String s = cmd;
        final String[] split1 = this.label.split(" ");
        final String[] split2 = cmd.split(" ");
        if (split2.length > 1) {
            if (split1.length > split2.length) {
                return false;
            }
            s = split2[0];
        }
        if (this.similarCommands != null && this.similarCommands.contains(s)) {
            return true;
        }
        if (!this.checkAliases) {
            return cmd.startsWith(this.label);
        }
        final Command command = CommandUtils.getCommandByAlias(s);
        if (command != null) {
            split2[0] = command.getName();
        }
        return StringUtils.combine(split2).startsWith(this.label);
    }
    
    public String getLabel() {
        return this.label;
    }
    
    public boolean isSaveOnStop() {
        return this.saveOnStop;
    }
    
    public boolean isNotifyOnExpire() {
        return this.notifyOnExpire;
    }
    
    public boolean checkPermission(final Player player) {
        return this.permission == null || player.hasPermission(this.permission);
    }
    
    public int getMinArgsLength() {
        return this.minArgsLength;
    }
    
    public String getCustomMessage() {
        return this.customMessage;
    }
    
    public Duration getDefaultTime() {
        return this.defaultTime;
    }
    
    public Map<String, Duration> getGroupsDuration() {
        return this.groupsDuration;
    }
}
