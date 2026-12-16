// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementdummy.config;

import lombok.Generated;
import java.util.Map;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;
import java.util.List;
import org.bukkit.Material;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import java.util.Set;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import org.bukkit.entity.EntityType;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class Configuration
{
    private MessagesConfiguration messages;
    private ComponentWrapper npcName;
    private ComponentWrapper dpsInfo;
    private ComponentWrapper damageHolo;
    private EntityType entityType;
    private long maxDpsHoloTime;
    private ItemConfiguration item;
    private Set<String> allowedWorlds;
    
    @Generated
    public Configuration() {
        this.messages = new MessagesConfiguration();
        this.npcName = new ComponentWrapper((Component)Component.text("\u041c\u0430\u043d\u0435\u043a\u0435\u043d", (TextColor)NamedTextColor.GOLD));
        this.dpsInfo = new ComponentWrapper((Component)Component.text("\u0414\u041f\u0421: {DPS}", (TextColor)NamedTextColor.RED));
        this.damageHolo = new ComponentWrapper((Component)Component.text("{DAMAGE}", (TextColor)NamedTextColor.RED));
        this.entityType = EntityType.EVOKER;
        this.maxDpsHoloTime = 10000L;
        this.item = new ItemConfiguration(Material.ARMOR_STAND, 1, new ComponentWrapper((Component)Component.text("\u0414\u041f\u0421 \u041c\u0430\u043d\u0435\u043a\u0435\u043d", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u041a\u043b\u0438\u043a\u043d\u0438\u0442\u0435 \u041f\u041a\u041c \u0447\u0442\u043e\u0431\u044b \u0440\u0430\u0437\u043c\u0435\u0441\u0442\u0438\u0442\u044c \u043c\u0430\u043d\u0435\u043a\u0435\u043d.", (TextColor)NamedTextColor.GOLD)), new ComponentWrapper((Component)Component.text("\u0414\u043b\u044f \u0443\u0434\u0430\u043b\u0435\u043d\u0438\u044f \u043c\u0430\u043d\u0435\u043a\u0435\u043d\u0430 \u043a\u043b\u0438\u043a\u043d\u0438\u0442\u0435 \u043f\u043e \u043c\u0430\u043d\u0435\u043a\u0435\u043d\u0443 \u043b\u044e\u0431\u043e\u0439 \u043c\u043e\u0442\u044b\u0433\u043e\u0439.", (TextColor)NamedTextColor.GOLD))), (Set)Set.of(ItemFlag.values()), (Map)Map.of(Enchantment.DURABILITY, 1), (String)null, (Short)0, (Map)Map.of());
        this.allowedWorlds = Set.of("world");
    }
    
    @Generated
    public MessagesConfiguration getMessages() {
        return this.messages;
    }
    
    @Generated
    public ComponentWrapper getNpcName() {
        return this.npcName;
    }
    
    @Generated
    public ComponentWrapper getDpsInfo() {
        return this.dpsInfo;
    }
    
    @Generated
    public ComponentWrapper getDamageHolo() {
        return this.damageHolo;
    }
    
    @Generated
    public EntityType getEntityType() {
        return this.entityType;
    }
    
    @Generated
    public long getMaxDpsHoloTime() {
        return this.maxDpsHoloTime;
    }
    
    @Generated
    public ItemConfiguration getItem() {
        return this.item;
    }
    
    @Generated
    public Set<String> getAllowedWorlds() {
        return this.allowedWorlds;
    }
    
    @Generated
    public void setMessages(final MessagesConfiguration messages) {
        this.messages = messages;
    }
    
    @Generated
    public void setNpcName(final ComponentWrapper npcName) {
        this.npcName = npcName;
    }
    
    @Generated
    public void setDpsInfo(final ComponentWrapper dpsInfo) {
        this.dpsInfo = dpsInfo;
    }
    
    @Generated
    public void setDamageHolo(final ComponentWrapper damageHolo) {
        this.damageHolo = damageHolo;
    }
    
    @Generated
    public void setEntityType(final EntityType entityType) {
        this.entityType = entityType;
    }
    
    @Generated
    public void setMaxDpsHoloTime(final long maxDpsHoloTime) {
        this.maxDpsHoloTime = maxDpsHoloTime;
    }
    
    @Generated
    public void setItem(final ItemConfiguration item) {
        this.item = item;
    }
    
    @Generated
    public void setAllowedWorlds(final Set<String> allowedWorlds) {
        this.allowedWorlds = allowedWorlds;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Configuration)) {
            return false;
        }
        final Configuration other = (Configuration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getMaxDpsHoloTime() != other.getMaxDpsHoloTime()) {
            return false;
        }
        final Object this$messages = this.getMessages();
        final Object other$messages = other.getMessages();
        Label_0079: {
            if (this$messages == null) {
                if (other$messages == null) {
                    break Label_0079;
                }
            }
            else if (this$messages.equals(other$messages)) {
                break Label_0079;
            }
            return false;
        }
        final Object this$npcName = this.getNpcName();
        final Object other$npcName = other.getNpcName();
        Label_0116: {
            if (this$npcName == null) {
                if (other$npcName == null) {
                    break Label_0116;
                }
            }
            else if (this$npcName.equals(other$npcName)) {
                break Label_0116;
            }
            return false;
        }
        final Object this$dpsInfo = this.getDpsInfo();
        final Object other$dpsInfo = other.getDpsInfo();
        Label_0153: {
            if (this$dpsInfo == null) {
                if (other$dpsInfo == null) {
                    break Label_0153;
                }
            }
            else if (this$dpsInfo.equals(other$dpsInfo)) {
                break Label_0153;
            }
            return false;
        }
        final Object this$damageHolo = this.getDamageHolo();
        final Object other$damageHolo = other.getDamageHolo();
        Label_0190: {
            if (this$damageHolo == null) {
                if (other$damageHolo == null) {
                    break Label_0190;
                }
            }
            else if (this$damageHolo.equals(other$damageHolo)) {
                break Label_0190;
            }
            return false;
        }
        final Object this$entityType = this.getEntityType();
        final Object other$entityType = other.getEntityType();
        Label_0227: {
            if (this$entityType == null) {
                if (other$entityType == null) {
                    break Label_0227;
                }
            }
            else if (this$entityType.equals(other$entityType)) {
                break Label_0227;
            }
            return false;
        }
        final Object this$item = this.getItem();
        final Object other$item = other.getItem();
        Label_0264: {
            if (this$item == null) {
                if (other$item == null) {
                    break Label_0264;
                }
            }
            else if (this$item.equals(other$item)) {
                break Label_0264;
            }
            return false;
        }
        final Object this$allowedWorlds = this.getAllowedWorlds();
        final Object other$allowedWorlds = other.getAllowedWorlds();
        if (this$allowedWorlds == null) {
            if (other$allowedWorlds == null) {
                return true;
            }
        }
        else if (this$allowedWorlds.equals(other$allowedWorlds)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof Configuration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final long $maxDpsHoloTime = this.getMaxDpsHoloTime();
        result = result * 59 + (int)($maxDpsHoloTime >>> 32 ^ $maxDpsHoloTime);
        final Object $messages = this.getMessages();
        result = result * 59 + (($messages == null) ? 43 : $messages.hashCode());
        final Object $npcName = this.getNpcName();
        result = result * 59 + (($npcName == null) ? 43 : $npcName.hashCode());
        final Object $dpsInfo = this.getDpsInfo();
        result = result * 59 + (($dpsInfo == null) ? 43 : $dpsInfo.hashCode());
        final Object $damageHolo = this.getDamageHolo();
        result = result * 59 + (($damageHolo == null) ? 43 : $damageHolo.hashCode());
        final Object $entityType = this.getEntityType();
        result = result * 59 + (($entityType == null) ? 43 : $entityType.hashCode());
        final Object $item = this.getItem();
        result = result * 59 + (($item == null) ? 43 : $item.hashCode());
        final Object $allowedWorlds = this.getAllowedWorlds();
        result = result * 59 + (($allowedWorlds == null) ? 43 : $allowedWorlds.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "Configuration(messages=" + String.valueOf(this.getMessages()) + ", npcName=" + String.valueOf(this.getNpcName()) + ", dpsInfo=" + String.valueOf(this.getDpsInfo()) + ", damageHolo=" + String.valueOf(this.getDamageHolo()) + ", entityType=" + String.valueOf(this.getEntityType()) + ", maxDpsHoloTime=" + this.getMaxDpsHoloTime() + ", item=" + String.valueOf(this.getItem()) + ", allowedWorlds=" + String.valueOf(this.getAllowedWorlds());
    }
}
