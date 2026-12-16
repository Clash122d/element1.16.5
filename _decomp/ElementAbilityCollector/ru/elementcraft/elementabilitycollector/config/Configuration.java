// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementabilitycollector.config;

import lombok.Generated;
import net.kyori.adventure.text.Component;
import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import java.util.List;
import ru.elementcraft.commons.universal.configuration.configurate.type.MariaDBConfiguration;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class Configuration
{
    private MariaDBConfiguration mariadb;
    private List<String> onExitCommands;
    private String defaultName;
    private String defaultDescription;
    private ComponentWrapper abilityFormat;
    private String emptyAbility;
    private MainPageConfiguration mainPage;
    private EditPageConfiguration editPage;
    private EditPageConfiguration deletePage;
    private AnvilPageConfiguration anvilPage;
    private MessagesConfiguration messages;
    
    @Generated
    public Configuration() {
        this.mariadb = new MariaDBConfiguration();
        this.onExitCommands = new ArrayList<String>(List.of("bc Hello world %name%"));
        this.defaultName = "\u0421\u0431\u043e\u0440\u043a\u0430 %id%";
        this.defaultDescription = "\u041e\u043f\u0438\u0441\u0430\u043d\u0438\u0435 \u0441\u0431\u043e\u0440\u043a\u0438 %id%";
        this.abilityFormat = new ComponentWrapper((Component)Component.text("%id%# - %ability%"));
        this.emptyAbility = "\u041f\u0443\u0441\u0442\u043e";
        this.mainPage = new MainPageConfiguration();
        this.editPage = new EditPageConfiguration();
        this.deletePage = new EditPageConfiguration();
        this.anvilPage = new AnvilPageConfiguration();
        this.messages = new MessagesConfiguration();
    }
    
    @Generated
    public MariaDBConfiguration getMariadb() {
        return this.mariadb;
    }
    
    @Generated
    public List<String> getOnExitCommands() {
        return this.onExitCommands;
    }
    
    @Generated
    public String getDefaultName() {
        return this.defaultName;
    }
    
    @Generated
    public String getDefaultDescription() {
        return this.defaultDescription;
    }
    
    @Generated
    public ComponentWrapper getAbilityFormat() {
        return this.abilityFormat;
    }
    
    @Generated
    public String getEmptyAbility() {
        return this.emptyAbility;
    }
    
    @Generated
    public MainPageConfiguration getMainPage() {
        return this.mainPage;
    }
    
    @Generated
    public EditPageConfiguration getEditPage() {
        return this.editPage;
    }
    
    @Generated
    public EditPageConfiguration getDeletePage() {
        return this.deletePage;
    }
    
    @Generated
    public AnvilPageConfiguration getAnvilPage() {
        return this.anvilPage;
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
    public void setOnExitCommands(final List<String> onExitCommands) {
        this.onExitCommands = onExitCommands;
    }
    
    @Generated
    public void setDefaultName(final String defaultName) {
        this.defaultName = defaultName;
    }
    
    @Generated
    public void setDefaultDescription(final String defaultDescription) {
        this.defaultDescription = defaultDescription;
    }
    
    @Generated
    public void setAbilityFormat(final ComponentWrapper abilityFormat) {
        this.abilityFormat = abilityFormat;
    }
    
    @Generated
    public void setEmptyAbility(final String emptyAbility) {
        this.emptyAbility = emptyAbility;
    }
    
    @Generated
    public void setMainPage(final MainPageConfiguration mainPage) {
        this.mainPage = mainPage;
    }
    
    @Generated
    public void setEditPage(final EditPageConfiguration editPage) {
        this.editPage = editPage;
    }
    
    @Generated
    public void setDeletePage(final EditPageConfiguration deletePage) {
        this.deletePage = deletePage;
    }
    
    @Generated
    public void setAnvilPage(final AnvilPageConfiguration anvilPage) {
        this.anvilPage = anvilPage;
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
        final Object this$mariadb = this.getMariadb();
        final Object other$mariadb = other.getMariadb();
        Label_0065: {
            if (this$mariadb == null) {
                if (other$mariadb == null) {
                    break Label_0065;
                }
            }
            else if (this$mariadb.equals(other$mariadb)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$onExitCommands = this.getOnExitCommands();
        final Object other$onExitCommands = other.getOnExitCommands();
        Label_0102: {
            if (this$onExitCommands == null) {
                if (other$onExitCommands == null) {
                    break Label_0102;
                }
            }
            else if (this$onExitCommands.equals(other$onExitCommands)) {
                break Label_0102;
            }
            return false;
        }
        final Object this$defaultName = this.getDefaultName();
        final Object other$defaultName = other.getDefaultName();
        Label_0139: {
            if (this$defaultName == null) {
                if (other$defaultName == null) {
                    break Label_0139;
                }
            }
            else if (this$defaultName.equals(other$defaultName)) {
                break Label_0139;
            }
            return false;
        }
        final Object this$defaultDescription = this.getDefaultDescription();
        final Object other$defaultDescription = other.getDefaultDescription();
        Label_0176: {
            if (this$defaultDescription == null) {
                if (other$defaultDescription == null) {
                    break Label_0176;
                }
            }
            else if (this$defaultDescription.equals(other$defaultDescription)) {
                break Label_0176;
            }
            return false;
        }
        final Object this$abilityFormat = this.getAbilityFormat();
        final Object other$abilityFormat = other.getAbilityFormat();
        Label_0213: {
            if (this$abilityFormat == null) {
                if (other$abilityFormat == null) {
                    break Label_0213;
                }
            }
            else if (this$abilityFormat.equals(other$abilityFormat)) {
                break Label_0213;
            }
            return false;
        }
        final Object this$emptyAbility = this.getEmptyAbility();
        final Object other$emptyAbility = other.getEmptyAbility();
        Label_0250: {
            if (this$emptyAbility == null) {
                if (other$emptyAbility == null) {
                    break Label_0250;
                }
            }
            else if (this$emptyAbility.equals(other$emptyAbility)) {
                break Label_0250;
            }
            return false;
        }
        final Object this$mainPage = this.getMainPage();
        final Object other$mainPage = other.getMainPage();
        Label_0287: {
            if (this$mainPage == null) {
                if (other$mainPage == null) {
                    break Label_0287;
                }
            }
            else if (this$mainPage.equals(other$mainPage)) {
                break Label_0287;
            }
            return false;
        }
        final Object this$editPage = this.getEditPage();
        final Object other$editPage = other.getEditPage();
        Label_0324: {
            if (this$editPage == null) {
                if (other$editPage == null) {
                    break Label_0324;
                }
            }
            else if (this$editPage.equals(other$editPage)) {
                break Label_0324;
            }
            return false;
        }
        final Object this$deletePage = this.getDeletePage();
        final Object other$deletePage = other.getDeletePage();
        Label_0361: {
            if (this$deletePage == null) {
                if (other$deletePage == null) {
                    break Label_0361;
                }
            }
            else if (this$deletePage.equals(other$deletePage)) {
                break Label_0361;
            }
            return false;
        }
        final Object this$anvilPage = this.getAnvilPage();
        final Object other$anvilPage = other.getAnvilPage();
        Label_0398: {
            if (this$anvilPage == null) {
                if (other$anvilPage == null) {
                    break Label_0398;
                }
            }
            else if (this$anvilPage.equals(other$anvilPage)) {
                break Label_0398;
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
        final Object $mariadb = this.getMariadb();
        result = result * 59 + (($mariadb == null) ? 43 : $mariadb.hashCode());
        final Object $onExitCommands = this.getOnExitCommands();
        result = result * 59 + (($onExitCommands == null) ? 43 : $onExitCommands.hashCode());
        final Object $defaultName = this.getDefaultName();
        result = result * 59 + (($defaultName == null) ? 43 : $defaultName.hashCode());
        final Object $defaultDescription = this.getDefaultDescription();
        result = result * 59 + (($defaultDescription == null) ? 43 : $defaultDescription.hashCode());
        final Object $abilityFormat = this.getAbilityFormat();
        result = result * 59 + (($abilityFormat == null) ? 43 : $abilityFormat.hashCode());
        final Object $emptyAbility = this.getEmptyAbility();
        result = result * 59 + (($emptyAbility == null) ? 43 : $emptyAbility.hashCode());
        final Object $mainPage = this.getMainPage();
        result = result * 59 + (($mainPage == null) ? 43 : $mainPage.hashCode());
        final Object $editPage = this.getEditPage();
        result = result * 59 + (($editPage == null) ? 43 : $editPage.hashCode());
        final Object $deletePage = this.getDeletePage();
        result = result * 59 + (($deletePage == null) ? 43 : $deletePage.hashCode());
        final Object $anvilPage = this.getAnvilPage();
        result = result * 59 + (($anvilPage == null) ? 43 : $anvilPage.hashCode());
        final Object $messages = this.getMessages();
        result = result * 59 + (($messages == null) ? 43 : $messages.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "Configuration(mariadb=" + String.valueOf(this.getMariadb()) + ", onExitCommands=" + String.valueOf(this.getOnExitCommands()) + ", defaultName=" + this.getDefaultName() + ", defaultDescription=" + this.getDefaultDescription() + ", abilityFormat=" + String.valueOf(this.getAbilityFormat()) + ", emptyAbility=" + this.getEmptyAbility() + ", mainPage=" + String.valueOf(this.getMainPage()) + ", editPage=" + String.valueOf(this.getEditPage()) + ", deletePage=" + String.valueOf(this.getDeletePage()) + ", anvilPage=" + String.valueOf(this.getAnvilPage()) + ", messages=" + String.valueOf(this.getMessages());
    }
}
