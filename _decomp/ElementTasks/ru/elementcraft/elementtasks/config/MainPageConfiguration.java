// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtasks.config;

import lombok.Generated;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import java.util.Set;
import org.bukkit.inventory.ItemFlag;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import java.util.List;
import ru.elementcraft.elementtasks.model.TaskType;
import java.util.Map;
import ru.elementcraft.commons.paper.configuration.configurate.type.MenuTemplate;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class MainPageConfiguration
{
    private MenuTemplate template;
    private Map<TaskType, Character> tasks;
    
    @Generated
    public MainPageConfiguration() {
        this.template = new MenuTemplate("\u0417\u0430\u0434\u0430\u043d\u0438\u044f", (List)List.of(". . . . I . . . .", ". . . . . . . . .", ". . 1 2 . 3 4 . .", ". . . . . . . . .", ". . . . . . . . ."), (Map)Map.of('I', new ItemConfiguration(Material.PLAYER_HEAD, 1, new ComponentWrapper((Component)Component.text("\u0418\u043d\u0444\u043e\u0440\u043c\u0430\u0446\u0438\u044f", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u0418\u043d\u0444\u043e\u0440\u043c\u0430\u0446\u0438\u044f", (TextColor)NamedTextColor.GOLD))), (Set)Set.of(ItemFlag.values()), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of())), (Map)Map.of());
        this.tasks = Map.of(TaskType.PLAY_TIME, '1', TaskType.DISTANCE, '2', TaskType.DUELS_WIN, '3', TaskType.MAGIC_USE, '4');
    }
    
    @Generated
    public MenuTemplate getTemplate() {
        return this.template;
    }
    
    @Generated
    public Map<TaskType, Character> getTasks() {
        return this.tasks;
    }
    
    @Generated
    public void setTemplate(final MenuTemplate template) {
        this.template = template;
    }
    
    @Generated
    public void setTasks(final Map<TaskType, Character> tasks) {
        this.tasks = tasks;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MainPageConfiguration)) {
            return false;
        }
        final MainPageConfiguration other = (MainPageConfiguration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$template = this.getTemplate();
        final Object other$template = other.getTemplate();
        Label_0065: {
            if (this$template == null) {
                if (other$template == null) {
                    break Label_0065;
                }
            }
            else if (this$template.equals(other$template)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$tasks = this.getTasks();
        final Object other$tasks = other.getTasks();
        if (this$tasks == null) {
            if (other$tasks == null) {
                return true;
            }
        }
        else if (this$tasks.equals(other$tasks)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof MainPageConfiguration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $template = this.getTemplate();
        result = result * 59 + (($template == null) ? 43 : $template.hashCode());
        final Object $tasks = this.getTasks();
        result = result * 59 + (($tasks == null) ? 43 : $tasks.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "MainPageConfiguration(template=" + String.valueOf(this.getTemplate()) + ", tasks=" + String.valueOf(this.getTasks());
    }
}
