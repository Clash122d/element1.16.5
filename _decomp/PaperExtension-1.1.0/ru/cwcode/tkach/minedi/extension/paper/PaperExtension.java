// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.extension.paper;

import ru.cwcode.tkach.minedi.extension.paper.listener.ConfigReloadByWebEditorListener;
import ru.cwcode.tkach.minedi.condition.Condition;
import ru.cwcode.tkach.minedi.extension.paper.condition.HasPluginCondition;
import ru.cwcode.tkach.minedi.DiApplication;
import ru.cwcode.tkach.minedi.extension.paper.processor.PacketListenerAnnotationProcessor;
import ru.cwcode.tkach.minedi.extension.paper.placeholder.PlaceholderAnnotationProcessor;
import ru.cwcode.tkach.minedi.extension.paper.placeholder.PlaceholderAdapter;
import org.bukkit.Bukkit;
import ru.cwcode.tkach.minedi.extension.paper.processor.RepeatableAnnotationProcessor;
import ru.cwcode.tkach.minedi.extension.paper.processor.BukkitListenerProcessor;
import ru.cwcode.tkach.minedi.extension.paper.processor.AsyncAnnotationProcessor;
import java.util.LinkedList;
import java.util.ArrayList;
import ru.cwcode.tkach.minedi.processing.event.Event;
import ru.cwcode.tkach.minedi.processing.processor.EventProcessor;
import java.util.List;
import org.bukkit.plugin.java.JavaPlugin;
import ru.cwcode.tkach.minedi.extension.Extension;

public class PaperExtension implements Extension
{
    final JavaPlugin plugin;
    final List<EventProcessor<? extends Event>> processors;
    final List<Runnable> delayedTasks;
    
    public PaperExtension(final JavaPlugin plugin) {
        this.delayedTasks = new ArrayList<Runnable>();
        this.plugin = plugin;
        (this.processors = new LinkedList<EventProcessor<? extends Event>>()).add(new AsyncAnnotationProcessor());
        this.processors.add(new BukkitListenerProcessor(this));
        this.processors.add(new RepeatableAnnotationProcessor(this));
        if (Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null) {
            this.processors.add(new PlaceholderAnnotationProcessor(new PlaceholderAdapter(this)));
        }
        if (Bukkit.getPluginManager().getPlugin("IPMC") != null) {
            this.processors.add(new PacketListenerAnnotationProcessor(this));
        }
    }
    
    public void addDelayedTask(final Runnable runnable) {
        this.delayedTasks.add(runnable);
    }
    
    @Override
    public void onRegister(final DiApplication application) {
        application.getConditionParser().register(new HasPluginCondition());
        this.processors.forEach(processor -> application.getEventHandler().registerProcessor(processor));
    }
    
    @Override
    public void onStart(final DiApplication application) {
        if (Bukkit.getPluginManager().getPlugin("CWConfigWebEditor") != null) {
            new ConfigReloadByWebEditorListener(application);
        }
    }
    
    public void onPluginEnable() {
        this.delayedTasks.forEach(Runnable::run);
        this.delayedTasks.clear();
    }
    
    public JavaPlugin getPlugin() {
        return this.plugin;
    }
}
