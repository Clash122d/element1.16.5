// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtasks.config;

import lombok.Generated;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import java.util.Set;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.Material;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import java.util.List;
import ru.elementcraft.elementtasks.model.TaskType;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class TasksConfiguration
{
    private Map<TaskType, TaskConfiguration> tasks;
    private List<ChanceCommandConfiguration> commands;
    
    @Generated
    public TasksConfiguration() {
        this.tasks = Map.of(TaskType.PLAY_TIME, new TaskConfiguration(new ComponentWrapper((Component)Component.text("\u041c\u0435\u0447\u0442\u0430\u0442\u0435\u043b\u044c", (TextColor)NamedTextColor.GOLD)), 1, new ItemConfiguration(Material.PLAYER_HEAD, 1, new ComponentWrapper((Component)Component.text("\u041c\u0435\u0447\u0442\u0430\u0442\u0435\u043b\u044c", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u0412\u0430\u0448 \u043f\u0440\u043e\u0433\u0440\u0435\u0441\u0441 {PROGRESS}/{MAX}", (TextColor)NamedTextColor.GOLD))), (Set)Set.of(ItemFlag.values()), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of()), new ItemConfiguration(Material.PLAYER_HEAD, 1, new ComponentWrapper((Component)Component.text("\u041c\u0435\u0447\u0442\u0430\u0442\u0435\u043b\u044c", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u0412\u0430\u0448 \u043f\u0440\u043e\u0433\u0440\u0435\u0441\u0441 {PROGRESS}/{MAX}", (TextColor)NamedTextColor.GOLD)), new ComponentWrapper((Component)Component.text("\u041a\u043b\u0438\u043a\u043d\u0438\u0442\u0435 \u0447\u0442\u043e\u0431\u044b \u0437\u0430\u0431\u0440\u0430\u0442\u044c \u043d\u0430\u0433\u0440\u0430\u0434\u0443", (TextColor)NamedTextColor.GOLD))), (Set)Set.of(ItemFlag.values()), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of())), TaskType.DISTANCE, new TaskConfiguration(new ComponentWrapper((Component)Component.text("\u0418\u0441\u0441\u043b\u0435\u0434\u043e\u0432\u0430\u0442\u0435\u043b\u044c", (TextColor)NamedTextColor.GOLD)), 1, new ItemConfiguration(Material.PLAYER_HEAD, 1, new ComponentWrapper((Component)Component.text("\u0418\u0441\u0441\u043b\u0435\u0434\u043e\u0432\u0430\u0442\u0435\u043b\u044c", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u0412\u0430\u0448 \u043f\u0440\u043e\u0433\u0440\u0435\u0441\u0441 {PROGRESS}/{MAX}", (TextColor)NamedTextColor.GOLD))), (Set)Set.of(ItemFlag.values()), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of()), new ItemConfiguration(Material.PLAYER_HEAD, 1, new ComponentWrapper((Component)Component.text("\u041c\u0435\u0447\u0442\u0430\u0442\u0435\u043b\u044c", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u0412\u0430\u0448 \u043f\u0440\u043e\u0433\u0440\u0435\u0441\u0441 {PROGRESS}/{MAX}", (TextColor)NamedTextColor.GOLD)), new ComponentWrapper((Component)Component.text("\u041a\u043b\u0438\u043a\u043d\u0438\u0442\u0435 \u0447\u0442\u043e\u0431\u044b \u0437\u0430\u0431\u0440\u0430\u0442\u044c \u043d\u0430\u0433\u0440\u0430\u0434\u0443", (TextColor)NamedTextColor.GOLD))), (Set)Set.of(ItemFlag.values()), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of())), TaskType.DUELS_WIN, new TaskConfiguration(new ComponentWrapper((Component)Component.text("\u0414\u0443\u044d\u043b\u044f\u043d\u0442", (TextColor)NamedTextColor.GOLD)), 1, new ItemConfiguration(Material.PLAYER_HEAD, 1, new ComponentWrapper((Component)Component.text("\u0414\u0443\u044d\u043b\u044f\u043d\u0442", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u0412\u0430\u0448 \u043f\u0440\u043e\u0433\u0440\u0435\u0441\u0441 {PROGRESS}/{MAX}", (TextColor)NamedTextColor.GOLD))), (Set)Set.of(ItemFlag.values()), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of()), new ItemConfiguration(Material.PLAYER_HEAD, 1, new ComponentWrapper((Component)Component.text("\u041c\u0435\u0447\u0442\u0430\u0442\u0435\u043b\u044c", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u0412\u0430\u0448 \u043f\u0440\u043e\u0433\u0440\u0435\u0441\u0441 {PROGRESS}/{MAX}", (TextColor)NamedTextColor.GOLD)), new ComponentWrapper((Component)Component.text("\u041a\u043b\u0438\u043a\u043d\u0438\u0442\u0435 \u0447\u0442\u043e\u0431\u044b \u0437\u0430\u0431\u0440\u0430\u0442\u044c \u043d\u0430\u0433\u0440\u0430\u0434\u0443", (TextColor)NamedTextColor.GOLD))), (Set)Set.of(ItemFlag.values()), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of())), TaskType.MAGIC_USE, new TaskConfiguration(new ComponentWrapper((Component)Component.text("\u0411\u0435\u043d\u0434\u0435\u0440", (TextColor)NamedTextColor.GOLD)), 1, new ItemConfiguration(Material.PLAYER_HEAD, 1, new ComponentWrapper((Component)Component.text("\u0411\u0435\u043d\u0434\u0435\u0440", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u0412\u0430\u0448 \u043f\u0440\u043e\u0433\u0440\u0435\u0441\u0441 {PROGRESS}/{MAX}", (TextColor)NamedTextColor.GOLD))), (Set)Set.of(ItemFlag.values()), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of()), new ItemConfiguration(Material.PLAYER_HEAD, 1, new ComponentWrapper((Component)Component.text("\u041c\u0435\u0447\u0442\u0430\u0442\u0435\u043b\u044c", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u0412\u0430\u0448 \u043f\u0440\u043e\u0433\u0440\u0435\u0441\u0441 {PROGRESS}/{MAX}", (TextColor)NamedTextColor.GOLD)), new ComponentWrapper((Component)Component.text("\u041a\u043b\u0438\u043a\u043d\u0438\u0442\u0435 \u0447\u0442\u043e\u0431\u044b \u0437\u0430\u0431\u0440\u0430\u0442\u044c \u043d\u0430\u0433\u0440\u0430\u0434\u0443", (TextColor)NamedTextColor.GOLD))), (Set)Set.of(ItemFlag.values()), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of())));
        this.commands = List.of(new ChanceCommandConfiguration(20, List.of("bc {PLAYER} reward 1")), new ChanceCommandConfiguration(20, List.of("bc {PLAYER} reward 2")), new ChanceCommandConfiguration(50, List.of("bc {PLAYER} reward 3")), new ChanceCommandConfiguration(10, List.of("bc {PLAYER} reward 4")));
    }
    
    @Generated
    public Map<TaskType, TaskConfiguration> getTasks() {
        return this.tasks;
    }
    
    @Generated
    public List<ChanceCommandConfiguration> getCommands() {
        return this.commands;
    }
    
    @Generated
    public void setTasks(final Map<TaskType, TaskConfiguration> tasks) {
        this.tasks = tasks;
    }
    
    @Generated
    public void setCommands(final List<ChanceCommandConfiguration> commands) {
        this.commands = commands;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof TasksConfiguration)) {
            return false;
        }
        final TasksConfiguration other = (TasksConfiguration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$tasks = this.getTasks();
        final Object other$tasks = other.getTasks();
        Label_0065: {
            if (this$tasks == null) {
                if (other$tasks == null) {
                    break Label_0065;
                }
            }
            else if (this$tasks.equals(other$tasks)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$commands = this.getCommands();
        final Object other$commands = other.getCommands();
        if (this$commands == null) {
            if (other$commands == null) {
                return true;
            }
        }
        else if (this$commands.equals(other$commands)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof TasksConfiguration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $tasks = this.getTasks();
        result = result * 59 + (($tasks == null) ? 43 : $tasks.hashCode());
        final Object $commands = this.getCommands();
        result = result * 59 + (($commands == null) ? 43 : $commands.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "TasksConfiguration(tasks=" + String.valueOf(this.getTasks()) + ", commands=" + String.valueOf(this.getCommands());
    }
}
