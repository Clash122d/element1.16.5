// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.commands.executors;

import org.bukkit.Location;
import net.kyori.adventure.text.Component;
import ru.cwcode.soul_krt.elementcraft.elementtraining.config.GeneralConfig;
import ru.cwcode.commands.paperplatform.executor.AutowiredExecutor;

public class SetPropertyGeneralLocationSpawnExecutor extends AutowiredExecutor
{
    private static GeneralConfig generalConfig;
    
    public void onExecute() {
        final Location location = this.player().getLocation().toCenterLocation().add(0.0, -0.5, 0.0);
        SetPropertyGeneralLocationSpawnExecutor.generalConfig.setLocationSpawn(location);
        SetPropertyGeneralLocationSpawnExecutor.generalConfig.save(true);
        this.player().sendMessage((Component)Component.text("\u0423\u0441\u043f\u0435\u0448\u043d\u043e \u0437\u0430\u0434\u0430\u043d\u043e"));
    }
}
