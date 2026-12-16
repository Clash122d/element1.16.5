// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtestdonate.config;

import lombok.Generated;
import ru.elementcraft.commons.paper.configuration.configurate.type.LegacyTitleConfiguration;
import java.time.Duration;
import java.util.Set;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import org.bukkit.inventory.ItemFlag;
import java.util.List;
import org.bukkit.Material;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import java.util.HashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class DonateConfiguration
{
    private Map<String, GroupConfiguration> groups;
    private long additionTestTime;
    private long testingInformCooldown;
    private boolean enableBuyInform;
    private long buyingInformCooldown;
    private int maxBuyInformCount;
    
    @Generated
    public DonateConfiguration() {
        (this.groups = new HashMap<String, GroupConfiguration>()).put("helper", new GroupConfiguration(new ComponentWrapper((Component)Component.text("\u0425\u0435\u043b\u043f\u0435\u0440", (TextColor)NamedTextColor.GOLD)), new ItemConfiguration(Material.GOLD_INGOT, 1, new ComponentWrapper((Component)Component.text("{PLAYER} \u0425\u0435\u043b\u043f\u0435\u0440", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u041a\u043b\u0438\u043a\u043d\u0438\u0442\u0435 \u0447\u0442\u043e\u0431\u044b \u043f\u0440\u043e\u0442\u0435\u0441\u0442\u0438\u0440\u043e\u0432\u0430\u0442\u044c \u0434\u043e\u043d\u0430\u0442 \u043d\u0430 {TIME}", (TextColor)NamedTextColor.GOLD))), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of()), new ItemConfiguration(Material.GOLD_INGOT, 1, new ComponentWrapper((Component)Component.text("{PLAYER} \u0425\u0435\u043b\u043f\u0435\u0440", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u0412\u0430\u0448\u0430 \u043f\u0440\u0438\u0432\u0438\u043b\u0435\u0433\u0438\u044f \u043f\u0440\u0435\u0432\u044b\u0448\u0430\u0435\u0442 \u044d\u0442\u043e\u0442 \u0434\u043e\u043d\u0430\u0442!", (TextColor)NamedTextColor.GOLD))), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of()), List.of("essentials.kit.helper"), Set.of("/kit", "/kits"), 300000L, new ComponentWrapper((Component)Component.text("\u0422\u0435\u0441\u0442\u0438\u0440\u043e\u0432\u0430\u043d\u0438\u0435 \u0434\u043e\u043d\u0430\u0442\u0430 \u0425\u0435\u043b\u043f\u0435\u0440 \u043f\u043e\u0434\u043e\u0448\u043b\u043e \u043a \u043a\u043e\u043d\u0446\u0443!", (TextColor)NamedTextColor.GOLD)), new LegacyTitleConfiguration(Boolean.valueOf(true), new ComponentWrapper((Component)Component.text("\u0422\u0435\u0441\u0442\u0438\u0440\u043e\u0432\u0430\u043d\u0438\u0435 \u0434\u043e\u043d\u0430\u0442\u0430 \u043f\u043e\u0434\u043e\u0448\u043b\u043e \u043a \u043a\u043e\u043d\u0446\u0443!")), new ComponentWrapper((Component)Component.text("\u0425\u0435\u043b\u043f\u0435\u0440")), new LegacyTitleConfiguration.Times(Duration.ofMillis(10L), Duration.ofSeconds(3L), Duration.ofMillis(20L)))));
        this.groups.put("admin", new GroupConfiguration(new ComponentWrapper((Component)Component.text("\u0410\u0434\u043c\u0438\u043d", (TextColor)NamedTextColor.GOLD)), new ItemConfiguration(Material.DIAMOND, 1, new ComponentWrapper((Component)Component.text("{PLAYER} \u0410\u0434\u043c\u0438\u043d", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u041a\u043b\u0438\u043a\u043d\u0438\u0442\u0435 \u0447\u0442\u043e\u0431\u044b \u043f\u0440\u043e\u0442\u0435\u0441\u0442\u0438\u0440\u043e\u0432\u0430\u0442\u044c \u0434\u043e\u043d\u0430\u0442 {TIME}", (TextColor)NamedTextColor.GOLD))), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of()), new ItemConfiguration(Material.DIAMOND, 1, new ComponentWrapper((Component)Component.text("{PLAYER} \u0410\u0434\u043c\u0438\u043d", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u0412\u0430\u0448\u0430 \u043f\u0440\u0438\u0432\u0438\u043b\u0435\u0433\u0438\u044f \u043f\u0440\u0435\u0432\u044b\u0448\u0430\u0435\u0442 \u044d\u0442\u043e\u0442 \u0434\u043e\u043d\u0430\u0442!", (TextColor)NamedTextColor.GOLD))), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of()), List.of("essentials.kit.admin"), Set.of("/kit", "/kits"), 300000L, new ComponentWrapper((Component)Component.text("\u0422\u0435\u0441\u0442\u0438\u0440\u043e\u0432\u0430\u043d\u0438\u0435 \u0434\u043e\u043d\u0430\u0442\u0430 \u0410\u0434\u043c\u0438\u043d \u043f\u043e\u0434\u043e\u0448\u043b\u043e \u043a \u043a\u043e\u043d\u0446\u0443!", (TextColor)NamedTextColor.GOLD)), new LegacyTitleConfiguration(Boolean.valueOf(true), new ComponentWrapper((Component)Component.text("\u0422\u0435\u0441\u0442\u0438\u0440\u043e\u0432\u0430\u043d\u0438\u0435 \u0434\u043e\u043d\u0430\u0442\u0430 \u043f\u043e\u0434\u043e\u0448\u043b\u043e \u043a \u043a\u043e\u043d\u0446\u0443!")), new ComponentWrapper((Component)Component.text("\u0410\u0434\u043c\u0438\u043d")), new LegacyTitleConfiguration.Times(Duration.ofMillis(10L), Duration.ofSeconds(3L), Duration.ofMillis(20L)))));
        this.additionTestTime = 300000L;
        this.testingInformCooldown = 30000L;
        this.enableBuyInform = true;
        this.buyingInformCooldown = 30000L;
        this.maxBuyInformCount = 3;
    }
    
    @Generated
    public Map<String, GroupConfiguration> getGroups() {
        return this.groups;
    }
    
    @Generated
    public long getAdditionTestTime() {
        return this.additionTestTime;
    }
    
    @Generated
    public long getTestingInformCooldown() {
        return this.testingInformCooldown;
    }
    
    @Generated
    public boolean isEnableBuyInform() {
        return this.enableBuyInform;
    }
    
    @Generated
    public long getBuyingInformCooldown() {
        return this.buyingInformCooldown;
    }
    
    @Generated
    public int getMaxBuyInformCount() {
        return this.maxBuyInformCount;
    }
    
    @Generated
    public void setGroups(final Map<String, GroupConfiguration> groups) {
        this.groups = groups;
    }
    
    @Generated
    public void setAdditionTestTime(final long additionTestTime) {
        this.additionTestTime = additionTestTime;
    }
    
    @Generated
    public void setTestingInformCooldown(final long testingInformCooldown) {
        this.testingInformCooldown = testingInformCooldown;
    }
    
    @Generated
    public void setEnableBuyInform(final boolean enableBuyInform) {
        this.enableBuyInform = enableBuyInform;
    }
    
    @Generated
    public void setBuyingInformCooldown(final long buyingInformCooldown) {
        this.buyingInformCooldown = buyingInformCooldown;
    }
    
    @Generated
    public void setMaxBuyInformCount(final int maxBuyInformCount) {
        this.maxBuyInformCount = maxBuyInformCount;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof DonateConfiguration)) {
            return false;
        }
        final DonateConfiguration other = (DonateConfiguration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getAdditionTestTime() != other.getAdditionTestTime()) {
            return false;
        }
        if (this.getTestingInformCooldown() != other.getTestingInformCooldown()) {
            return false;
        }
        if (this.isEnableBuyInform() != other.isEnableBuyInform()) {
            return false;
        }
        if (this.getBuyingInformCooldown() != other.getBuyingInformCooldown()) {
            return false;
        }
        if (this.getMaxBuyInformCount() != other.getMaxBuyInformCount()) {
            return false;
        }
        final Object this$groups = this.getGroups();
        final Object other$groups = other.getGroups();
        if (this$groups == null) {
            if (other$groups == null) {
                return true;
            }
        }
        else if (this$groups.equals(other$groups)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof DonateConfiguration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final long $additionTestTime = this.getAdditionTestTime();
        result = result * 59 + (int)($additionTestTime >>> 32 ^ $additionTestTime);
        final long $testingInformCooldown = this.getTestingInformCooldown();
        result = result * 59 + (int)($testingInformCooldown >>> 32 ^ $testingInformCooldown);
        result = result * 59 + (this.isEnableBuyInform() ? 79 : 97);
        final long $buyingInformCooldown = this.getBuyingInformCooldown();
        result = result * 59 + (int)($buyingInformCooldown >>> 32 ^ $buyingInformCooldown);
        result = result * 59 + this.getMaxBuyInformCount();
        final Object $groups = this.getGroups();
        result = result * 59 + (($groups == null) ? 43 : $groups.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "DonateConfiguration(groups=" + String.valueOf(this.getGroups()) + ", additionTestTime=" + this.getAdditionTestTime() + ", testingInformCooldown=" + this.getTestingInformCooldown() + ", enableBuyInform=" + this.isEnableBuyInform() + ", buyingInformCooldown=" + this.getBuyingInformCooldown() + ", maxBuyInformCount=" + this.getMaxBuyInformCount();
    }
}
