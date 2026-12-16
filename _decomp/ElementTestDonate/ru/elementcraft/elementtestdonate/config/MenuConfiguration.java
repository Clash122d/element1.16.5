// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtestdonate.config;

import lombok.Generated;
import java.util.Set;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import org.bukkit.inventory.ItemFlag;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.paper.configuration.configurate.type.MenuTemplate;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class MenuConfiguration
{
    private AdvancedMenuTemplate mainPage;
    private MenuTemplate choosePage;
    private MenuTemplate groupListPage;
    private Map<Character, String> groupDonateIcons;
    private List<String> mainPageBackIconCommands;
    
    @Generated
    public MenuConfiguration() {
        this.mainPage = new AdvancedMenuTemplate(new MenuTemplate("\u0422\u0435\u0441\u0442\u0438\u0440\u043e\u0432\u0430\u043d\u0438\u0435 \u0434\u043e\u043d\u0430\u0442\u0430", (List)List.of(". . . . c . . . .", ". . . . b . . . ."), (Map)Map.of(), (Map)Map.of(), (Map)Map.of()), Map.of('c', Map.of("main", new ItemConfiguration(Material.OAK_SIGN, 1, new ComponentWrapper((Component)Component.text("\u0422\u0435\u0441\u0442\u0438\u0440\u043e\u0432\u0430\u043d\u0438\u0435 \u0434\u043e\u043d\u0430\u0442\u0430", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u041a\u043b\u0438\u043a\u043d\u0438\u0442\u0435 \u0447\u0442\u043e\u0431\u044b \u043f\u0440\u043e\u0442\u0435\u0441\u0442\u0438\u0440\u043e\u0432\u0430\u0442\u044c \u0434\u043e\u043d\u0430\u0442", (TextColor)NamedTextColor.GOLD))), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of()), "tested", new ItemConfiguration(Material.BARRIER, 1, new ComponentWrapper((Component)Component.text("\u0412\u044b \u0443\u0436\u0435 \u0442\u0435\u0441\u0442\u0438\u0440\u043e\u0432\u0430\u043b\u0438 \u0434\u043e\u043d\u0430\u0442!", (TextColor)NamedTextColor.GOLD)), (List)List.of(), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of()), "testing", new ItemConfiguration(Material.APPLE, 1, new ComponentWrapper((Component)Component.text("\u0412\u044b \u0443\u0436\u0435 \u0442\u0435\u0441\u0442\u0438\u0440\u0443\u0435\u0442\u0435 \u0434\u043e\u043d\u0430\u0442!", (TextColor)NamedTextColor.GOLD)), (List)List.of(), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of())), 'b', Map.of("main", new ItemConfiguration(Material.ARROW, 1, new ComponentWrapper((Component)Component.text("\u041d\u0430\u0437\u0430\u0434", (TextColor)NamedTextColor.GOLD)), (List)List.of(), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of()))));
        this.choosePage = new MenuTemplate("\u0412\u044b\u0431\u0435\u0440\u0438\u0442\u0435 \u0432\u0440\u0435\u043c\u044f", (List)List.of(". . 1 . . . 2 . .", ". . . . b . . . ."), (Map)Map.of(), (Map)Map.of('1', new ItemConfiguration(Material.DIAMOND, 1, new ComponentWrapper((Component)Component.text("\u041f\u0440\u0438\u0431\u0430\u0432\u0438\u0442\u044c \u0432\u0440\u0435\u043c\u044f \u0434\u043e\u043d\u0430\u0442\u0430", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u041a\u043b\u0438\u043a\u043d\u0438\u0442\u0435 \u0447\u0442\u043e\u0431\u044b \u043e\u0442\u043a\u0440\u044b\u0442\u044c \u0441\u043f\u0438\u0441\u043e\u043a \u0434\u043e\u043d\u0430\u0442\u043e\u0432 \u0438 \u043f\u0440\u0438\u0431\u0430\u0432\u0438\u0442\u044c \u0432\u0440\u0435\u043c\u044f", (TextColor)NamedTextColor.GOLD))), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of()), '2', new ItemConfiguration(Material.GOLD_INGOT, 1, new ComponentWrapper((Component)Component.text("\u041f\u0440\u043e\u0441\u0442\u043e \u043e\u0442\u043a\u0440\u044b\u0442\u044c \u0441\u043f\u0438\u0441\u043e\u043a \u0434\u043e\u043d\u0430\u0442\u043e\u0432", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u041a\u043b\u0438\u043a\u043d\u0438\u0442\u0435 \u0447\u0442\u043e\u0431\u044b \u043e\u0442\u043a\u0440\u044b\u0442\u044c \u0441\u043f\u0438\u0441\u043e\u043a \u0434\u043e\u043d\u0430\u0442\u043e\u0432", (TextColor)NamedTextColor.GOLD))), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of()), 'b', new ItemConfiguration(Material.ARROW, 1, new ComponentWrapper((Component)Component.text("\u041d\u0430\u0437\u0430\u0434", (TextColor)NamedTextColor.GOLD)), (List)List.of(), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of())), (Map)Map.of());
        this.groupListPage = new MenuTemplate("\u0412\u044b\u0431\u0435\u0440\u0438\u0442\u0435 \u0434\u043e\u043d\u0430\u0442", (List)List.of(". . . . . . . . .", ". . . . . . . . .", ". . 1 . . . 2 . .", ". . . . . . . . .", ". . . . . . . . .", ". . . . b . . . ."), (Map)Map.of(), (Map)Map.of('b', new ItemConfiguration(Material.ARROW, 1, new ComponentWrapper((Component)Component.text("\u041d\u0430\u0437\u0430\u0434", (TextColor)NamedTextColor.GOLD)), (List)List.of(), (Set)new HashSet(Arrays.asList(ItemFlag.values())), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of())), (Map)Map.of());
        this.groupDonateIcons = Map.of('1', "helper", '2', "admin");
        this.mainPageBackIconCommands = List.of("bc {PLAYER} \u043a\u043b\u0438\u043a\u043d\u0443\u043b \u043d\u0430\u0437\u0430\u0434!");
    }
    
    @Generated
    public AdvancedMenuTemplate getMainPage() {
        return this.mainPage;
    }
    
    @Generated
    public MenuTemplate getChoosePage() {
        return this.choosePage;
    }
    
    @Generated
    public MenuTemplate getGroupListPage() {
        return this.groupListPage;
    }
    
    @Generated
    public Map<Character, String> getGroupDonateIcons() {
        return this.groupDonateIcons;
    }
    
    @Generated
    public List<String> getMainPageBackIconCommands() {
        return this.mainPageBackIconCommands;
    }
    
    @Generated
    public void setMainPage(final AdvancedMenuTemplate mainPage) {
        this.mainPage = mainPage;
    }
    
    @Generated
    public void setChoosePage(final MenuTemplate choosePage) {
        this.choosePage = choosePage;
    }
    
    @Generated
    public void setGroupListPage(final MenuTemplate groupListPage) {
        this.groupListPage = groupListPage;
    }
    
    @Generated
    public void setGroupDonateIcons(final Map<Character, String> groupDonateIcons) {
        this.groupDonateIcons = groupDonateIcons;
    }
    
    @Generated
    public void setMainPageBackIconCommands(final List<String> mainPageBackIconCommands) {
        this.mainPageBackIconCommands = mainPageBackIconCommands;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MenuConfiguration)) {
            return false;
        }
        final MenuConfiguration other = (MenuConfiguration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$mainPage = this.getMainPage();
        final Object other$mainPage = other.getMainPage();
        Label_0065: {
            if (this$mainPage == null) {
                if (other$mainPage == null) {
                    break Label_0065;
                }
            }
            else if (this$mainPage.equals(other$mainPage)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$choosePage = this.getChoosePage();
        final Object other$choosePage = other.getChoosePage();
        Label_0102: {
            if (this$choosePage == null) {
                if (other$choosePage == null) {
                    break Label_0102;
                }
            }
            else if (this$choosePage.equals(other$choosePage)) {
                break Label_0102;
            }
            return false;
        }
        final Object this$groupListPage = this.getGroupListPage();
        final Object other$groupListPage = other.getGroupListPage();
        Label_0139: {
            if (this$groupListPage == null) {
                if (other$groupListPage == null) {
                    break Label_0139;
                }
            }
            else if (this$groupListPage.equals(other$groupListPage)) {
                break Label_0139;
            }
            return false;
        }
        final Object this$groupDonateIcons = this.getGroupDonateIcons();
        final Object other$groupDonateIcons = other.getGroupDonateIcons();
        Label_0176: {
            if (this$groupDonateIcons == null) {
                if (other$groupDonateIcons == null) {
                    break Label_0176;
                }
            }
            else if (this$groupDonateIcons.equals(other$groupDonateIcons)) {
                break Label_0176;
            }
            return false;
        }
        final Object this$mainPageBackIconCommands = this.getMainPageBackIconCommands();
        final Object other$mainPageBackIconCommands = other.getMainPageBackIconCommands();
        if (this$mainPageBackIconCommands == null) {
            if (other$mainPageBackIconCommands == null) {
                return true;
            }
        }
        else if (this$mainPageBackIconCommands.equals(other$mainPageBackIconCommands)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof MenuConfiguration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $mainPage = this.getMainPage();
        result = result * 59 + (($mainPage == null) ? 43 : $mainPage.hashCode());
        final Object $choosePage = this.getChoosePage();
        result = result * 59 + (($choosePage == null) ? 43 : $choosePage.hashCode());
        final Object $groupListPage = this.getGroupListPage();
        result = result * 59 + (($groupListPage == null) ? 43 : $groupListPage.hashCode());
        final Object $groupDonateIcons = this.getGroupDonateIcons();
        result = result * 59 + (($groupDonateIcons == null) ? 43 : $groupDonateIcons.hashCode());
        final Object $mainPageBackIconCommands = this.getMainPageBackIconCommands();
        result = result * 59 + (($mainPageBackIconCommands == null) ? 43 : $mainPageBackIconCommands.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "MenuConfiguration(mainPage=" + String.valueOf(this.getMainPage()) + ", choosePage=" + String.valueOf(this.getChoosePage()) + ", groupListPage=" + String.valueOf(this.getGroupListPage()) + ", groupDonateIcons=" + String.valueOf(this.getGroupDonateIcons()) + ", mainPageBackIconCommands=" + String.valueOf(this.getMainPageBackIconCommands());
    }
}
