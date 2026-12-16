// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.configuration;

import me.main__.util.SerializationConfig.ChangeDeniedException;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import com.onarandombox.MultiverseCore.api.MultiverseWorld;
import com.onarandombox.MultiverseCore.event.MVWorldPropertyChangeEvent;
import com.onarandombox.MultiverseCore.MVWorld;
import me.main__.util.SerializationConfig.ObjectUsingValidator;

public class WorldPropertyValidator<T> extends ObjectUsingValidator<T, MVWorld>
{
    @Override
    public T validateChange(final String property, final T newValue, final T oldValue, final MVWorld object) throws ChangeDeniedException {
        final MVWorldPropertyChangeEvent<T> event = new MVWorldPropertyChangeEvent<T>(object, null, property, newValue);
        Bukkit.getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            throw new ChangeDeniedException();
        }
        return event.getTheNewValue();
    }
}
