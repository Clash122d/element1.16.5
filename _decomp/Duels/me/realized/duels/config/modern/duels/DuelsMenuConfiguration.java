// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.config.modern.duels;

import lombok.Generated;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.NamedTextColor;
import ru.elementcraft.commons.paper.configuration.configurate.type.MenuTemplate;
import java.util.Set;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import java.util.Map;
import java.util.Collection;
import java.util.HashSet;
import org.bukkit.inventory.ItemFlag;
import java.util.List;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class DuelsMenuConfiguration
{
    private ExtendedMenuTemplate main;
    private ExtendedMenuTemplate arenas;
    private ExtendedMenuTemplate kits;
    private ParameterConfiguration parameters;
    
    @Generated
    public DuelsMenuConfiguration() {
        this.main = new ExtendedMenuTemplate(new MenuTemplate("\u0417\u0430\u043f\u0440\u043e\u0441 \u043d\u0430 \u0434\u0443\u044d\u043b\u044c", (List)Arrays.asList("a a # # i # # d d", "a a # k # r # d d", "a a # # p # # d d"), (Map)Map.of('#', new ItemConfiguration(Material.WHITE_STAINED_GLASS_PANE, 1, new ComponentWrapper((Component)Component.text(" ")), (List)List.of(), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)0, (Map)Map.of())), (Map)Map.of(), (Map)Map.of()), Map.of('a', Map.of("main", new ItemConfiguration(Material.LIME_STAINED_GLASS_PANE, 1, new ComponentWrapper((Component)Component.text("\u041f\u0440\u0438\u043d\u044f\u0442\u044c \u0434\u0443\u044d\u043b\u044c", (TextColor)NamedTextColor.GREEN)), (List)List.of(), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)5, (Map)Map.of())), 'd', Map.of("main", new ItemConfiguration(Material.RED_STAINED_GLASS_PANE, 1, new ComponentWrapper((Component)Component.text("\u041e\u0442\u043a\u0430\u0437\u0430\u0442\u044c\u0441\u044f \u043e\u0442 \u0434\u0443\u044d\u043b\u0438", (TextColor)NamedTextColor.RED)), (List)List.of(), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)14, (Map)Map.of())), 'i', Map.of("main", new ItemConfiguration(Material.OAK_SIGN, 1, new ComponentWrapper((Component)Component.text("\u0418\u043d\u0444\u043e\u0440\u043c\u0430\u0446\u0438\u044f \u043e \u0437\u0430\u043f\u0440\u043e\u0441\u0435", (TextColor)NamedTextColor.GOLD)), (List)Arrays.asList(new ComponentWrapper((Component)Component.text("\u041e\u043f\u043f\u043e\u043d\u0435\u043d\u0442: {OPPONENT}", (TextColor)NamedTextColor.GOLD)), new ComponentWrapper((Component)Component.text("\u041a\u0438\u0442: {KIT}", (TextColor)NamedTextColor.GOLD)), new ComponentWrapper((Component)Component.text("\u041f\u0430\u0440\u0430\u043c\u0435\u0442\u0440: {PARAMETER}", (TextColor)NamedTextColor.GOLD)), new ComponentWrapper((Component)Component.text("\u0421\u0432\u043e\u0439 \u0438\u043d\u0432\u0435\u043d\u0442\u0430\u0440\u044c: {OWN_INVENTORY}", (TextColor)NamedTextColor.GOLD)), new ComponentWrapper((Component)Component.text("\u0410\u0440\u0435\u043d\u0430: {ARENA}", (TextColor)NamedTextColor.GOLD)), new ComponentWrapper((Component)Component.text("\u0421\u0442\u0430\u0432\u043a\u0430 \u043d\u0430 \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u044b: {ITEM_BETTING}", (TextColor)NamedTextColor.GOLD)), new ComponentWrapper((Component)Component.text("\u0421\u0442\u0430\u0432\u043a\u0430: {BET}", (TextColor)NamedTextColor.GOLD))), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)0, (Map)Map.of())), 'c', Map.of("main", new ItemConfiguration(Material.CHEST, 1, new ComponentWrapper((Component)Component.text("\u0418\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u0442\u044c \u0441\u0432\u043e\u0439 \u0438\u043d\u0432\u0435\u043d\u0442\u0430\u0440\u044c", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u0421\u0432\u043e\u0439 \u0438\u043d\u0432\u0435\u043d\u0442\u0430\u0440\u044c: {OWN_INVENTORY}", (TextColor)NamedTextColor.GOLD))), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)0, (Map)Map.of()), "no_permission", new ItemConfiguration(Material.CHEST, 1, new ComponentWrapper((Component)Component.text("\u0418\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u0442\u044c \u0441\u0432\u043e\u0439 \u0438\u043d\u0432\u0435\u043d\u0442\u0430\u0440\u044c", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u0423 \u0432\u0430\u0441 \u043d\u0435 \u0434\u043e\u0441\u0442\u0430\u0442\u043e\u0447\u043d\u043e \u043f\u0440\u0430\u0432", (TextColor)NamedTextColor.RED))), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)0, (Map)Map.of())), 'b', Map.of("main", new ItemConfiguration(Material.DIAMOND, 1, new ComponentWrapper((Component)Component.text("\u0418\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u0442\u044c \u0441\u0442\u0430\u0432\u043a\u0438 \u043d\u0430 \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u044b", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u0421\u0442\u0430\u0432\u043a\u0438 \u043d\u0430 \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u044b: {ITEM_BETTING}", (TextColor)NamedTextColor.GOLD))), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)0, (Map)Map.of()), "no_permission", new ItemConfiguration(Material.DIAMOND, 1, new ComponentWrapper((Component)Component.text("\u0418\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u0442\u044c \u0441\u0442\u0430\u0432\u043a\u0438 \u043d\u0430 \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u044b", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u0423 \u0432\u0430\u0441 \u043d\u0435 \u0434\u043e\u0441\u0442\u0430\u0442\u043e\u0447\u043d\u043e \u043f\u0440\u0430\u0432", (TextColor)NamedTextColor.RED))), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)0, (Map)Map.of())), 'r', Map.of("main", new ItemConfiguration(Material.PAPER, 1, new ComponentWrapper((Component)Component.text("\u0412\u044b\u0431\u0440\u0430\u0442\u044c \u0430\u0440\u0435\u043d\u0443", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u0410\u0440\u0435\u043d\u0430: {ARENA}", (TextColor)NamedTextColor.GOLD))), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)0, (Map)Map.of()), "no_permission", new ItemConfiguration(Material.PAPER, 1, new ComponentWrapper((Component)Component.text("\u0412\u044b\u0431\u0440\u0430\u0442\u044c \u0430\u0440\u0435\u043d\u0443", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u0423 \u0432\u0430\u0441 \u043d\u0435 \u0434\u043e\u0441\u0442\u0430\u0442\u043e\u0447\u043d\u043e \u043f\u0440\u0430\u0432", (TextColor)NamedTextColor.RED))), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)0, (Map)Map.of())), 'k', Map.of("main", new ItemConfiguration(Material.DIAMOND_SWORD, 1, new ComponentWrapper((Component)Component.text("\u0412\u044b\u0431\u0440\u0430\u0442\u044c \u043a\u0438\u0442", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u041a\u0438\u0442: {KIT}", (TextColor)NamedTextColor.GOLD)), new ComponentWrapper((Component)Component.text("\u041f\u0430\u0440\u0430\u043c\u0435\u0442\u0440: {PARAMETER}", (TextColor)NamedTextColor.GOLD))), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)0, (Map)Map.of()), "no_permission", new ItemConfiguration(Material.DIAMOND_SWORD, 1, new ComponentWrapper((Component)Component.text("\u0412\u044b\u0431\u0440\u0430\u0442\u044c \u043a\u0438\u0442", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u0423 \u0432\u0430\u0441 \u043d\u0435 \u0434\u043e\u0441\u0442\u0430\u0442\u043e\u0447\u043d\u043e \u043f\u0440\u0430\u0432", (TextColor)NamedTextColor.RED))), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)0, (Map)Map.of())), 'p', Map.of("main", new ItemConfiguration(Material.FLINT_AND_STEEL, 1, new ComponentWrapper((Component)Component.text("\u0412\u044b\u0431\u0440\u0430\u0442\u044c \u043f\u0430\u0440\u0430\u043c\u0435\u0442\u0440", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u041f\u0430\u0440\u0430\u043c\u0435\u0442\u0440: {PARAMETER}", (TextColor)NamedTextColor.GOLD))), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)0, (Map)Map.of()))));
        this.arenas = new ExtendedMenuTemplate(new MenuTemplate("\u0412\u044b\u0431\u043e\u0440 \u0430\u0440\u0435\u043d\u044b", (List)Arrays.asList("1 . . . . . . . .", ". . . . . . . . .", ". . . . . . . . 2", ". . < . . . > . ."), (Map)Map.of(), (Map)Map.of()), Map.of('<', Map.of("main", new ItemConfiguration(Material.PAPER, 1, new ComponentWrapper((Component)Component.text("\u041d\u0430\u0437\u0430\u0434", (TextColor)NamedTextColor.GOLD)), (List)List.of(), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)0, (Map)Map.of())), '>', Map.of("main", new ItemConfiguration(Material.PAPER, 1, new ComponentWrapper((Component)Component.text("\u0412\u043f\u0435\u0440\u0435\u0434", (TextColor)NamedTextColor.GOLD)), (List)List.of(), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)0, (Map)Map.of()))));
        this.kits = new ExtendedMenuTemplate(new MenuTemplate("\u0412\u044b\u0431\u043e\u0440 \u043a\u0438\u0442\u0430", (List)Arrays.asList("1 . . . . . . . .", ". . . . . . . . .", ". . . . . . . . 2", ". . < . . . > . ."), (Map)Map.of(), (Map)Map.of()), Map.of('<', Map.of("main", new ItemConfiguration(Material.PAPER, 1, new ComponentWrapper((Component)Component.text("\u041d\u0430\u0437\u0430\u0434", (TextColor)NamedTextColor.GOLD)), (List)List.of(), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)0, (Map)Map.of())), '>', Map.of("main", new ItemConfiguration(Material.PAPER, 1, new ComponentWrapper((Component)Component.text("\u0412\u043f\u0435\u0440\u0435\u0434", (TextColor)NamedTextColor.GOLD)), (List)List.of(), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)0, (Map)Map.of()))));
        this.parameters = new ParameterConfiguration();
    }
    
    @Generated
    public ExtendedMenuTemplate getMain() {
        return this.main;
    }
    
    @Generated
    public ExtendedMenuTemplate getArenas() {
        return this.arenas;
    }
    
    @Generated
    public ExtendedMenuTemplate getKits() {
        return this.kits;
    }
    
    @Generated
    public ParameterConfiguration getParameters() {
        return this.parameters;
    }
    
    @Generated
    public void setMain(final ExtendedMenuTemplate main) {
        this.main = main;
    }
    
    @Generated
    public void setArenas(final ExtendedMenuTemplate arenas) {
        this.arenas = arenas;
    }
    
    @Generated
    public void setKits(final ExtendedMenuTemplate kits) {
        this.kits = kits;
    }
    
    @Generated
    public void setParameters(final ParameterConfiguration parameters) {
        this.parameters = parameters;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof DuelsMenuConfiguration)) {
            return false;
        }
        final DuelsMenuConfiguration other = (DuelsMenuConfiguration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$main = this.getMain();
        final Object other$main = other.getMain();
        Label_0065: {
            if (this$main == null) {
                if (other$main == null) {
                    break Label_0065;
                }
            }
            else if (this$main.equals(other$main)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$arenas = this.getArenas();
        final Object other$arenas = other.getArenas();
        Label_0102: {
            if (this$arenas == null) {
                if (other$arenas == null) {
                    break Label_0102;
                }
            }
            else if (this$arenas.equals(other$arenas)) {
                break Label_0102;
            }
            return false;
        }
        final Object this$kits = this.getKits();
        final Object other$kits = other.getKits();
        Label_0139: {
            if (this$kits == null) {
                if (other$kits == null) {
                    break Label_0139;
                }
            }
            else if (this$kits.equals(other$kits)) {
                break Label_0139;
            }
            return false;
        }
        final Object this$parameters = this.getParameters();
        final Object other$parameters = other.getParameters();
        if (this$parameters == null) {
            if (other$parameters == null) {
                return true;
            }
        }
        else if (this$parameters.equals(other$parameters)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof DuelsMenuConfiguration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $main = this.getMain();
        result = result * 59 + (($main == null) ? 43 : $main.hashCode());
        final Object $arenas = this.getArenas();
        result = result * 59 + (($arenas == null) ? 43 : $arenas.hashCode());
        final Object $kits = this.getKits();
        result = result * 59 + (($kits == null) ? 43 : $kits.hashCode());
        final Object $parameters = this.getParameters();
        result = result * 59 + (($parameters == null) ? 43 : $parameters.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "DuelsMenuConfiguration(main=" + String.valueOf(this.getMain()) + ", arenas=" + String.valueOf(this.getArenas()) + ", kits=" + String.valueOf(this.getKits()) + ", parameters=" + String.valueOf(this.getParameters());
    }
}
