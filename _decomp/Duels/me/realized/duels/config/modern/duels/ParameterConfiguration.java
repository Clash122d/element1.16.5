// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.config.modern.duels;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import java.util.Collection;
import java.util.HashSet;
import org.bukkit.inventory.ItemFlag;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import ru.elementcraft.commons.paper.configuration.configurate.type.MenuTemplate;
import java.util.Arrays;
import lombok.Generated;
import java.util.List;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import me.realized.duels.setting.MatchOption;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class ParameterConfiguration
{
    private ExtendedMenuTemplate menu;
    private Map<MatchOption, Map<String, ItemConfiguration>> data;
    private Map<MatchOption, ComponentWrapper> displayNames;
    private List<MatchOption> ordering;
    
    @Generated
    public ExtendedMenuTemplate getMenu() {
        return this.menu;
    }
    
    @Generated
    public Map<MatchOption, Map<String, ItemConfiguration>> getData() {
        return this.data;
    }
    
    @Generated
    public Map<MatchOption, ComponentWrapper> getDisplayNames() {
        return this.displayNames;
    }
    
    @Generated
    public List<MatchOption> getOrdering() {
        return this.ordering;
    }
    
    @Generated
    public void setMenu(final ExtendedMenuTemplate menu) {
        this.menu = menu;
    }
    
    @Generated
    public void setData(final Map<MatchOption, Map<String, ItemConfiguration>> data) {
        this.data = data;
    }
    
    @Generated
    public void setDisplayNames(final Map<MatchOption, ComponentWrapper> displayNames) {
        this.displayNames = displayNames;
    }
    
    @Generated
    public void setOrdering(final List<MatchOption> ordering) {
        this.ordering = ordering;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ParameterConfiguration)) {
            return false;
        }
        final ParameterConfiguration other = (ParameterConfiguration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$menu = this.getMenu();
        final Object other$menu = other.getMenu();
        Label_0065: {
            if (this$menu == null) {
                if (other$menu == null) {
                    break Label_0065;
                }
            }
            else if (this$menu.equals(other$menu)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$data = this.getData();
        final Object other$data = other.getData();
        Label_0102: {
            if (this$data == null) {
                if (other$data == null) {
                    break Label_0102;
                }
            }
            else if (this$data.equals(other$data)) {
                break Label_0102;
            }
            return false;
        }
        final Object this$displayNames = this.getDisplayNames();
        final Object other$displayNames = other.getDisplayNames();
        Label_0139: {
            if (this$displayNames == null) {
                if (other$displayNames == null) {
                    break Label_0139;
                }
            }
            else if (this$displayNames.equals(other$displayNames)) {
                break Label_0139;
            }
            return false;
        }
        final Object this$ordering = this.getOrdering();
        final Object other$ordering = other.getOrdering();
        if (this$ordering == null) {
            if (other$ordering == null) {
                return true;
            }
        }
        else if (this$ordering.equals(other$ordering)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof ParameterConfiguration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $menu = this.getMenu();
        result = result * 59 + (($menu == null) ? 43 : $menu.hashCode());
        final Object $data = this.getData();
        result = result * 59 + (($data == null) ? 43 : $data.hashCode());
        final Object $displayNames = this.getDisplayNames();
        result = result * 59 + (($displayNames == null) ? 43 : $displayNames.hashCode());
        final Object $ordering = this.getOrdering();
        result = result * 59 + (($ordering == null) ? 43 : $ordering.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "ParameterConfiguration(menu=" + String.valueOf(this.getMenu()) + ", data=" + String.valueOf(this.getData()) + ", displayNames=" + String.valueOf(this.getDisplayNames()) + ", ordering=" + String.valueOf(this.getOrdering());
    }
    
    @Generated
    public ParameterConfiguration() {
        this.menu = new ExtendedMenuTemplate(new MenuTemplate("\u0412\u044b\u0431\u043e\u0440 \u043f\u0430\u0440\u0430\u043c\u0435\u0442\u0440\u0430", (List)Arrays.asList("1 . . . . . . . .", ". . . . . . . . .", ". . . . . . . . 2", ". . < . . . > . ."), (Map)Map.of(), (Map)Map.of()), Map.of('<', Map.of("main", new ItemConfiguration(Material.PAPER, 1, new ComponentWrapper((Component)Component.text("\u041d\u0430\u0437\u0430\u0434", (TextColor)NamedTextColor.GOLD)), (List)List.of(), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)0, (Map)Map.of())), '>', Map.of("main", new ItemConfiguration(Material.PAPER, 1, new ComponentWrapper((Component)Component.text("\u0412\u043f\u0435\u0440\u0435\u0434", (TextColor)NamedTextColor.GOLD)), (List)List.of(), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)0, (Map)Map.of()))));
        this.data = new HashMap<MatchOption, Map<String, ItemConfiguration>>();
        final MatchOption[] values = MatchOption.values();
        for (int length = values.length, i = 0; i < length; ++i) {
            final MatchOption matchOption = values[i];
            this.data.put(matchOption, Map.of("main", new ItemConfiguration(Material.STONE_BUTTON, 1, new ComponentWrapper((Component)Component.text("\u041f\u0430\u0440\u0430\u043c\u0435\u0442\u0440 " + matchOption.name(), (TextColor)NamedTextColor.GOLD)), (List)List.of(), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)0, (Map)Map.of()), "no_permission", new ItemConfiguration(Material.STONE_BUTTON, 1, new ComponentWrapper((Component)Component.text("\u041f\u0430\u0440\u0430\u043c\u0435\u0442\u0440 " + matchOption.name(), (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u0423 \u0432\u0430\u0441 \u043d\u0435 \u0434\u043e\u0441\u0442\u0430\u0442\u043e\u0447\u043d\u043e \u043f\u0440\u0430\u0432.", (TextColor)NamedTextColor.RED))), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)0, (Map)Map.of())));
        }
        this.displayNames = new HashMap<MatchOption, ComponentWrapper>();
        final MatchOption[] values2 = MatchOption.values();
        for (int length2 = values2.length, j = 0; j < length2; ++j) {
            final MatchOption matchOption = values2[j];
            this.displayNames.put(matchOption, new ComponentWrapper((Component)Component.text(matchOption.name())));
        }
        this.ordering = new ArrayList<MatchOption>(Arrays.asList(MatchOption.values()));
    }
    
    @Generated
    public ParameterConfiguration(final ExtendedMenuTemplate menu, final Map<MatchOption, Map<String, ItemConfiguration>> data, final Map<MatchOption, ComponentWrapper> displayNames, final List<MatchOption> ordering) {
        this.menu = new ExtendedMenuTemplate(new MenuTemplate("\u0412\u044b\u0431\u043e\u0440 \u043f\u0430\u0440\u0430\u043c\u0435\u0442\u0440\u0430", (List)Arrays.asList("1 . . . . . . . .", ". . . . . . . . .", ". . . . . . . . 2", ". . < . . . > . ."), (Map)Map.of(), (Map)Map.of()), Map.of('<', Map.of("main", new ItemConfiguration(Material.PAPER, 1, new ComponentWrapper((Component)Component.text("\u041d\u0430\u0437\u0430\u0434", (TextColor)NamedTextColor.GOLD)), (List)List.of(), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)0, (Map)Map.of())), '>', Map.of("main", new ItemConfiguration(Material.PAPER, 1, new ComponentWrapper((Component)Component.text("\u0412\u043f\u0435\u0440\u0435\u0434", (TextColor)NamedTextColor.GOLD)), (List)List.of(), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)0, (Map)Map.of()))));
        this.data = new HashMap<MatchOption, Map<String, ItemConfiguration>>();
        final MatchOption[] values = MatchOption.values();
        for (int length = values.length, i = 0; i < length; ++i) {
            final MatchOption matchOption = values[i];
            this.data.put(matchOption, Map.of("main", new ItemConfiguration(Material.STONE_BUTTON, 1, new ComponentWrapper((Component)Component.text("\u041f\u0430\u0440\u0430\u043c\u0435\u0442\u0440 " + matchOption.name(), (TextColor)NamedTextColor.GOLD)), (List)List.of(), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)0, (Map)Map.of()), "no_permission", new ItemConfiguration(Material.STONE_BUTTON, 1, new ComponentWrapper((Component)Component.text("\u041f\u0430\u0440\u0430\u043c\u0435\u0442\u0440 " + matchOption.name(), (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u0423 \u0432\u0430\u0441 \u043d\u0435 \u0434\u043e\u0441\u0442\u0430\u0442\u043e\u0447\u043d\u043e \u043f\u0440\u0430\u0432.", (TextColor)NamedTextColor.RED))), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)0, (Map)Map.of())));
        }
        this.displayNames = new HashMap<MatchOption, ComponentWrapper>();
        final MatchOption[] values2 = MatchOption.values();
        for (int length2 = values2.length, j = 0; j < length2; ++j) {
            final MatchOption matchOption = values2[j];
            this.displayNames.put(matchOption, new ComponentWrapper((Component)Component.text(matchOption.name())));
        }
        this.ordering = new ArrayList<MatchOption>(Arrays.asList(MatchOption.values()));
        this.menu = menu;
        this.data = data;
        this.displayNames = displayNames;
        this.ordering = ordering;
    }
}
