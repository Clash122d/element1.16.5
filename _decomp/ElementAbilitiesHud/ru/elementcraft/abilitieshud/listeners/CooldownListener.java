// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.abilitieshud.listeners;

import org.bukkit.event.EventHandler;
import java.util.Optional;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.function.Consumer;
import java.util.Objects;
import ru.elementcraft.abilitieshud.AbilitiesHud;
import com.projectkorra.projectkorra.event.AbilityCooldownModelEvent;
import org.bukkit.event.Listener;

public class CooldownListener implements Listener
{
    @EventHandler
    void onAbilityCooldownModel(final AbilityCooldownModelEvent event) {
        final CoreAbility ability = event.getAbility();
        final String abilityName = ability.getName();
        final Optional<Integer> value = AbilitiesHud.getModelsCooldown().get(abilityName);
        Objects.requireNonNull(event);
        value.ifPresent(event::setModel);
    }
}
