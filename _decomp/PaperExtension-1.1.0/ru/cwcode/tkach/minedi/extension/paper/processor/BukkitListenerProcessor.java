// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.extension.paper.processor;

import ru.cwcode.tkach.minedi.processing.event.Event;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import org.bukkit.event.Listener;
import ru.cwcode.tkach.minedi.DiApplication;
import ru.cwcode.tkach.minedi.extension.paper.PaperExtension;
import ru.cwcode.tkach.minedi.processing.event.BeanConstructedEvent;
import ru.cwcode.tkach.minedi.processing.processor.EventProcessor;

public class BukkitListenerProcessor extends EventProcessor<BeanConstructedEvent>
{
    PaperExtension extension;
    
    public BukkitListenerProcessor(final PaperExtension extension) {
        super(BeanConstructedEvent.class);
        this.extension = extension;
    }
    
    @Override
    public void process(final BeanConstructedEvent event, final DiApplication application) {
        final Object bean = event.getBean();
        if (bean instanceof final Listener listener) {
            this.extension.addDelayedTask(() -> Bukkit.getPluginManager().registerEvents(listener, (Plugin)this.extension.getPlugin()));
        }
    }
}
