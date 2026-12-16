// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementgift.config;

import lombok.Generated;
import ru.elementcraft.commons.paper.configuration.configurate.type.MenuTemplate;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import java.util.Set;
import org.bukkit.inventory.ItemFlag;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class GiftsConfiguration
{
    private Map<String, GiftConfiguration> gifts;
    
    @Generated
    public GiftsConfiguration() {
        this.gifts = Map.of("diamond", new GiftConfiguration(new MenuTemplate("\u041f\u043e\u0434\u0430\u0440\u043e\u043a", (List)List.of(". . . . . . . . .", ". . . . i . . . .", ". . . . . . . . ."), (Map)Map.of(), (Map)Map.of('i', new ItemConfiguration(Material.DIAMOND, 1, new ComponentWrapper((Component)Component.text("\u041f\u043e\u043b\u0443\u0447\u0438\u0442\u044c \u043f\u043e\u0434\u0430\u0440\u043e\u043a", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u0412\u044b \u043f\u043e\u043b\u0443\u0447\u0438\u0442\u0435 \u044d\u043b\u0435\u043c\u0435\u043d\u0442\u043e\u0432 {ELEMENTS}", (TextColor)NamedTextColor.GOLD)), new ComponentWrapper((Component)Component.text("\u0412\u044b \u043f\u043e\u043b\u0443\u0447\u0438\u0442\u0435 \u0438\u0442\u0435\u043c\u043e\u0432 \u0432 \u0448\u0430\u043b\u043a\u0435\u0440\u0435 {ITEMS}", (TextColor)NamedTextColor.GOLD))), (Set)Set.of(ItemFlag.values()), (Map)Map.of(), (String)null, (Short)0, (Map)Map.of()))), new ItemConfiguration(Material.BARRIER, 1, new ComponentWrapper((Component)Component.text("\u041e\u0441\u0432\u043e\u0431\u043e\u0434\u0438\u0442\u0435 \u0438\u043d\u0432\u0435\u043d\u0442\u0430\u0440\u044c", (TextColor)NamedTextColor.GOLD)), (List)List.of(), (Set)Set.of(ItemFlag.values()), (Map)Map.of(), (String)null, (Short)0, (Map)Map.of()), List.of("bc {PLAYER} gave {ELEMENTS}"), new ItemConfiguration(Material.BLACK_SHULKER_BOX, 1, new ComponentWrapper((Component)Component.text("\u041f\u043e\u0434\u0430\u0440\u043e\u043a", (TextColor)NamedTextColor.GOLD)), (List)List.of(), (Set)Set.of(ItemFlag.values()), (Map)Map.of(), (String)null, (Short)0, (Map)Map.of()), new ComponentWrapper((Component)Component.text("\u041f\u043e\u0434\u0430\u0440\u043e\u043a \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u043f\u043e\u043b\u0443\u0447\u0435\u043d!", (TextColor)NamedTextColor.GREEN)), new ComponentWrapper((Component)Component.text("\u041f\u043e\u0434\u0430\u0440\u043e\u043a \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u043f\u043e\u043b\u0443\u0447\u0435\u043d, \u043e\u0434\u043d\u0430\u043a\u043e \u0448\u0430\u043b\u043a\u0435\u0440 \u0431\u044b\u043b \u0434\u0440\u043e\u043f\u043d\u0443\u0442 \u043d\u0430 \u0437\u0435\u043c\u043b\u044e \u0438\u0437-\u0437\u0430 \u0442\u043e\u0433\u043e \u0447\u0442\u043e \u0432 \u0438\u043d\u0432\u0435\u043d\u0442\u0430\u0440\u0435 \u043d\u0435 \u0445\u0432\u0430\u0442\u0430\u0435\u0442 \u0441\u0432\u043e\u0431\u043e\u0434\u043d\u043e\u0433\u043e \u043c\u0435\u0441\u0442\u0430.", (TextColor)NamedTextColor.GREEN))), "emerald", new GiftConfiguration(new MenuTemplate("\u041f\u043e\u0434\u0430\u0440\u043e\u043a", (List)List.of(". . . . . . . . .", ". . . . i . . . .", ". . . . . . . . ."), (Map)Map.of(), (Map)Map.of('i', new ItemConfiguration(Material.DIAMOND, 1, new ComponentWrapper((Component)Component.text("\u041f\u043e\u043b\u0443\u0447\u0438\u0442\u044c \u043f\u043e\u0434\u0430\u0440\u043e\u043a", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u0412\u044b \u043f\u043e\u043b\u0443\u0447\u0438\u0442\u0435 \u044d\u043b\u0435\u043c\u0435\u043d\u0442\u043e\u0432 {ELEMENTS}", (TextColor)NamedTextColor.GOLD)), new ComponentWrapper((Component)Component.text("\u0412\u044b \u043f\u043e\u043b\u0443\u0447\u0438\u0442\u0435 \u0438\u0442\u0435\u043c\u043e\u0432 \u0432 \u0448\u0430\u043b\u043a\u0435\u0440\u0435 {ITEMS}", (TextColor)NamedTextColor.GOLD))), (Set)Set.of(ItemFlag.values()), (Map)Map.of(), (String)null, (Short)0, (Map)Map.of()))), new ItemConfiguration(Material.BARRIER, 1, new ComponentWrapper((Component)Component.text("\u041e\u0441\u0432\u043e\u0431\u043e\u0434\u0438\u0442\u0435 \u0438\u043d\u0432\u0435\u043d\u0442\u0430\u0440\u044c", (TextColor)NamedTextColor.GOLD)), (List)List.of(), (Set)Set.of(ItemFlag.values()), (Map)Map.of(), (String)null, (Short)0, (Map)Map.of()), List.of("bc {PLAYER} gave {ELEMENTS}"), new ItemConfiguration(Material.BLACK_SHULKER_BOX, 1, new ComponentWrapper((Component)Component.text("\u041f\u043e\u0434\u0430\u0440\u043e\u043a", (TextColor)NamedTextColor.GOLD)), (List)List.of(), (Set)Set.of(ItemFlag.values()), (Map)Map.of(), (String)null, (Short)0, (Map)Map.of()), new ComponentWrapper((Component)Component.text("\u041f\u043e\u0434\u0430\u0440\u043e\u043a \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u043f\u043e\u043b\u0443\u0447\u0435\u043d!", (TextColor)NamedTextColor.GREEN)), new ComponentWrapper((Component)Component.text("\u041f\u043e\u0434\u0430\u0440\u043e\u043a \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u043f\u043e\u043b\u0443\u0447\u0435\u043d, \u043e\u0434\u043d\u0430\u043a\u043e \u0448\u0430\u043b\u043a\u0435\u0440 \u0431\u044b\u043b \u0434\u0440\u043e\u043f\u043d\u0443\u0442 \u043d\u0430 \u0437\u0435\u043c\u043b\u044e \u0438\u0437-\u0437\u0430 \u0442\u043e\u0433\u043e \u0447\u0442\u043e \u0432 \u0438\u043d\u0432\u0435\u043d\u0442\u0430\u0440\u0435 \u043d\u0435 \u0445\u0432\u0430\u0442\u0430\u0435\u0442 \u0441\u0432\u043e\u0431\u043e\u0434\u043d\u043e\u0433\u043e \u043c\u0435\u0441\u0442\u0430.", (TextColor)NamedTextColor.GREEN))));
    }
    
    @Generated
    public Map<String, GiftConfiguration> getGifts() {
        return this.gifts;
    }
    
    @Generated
    public void setGifts(final Map<String, GiftConfiguration> gifts) {
        this.gifts = gifts;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof GiftsConfiguration)) {
            return false;
        }
        final GiftsConfiguration other = (GiftsConfiguration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$gifts = this.getGifts();
        final Object other$gifts = other.getGifts();
        if (this$gifts == null) {
            if (other$gifts == null) {
                return true;
            }
        }
        else if (this$gifts.equals(other$gifts)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof GiftsConfiguration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $gifts = this.getGifts();
        result = result * 59 + (($gifts == null) ? 43 : $gifts.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "GiftsConfiguration(gifts=" + String.valueOf(this.getGifts());
    }
}
