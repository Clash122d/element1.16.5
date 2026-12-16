// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtasks.config;

import lombok.Generated;
import java.util.List;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class Configuration
{
    private Set<String> ignoredAbilities;
    private TasksConfiguration tasks;
    private MainPageConfiguration mainPage;
    private List<String> mainPageBackCommands;
    private MessagesConfiguration messages;
    
    @Generated
    public Configuration() {
        this.ignoredAbilities = Set.of("WallRun");
        this.tasks = new TasksConfiguration();
        this.mainPage = new MainPageConfiguration();
        this.mainPageBackCommands = List.of("bc {PLAYER} \u043a\u043b\u0438\u043a\u043d\u0443\u043b \u043d\u0430\u0437\u0430\u0434!");
        this.messages = new MessagesConfiguration();
    }
    
    @Generated
    public Set<String> getIgnoredAbilities() {
        return this.ignoredAbilities;
    }
    
    @Generated
    public TasksConfiguration getTasks() {
        return this.tasks;
    }
    
    @Generated
    public MainPageConfiguration getMainPage() {
        return this.mainPage;
    }
    
    @Generated
    public List<String> getMainPageBackCommands() {
        return this.mainPageBackCommands;
    }
    
    @Generated
    public MessagesConfiguration getMessages() {
        return this.messages;
    }
    
    @Generated
    public void setIgnoredAbilities(final Set<String> ignoredAbilities) {
        this.ignoredAbilities = ignoredAbilities;
    }
    
    @Generated
    public void setTasks(final TasksConfiguration tasks) {
        this.tasks = tasks;
    }
    
    @Generated
    public void setMainPage(final MainPageConfiguration mainPage) {
        this.mainPage = mainPage;
    }
    
    @Generated
    public void setMainPageBackCommands(final List<String> mainPageBackCommands) {
        this.mainPageBackCommands = mainPageBackCommands;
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
        final Object this$ignoredAbilities = this.getIgnoredAbilities();
        final Object other$ignoredAbilities = other.getIgnoredAbilities();
        Label_0065: {
            if (this$ignoredAbilities == null) {
                if (other$ignoredAbilities == null) {
                    break Label_0065;
                }
            }
            else if (this$ignoredAbilities.equals(other$ignoredAbilities)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$tasks = this.getTasks();
        final Object other$tasks = other.getTasks();
        Label_0102: {
            if (this$tasks == null) {
                if (other$tasks == null) {
                    break Label_0102;
                }
            }
            else if (this$tasks.equals(other$tasks)) {
                break Label_0102;
            }
            return false;
        }
        final Object this$mainPage = this.getMainPage();
        final Object other$mainPage = other.getMainPage();
        Label_0139: {
            if (this$mainPage == null) {
                if (other$mainPage == null) {
                    break Label_0139;
                }
            }
            else if (this$mainPage.equals(other$mainPage)) {
                break Label_0139;
            }
            return false;
        }
        final Object this$mainPageBackCommands = this.getMainPageBackCommands();
        final Object other$mainPageBackCommands = other.getMainPageBackCommands();
        Label_0176: {
            if (this$mainPageBackCommands == null) {
                if (other$mainPageBackCommands == null) {
                    break Label_0176;
                }
            }
            else if (this$mainPageBackCommands.equals(other$mainPageBackCommands)) {
                break Label_0176;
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
        final Object $ignoredAbilities = this.getIgnoredAbilities();
        result = result * 59 + (($ignoredAbilities == null) ? 43 : $ignoredAbilities.hashCode());
        final Object $tasks = this.getTasks();
        result = result * 59 + (($tasks == null) ? 43 : $tasks.hashCode());
        final Object $mainPage = this.getMainPage();
        result = result * 59 + (($mainPage == null) ? 43 : $mainPage.hashCode());
        final Object $mainPageBackCommands = this.getMainPageBackCommands();
        result = result * 59 + (($mainPageBackCommands == null) ? 43 : $mainPageBackCommands.hashCode());
        final Object $messages = this.getMessages();
        result = result * 59 + (($messages == null) ? 43 : $messages.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "Configuration(ignoredAbilities=" + String.valueOf(this.getIgnoredAbilities()) + ", tasks=" + String.valueOf(this.getTasks()) + ", mainPage=" + String.valueOf(this.getMainPage()) + ", mainPageBackCommands=" + String.valueOf(this.getMainPageBackCommands()) + ", messages=" + String.valueOf(this.getMessages());
    }
}
