// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmission.config;

import lombok.Generated;
import org.bukkit.entity.EntityType;
import org.bukkit.Material;
import ru.elementcraft.commons.java.JavaItemConfigurationBuilder;
import java.util.HashMap;
import java.util.List;
import java.util.Collections;
import java.util.Arrays;
import java.util.Map;
import ru.elementcraft.commons.paper.configuration.configurate.type.MenuTemplate;
import ru.elementcraft.commons.universal.configuration.configurate.type.MariaDBConfiguration;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class Configuration
{
    private MariaDBConfiguration mariadb;
    private boolean enableMultiAccountProtection;
    private MenuTemplate menu;
    private Map<Integer, MissionConfiguration> missions;
    private MessagesConfiguration messages;
    
    @Generated
    public Configuration() {
        this.mariadb = new MariaDBConfiguration();
        this.enableMultiAccountProtection = true;
        this.menu = new MenuTemplate("Missions", (List)Arrays.asList(". . . . . . . . .", ". . . . . . . . .", ". . 1 2 3 4 5 . .", ". . . . . . . . .", ". . . . . . . . .", ". . . . . . . . ."), (Map)Collections.emptyMap(), (Map)Collections.emptyMap(), (Map)Collections.emptyMap());
        this.missions = new HashMap<Integer, MissionConfiguration>();
        for (int i = 1; i <= 5; ++i) {
            this.missions.put(i, new MissionConfiguration(new JavaItemConfigurationBuilder().setMaterial(Material.PAPER).setDisplayName("\u041c\u0438\u0441\u0441\u0438\u044f " + i).setLore((List)List.of("\u041c\u0438\u0441\u0441\u0438\u044f \u0437\u0430\u0431\u043b\u043e\u043a\u0438\u0440\u043e\u0432\u0430\u043d\u0430!")).build(), new JavaItemConfigurationBuilder().setMaterial(Material.CACTUS).setDisplayName("\u041c\u0438\u0441\u0441\u0438\u044f " + i).setLore((List)List.of("\u041c\u0438\u0441\u0441\u0438\u044f \u0443\u0436\u0435 \u0432\u044b\u043f\u043e\u043b\u043d\u0435\u043d\u0430!")).build(), new JavaItemConfigurationBuilder().setMaterial(Material.DIAMOND).setDisplayName("\u041c\u0438\u0441\u0441\u0438\u044f " + i).setLore((List)Arrays.asList("\u041c\u0438\u0441\u0441\u0438\u044f \u0430\u043a\u0442\u0438\u0432\u043d\u0430!", "\u041f\u0440\u0438\u043d\u0435\u0441\u0438\u0442\u0435 " + (i + i) + " \u043a\u0430\u0440\u0442\u043e\u0448\u043a\u0438 \u0438 " + (i + i + 2) + " \u043c\u043e\u0440\u043a\u043e\u0432\u043a\u0438!", "\u0410 \u0442\u0430\u043a \u0436\u0435 \u0443\u0431\u0435\u0439\u0442\u0435 10 \u041a\u0440\u0438\u043f\u0435\u0440\u043e\u0432! \u0423\u0436\u0435 \u0443\u0431\u0438\u0442\u043e: %creeper_kills%", "\u0418 \u0435\u0449\u0435 \u0443\u0431\u0435\u0439\u0442\u0435 5 \u041a\u043e\u0440\u043e\u0432 \u043c\u0430\u0433\u0438\u0435\u0439! \u0423\u0436\u0435 \u0443\u0431\u0438\u0442\u043e: %cow_magic_kills%", "\u041e \u0438 \u0434\u0430, \u0443\u0431\u0435\u0439\u0442\u0435 \u0435\u0449\u0435 \u043b\u044e\u0431\u044b\u0445 2 \u043c\u043e\u0431\u043e\u0432 \u043c\u0430\u0433\u0438\u0435\u0439! \u0423\u0436\u0435 \u0443\u0431\u0438\u0442\u043e: %all_magic_kills%", "\u041a\u043b\u0438\u043a\u043d\u0438\u0442\u0435 \u0434\u043b\u044f \u0437\u0430\u0432\u0435\u0440\u0448\u0435\u043d\u0438\u0438 \u043c\u0438\u0441\u0441\u0438\u0438!")).build(), new MissionCondition(Arrays.asList(new WrappedItemConfiguration(new JavaItemConfigurationBuilder().setMaterial(Material.POTATO).setAmount(i + i).build(), true), new WrappedItemConfiguration(new JavaItemConfigurationBuilder().setMaterial(Material.CARROT).setAmount(i + i + 2).build(), false)), Map.of(EntityType.CREEPER, 10), Map.of(EntityType.COW, 5), -1, -1, 2, -1), new MissionRewards((Map<String, List<String>>)Map.of("default", List.of("bc %player% \u043f\u043e\u043b\u0443\u0447\u0438\u043b \u043d\u0430\u0433\u0440\u0430\u0434\u0443 \u0433\u0440\u0443\u043f\u043f\u044b default \u0432\u044b\u043f\u043e\u043b\u043d\u0438\u0432 \u043c\u0438\u0441\u0441\u0438\u044e " + i), "vip", List.of("bc %player% \u043f\u043e\u043b\u0443\u0447\u0438\u043b \u043d\u0430\u0433\u0440\u0430\u0434\u0443 \u0433\u0440\u0443\u043f\u043f\u044b vip \u0432\u044b\u043f\u043e\u043b\u043d\u0438\u0432 \u043c\u0438\u0441\u0441\u0438\u044e " + i), "admin", List.of("bc %player% \u043f\u043e\u043b\u0443\u0447\u0438\u043b \u043d\u0430\u0433\u0440\u0430\u0434\u0443 \u0433\u0440\u0443\u043f\u043f\u044b admin \u0432\u044b\u043f\u043e\u043b\u043d\u0438\u0432 \u043c\u0438\u0441\u0441\u0438\u044e " + i)))));
        }
        this.messages = new MessagesConfiguration();
    }
    
    @Generated
    public MariaDBConfiguration getMariadb() {
        return this.mariadb;
    }
    
    @Generated
    public boolean isEnableMultiAccountProtection() {
        return this.enableMultiAccountProtection;
    }
    
    @Generated
    public MenuTemplate getMenu() {
        return this.menu;
    }
    
    @Generated
    public Map<Integer, MissionConfiguration> getMissions() {
        return this.missions;
    }
    
    @Generated
    public MessagesConfiguration getMessages() {
        return this.messages;
    }
    
    @Generated
    public void setMariadb(final MariaDBConfiguration mariadb) {
        this.mariadb = mariadb;
    }
    
    @Generated
    public void setEnableMultiAccountProtection(final boolean enableMultiAccountProtection) {
        this.enableMultiAccountProtection = enableMultiAccountProtection;
    }
    
    @Generated
    public void setMenu(final MenuTemplate menu) {
        this.menu = menu;
    }
    
    @Generated
    public void setMissions(final Map<Integer, MissionConfiguration> missions) {
        this.missions = missions;
    }
    
    @Generated
    public void setMessages(final MessagesConfiguration messages) {
        this.messages = messages;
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
        if (this.isEnableMultiAccountProtection() != other.isEnableMultiAccountProtection()) {
            return false;
        }
        final Object this$mariadb = this.getMariadb();
        final Object other$mariadb = other.getMariadb();
        Label_0078: {
            if (this$mariadb == null) {
                if (other$mariadb == null) {
                    break Label_0078;
                }
            }
            else if (this$mariadb.equals(other$mariadb)) {
                break Label_0078;
            }
            return false;
        }
        final Object this$menu = this.getMenu();
        final Object other$menu = other.getMenu();
        Label_0115: {
            if (this$menu == null) {
                if (other$menu == null) {
                    break Label_0115;
                }
            }
            else if (this$menu.equals(other$menu)) {
                break Label_0115;
            }
            return false;
        }
        final Object this$missions = this.getMissions();
        final Object other$missions = other.getMissions();
        Label_0152: {
            if (this$missions == null) {
                if (other$missions == null) {
                    break Label_0152;
                }
            }
            else if (this$missions.equals(other$missions)) {
                break Label_0152;
            }
            return false;
        }
        final Object this$messages = this.getMessages();
        final Object other$messages = other.getMessages();
        if (this$messages == null) {
            if (other$messages == null) {
                return true;
            }
        }
        else if (this$messages.equals(other$messages)) {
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
        result = result * 59 + (this.isEnableMultiAccountProtection() ? 79 : 97);
        final Object $mariadb = this.getMariadb();
        result = result * 59 + (($mariadb == null) ? 43 : $mariadb.hashCode());
        final Object $menu = this.getMenu();
        result = result * 59 + (($menu == null) ? 43 : $menu.hashCode());
        final Object $missions = this.getMissions();
        result = result * 59 + (($missions == null) ? 43 : $missions.hashCode());
        final Object $messages = this.getMessages();
        result = result * 59 + (($messages == null) ? 43 : $messages.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "Configuration(mariadb=" + String.valueOf(this.getMariadb()) + ", enableMultiAccountProtection=" + this.isEnableMultiAccountProtection() + ", menu=" + String.valueOf(this.getMenu()) + ", missions=" + String.valueOf(this.getMissions()) + ", messages=" + String.valueOf(this.getMessages());
    }
}
