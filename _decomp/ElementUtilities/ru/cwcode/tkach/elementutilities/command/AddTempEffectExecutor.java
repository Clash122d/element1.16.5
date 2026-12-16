// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.elementutilities.command;

import org.bukkit.potion.PotionEffect;
import java.time.Duration;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.entity.Player;
import ru.cwcode.tkach.elementutilities.service.TemporaryEffectsService;
import ru.cwcode.commands.paperplatform.executor.AutowiredExecutor;

public class AddTempEffectExecutor extends AutowiredExecutor
{
    private static TemporaryEffectsService temporaryEffectsService;
    
    public void addEffect(final Player target, final PotionEffectType effect, final Integer amplifier, final Duration duration) {
        AddTempEffectExecutor.temporaryEffectsService.addEffect(target, new PotionEffect(effect, 120, (int)amplifier, false, false, false), duration.toMillis());
    }
}
