// 
// Decompiled by Procyon v0.6.0
// 

package ru.abstractcoder.abstractcooldown.cooldown;

import org.bukkit.entity.Player;
import java.util.stream.Stream;
import java.util.UUID;
import java.util.Optional;
import org.bukkit.Bukkit;
import java.util.function.Predicate;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import ru.abstractcoder.abstractcooldown.handle.ProcessableCommand;
import org.bukkit.plugin.Plugin;
import ru.abstractcoder.abstractcooldown.yml.LanguageConfig;
import ru.abstractcoder.abstractcooldown.yml.MainConfig;
import org.bukkit.scheduler.BukkitRunnable;

public class CooldownExpireNotifier extends BukkitRunnable
{
    private final MainConfig mainConfig;
    private final LanguageConfig languageConfig;
    private final CooldownStorage cooldownStorage;
    
    CooldownExpireNotifier(final Plugin plugin, final MainConfig mainConfig, final LanguageConfig languageConfig, final CooldownStorage cooldownStorage) {
        this.mainConfig = mainConfig;
        this.languageConfig = languageConfig;
        this.cooldownStorage = cooldownStorage;
        this.runTaskTimer(plugin, 20L, 20L);
    }
    
    public void run() {
        final Map<String, Map<UUID, Cooldown>> columnMap = this.cooldownStorage.getCooldownTable().columnMap();
        final Stream<Object> map = this.mainConfig.getProcessableCommandSet().stream().filter(ProcessableCommand::isNotifyOnExpire).map((Function<? super Object, ?>)ProcessableCommand::getLabel);
        final Map<String, Map<UUID, Cooldown>> obj = columnMap;
        Objects.requireNonNull(obj);
        map.filter(obj::containsKey).forEach(cmd -> columnMap.get(cmd).forEach((uuid, cooldown) -> {
            if (!(!cooldown.isExpire())) {
                Optional.ofNullable(Bukkit.getPlayer(uuid)).ifPresent(p -> p.sendMessage(this.languageConfig.getMsg("cooldownExpireNotify", (boolean)(1 != 0), "/" + cmd)));
                this.cooldownStorage.getCooldownTable().remove((Object)uuid, (Object)cmd);
            }
        }));
    }
}
