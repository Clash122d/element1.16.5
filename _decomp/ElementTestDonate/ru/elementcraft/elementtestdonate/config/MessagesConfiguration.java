// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtestdonate.config;

import lombok.Generated;
import java.time.Duration;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import ru.elementcraft.commons.paper.configuration.configurate.type.LegacyTitleConfiguration;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class MessagesConfiguration
{
    private ComponentWrapper doNotHavePermissions;
    private ComponentWrapper onlyPlayer;
    private ComponentWrapper configurationReloaded;
    private ComponentWrapper playerNotFound;
    private ComponentWrapper multiAccountDetected;
    private ComponentWrapper donateGiveProhibition;
    private ComponentWrapper grantGiveProhibition;
    private ComponentWrapper blockedCommand;
    private ComponentWrapper needPlayTime;
    private ComponentWrapper testDonateStarted;
    private LegacyTitleConfiguration testDonateStartedTitle;
    private ComponentWrapper testDonateTesting;
    private LegacyTitleConfiguration testDonateTestingTitle;
    private ComponentWrapper testDonateBuy;
    private LegacyTitleConfiguration testDonateBuyTitle;
    
    @Generated
    public MessagesConfiguration() {
        this.doNotHavePermissions = new ComponentWrapper((Component)Component.text("You don't have enough permissions!", (TextColor)NamedTextColor.GREEN));
        this.onlyPlayer = new ComponentWrapper((Component)Component.text("Only player can do this!", (TextColor)NamedTextColor.GREEN));
        this.configurationReloaded = new ComponentWrapper((Component)Component.text("Configuration successfully reloaded!", (TextColor)NamedTextColor.GREEN));
        this.playerNotFound = new ComponentWrapper((Component)Component.text("\u0418\u0433\u0440\u043e\u043a \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d!", (TextColor)NamedTextColor.RED));
        this.multiAccountDetected = new ComponentWrapper((Component)Component.text("\u0412\u044b \u0443\u0436\u0435 \u043d\u0430\u0447\u0430\u043b\u0438 \u0442\u0435\u0441\u0442\u0438\u0440\u043e\u0432\u0430\u0442\u044c \u044d\u0442\u043e\u0442 \u0430\u043a\u043a\u0430\u0443\u043d\u0442 \u0432 \u0434\u0440\u0443\u0433\u043e\u043c \u043c\u0435\u0441\u0442\u0435!", (TextColor)NamedTextColor.RED));
        this.donateGiveProhibition = new ComponentWrapper((Component)Component.text("\u0412\u044b \u043d\u0435 \u043c\u043e\u0436\u0435\u0442\u0435 \u0432\u044b\u0434\u0430\u0432\u0430\u0442\u044c \u0434\u043e\u043d\u0430\u0442!", (TextColor)NamedTextColor.RED));
        this.grantGiveProhibition = new ComponentWrapper((Component)Component.text("\u0412\u044b \u043d\u0435 \u043c\u043e\u0436\u0435\u0442\u0435 \u0432\u044b\u0434\u0430\u0432\u0430\u0442\u044c \u044d\u043b\u0435\u043c\u0435\u043d\u0442!", (TextColor)NamedTextColor.RED));
        this.blockedCommand = new ComponentWrapper((Component)Component.text("\u042d\u0442\u0430 \u043a\u043e\u043c\u0430\u043d\u0434\u0430 \u043d\u0435\u0434\u043e\u0441\u0442\u0443\u043f\u043d\u0430 \u0432\u043e \u0432\u0440\u0435\u043c\u044f \u0442\u0435\u0441\u0442\u0438\u0440\u043e\u0432\u0430\u043d\u0438\u044f!", (TextColor)NamedTextColor.RED));
        this.needPlayTime = new ComponentWrapper((Component)Component.text("\u0412\u0430\u043c \u043d\u0443\u0436\u043d\u043e \u043d\u0430\u0438\u0433\u0440\u0430\u0442\u044c \u0435\u0449\u0451 {TIME}!", (TextColor)NamedTextColor.RED));
        this.testDonateStarted = new ComponentWrapper((Component)Component.text("\u0412\u044b \u043d\u0430\u0447\u0430\u043b\u0438 \u0442\u0435\u0441\u0442\u0438\u0440\u043e\u0432\u0430\u0442\u044c \u0434\u043e\u043d\u0430\u0442 {NAME}!", (TextColor)NamedTextColor.GOLD));
        this.testDonateStartedTitle = new LegacyTitleConfiguration(Boolean.valueOf(true), new ComponentWrapper((Component)Component.text("\u0412\u044b \u043d\u0430\u0447\u0430\u043b\u0438 \u0442\u0435\u0441\u0442\u0438\u0440\u043e\u0432\u0430\u0442\u044c \u0434\u043e\u043d\u0430\u0442")), new ComponentWrapper((Component)Component.text("{NAME}")), new LegacyTitleConfiguration.Times(Duration.ofMillis(10L), Duration.ofSeconds(3L), Duration.ofMillis(20L)));
        this.testDonateTesting = new ComponentWrapper((Component)Component.text("\u0422\u0435\u0441\u0442\u0438\u0440\u043e\u0432\u0430\u043d\u0438\u0435 \u0434\u043e\u043d\u0430\u0442\u0430 {NAME} \u0437\u0430\u043a\u043e\u043d\u0447\u0438\u0442\u0441\u044f \u0447\u0435\u0440\u0435\u0437 {TIME}!", (TextColor)NamedTextColor.GOLD));
        this.testDonateTestingTitle = new LegacyTitleConfiguration(Boolean.valueOf(true), new ComponentWrapper((Component)Component.text("\u0422\u0435\u0441\u0442\u0438\u0440\u043e\u0432\u0430\u043d\u0438\u0435 \u0434\u043e\u043d\u0430\u0442\u0430 {NAME}")), new ComponentWrapper((Component)Component.text("\u0437\u0430\u043a\u043e\u043d\u0447\u0438\u0442\u0441\u044f \u0447\u0435\u0440\u0435\u0437 {TIME}")), new LegacyTitleConfiguration.Times(Duration.ofMillis(10L), Duration.ofSeconds(3L), Duration.ofMillis(20L)));
        this.testDonateBuy = new ComponentWrapper((Component)Component.text("\u041a\u0443\u043f\u0438\u0442\u0435 \u0434\u043e\u043d\u0430\u0442 {NAME}!", (TextColor)NamedTextColor.GOLD));
        this.testDonateBuyTitle = new LegacyTitleConfiguration(Boolean.valueOf(true), new ComponentWrapper((Component)Component.text("\u041a\u0443\u043f\u0438\u0442\u0435 \u0434\u043e\u043d\u0430\u0442")), new ComponentWrapper((Component)Component.text("{NAME}")), new LegacyTitleConfiguration.Times(Duration.ofMillis(10L), Duration.ofSeconds(3L), Duration.ofMillis(20L)));
    }
    
    @Generated
    public ComponentWrapper getDoNotHavePermissions() {
        return this.doNotHavePermissions;
    }
    
    @Generated
    public ComponentWrapper getOnlyPlayer() {
        return this.onlyPlayer;
    }
    
    @Generated
    public ComponentWrapper getConfigurationReloaded() {
        return this.configurationReloaded;
    }
    
    @Generated
    public ComponentWrapper getPlayerNotFound() {
        return this.playerNotFound;
    }
    
    @Generated
    public ComponentWrapper getMultiAccountDetected() {
        return this.multiAccountDetected;
    }
    
    @Generated
    public ComponentWrapper getDonateGiveProhibition() {
        return this.donateGiveProhibition;
    }
    
    @Generated
    public ComponentWrapper getGrantGiveProhibition() {
        return this.grantGiveProhibition;
    }
    
    @Generated
    public ComponentWrapper getBlockedCommand() {
        return this.blockedCommand;
    }
    
    @Generated
    public ComponentWrapper getNeedPlayTime() {
        return this.needPlayTime;
    }
    
    @Generated
    public ComponentWrapper getTestDonateStarted() {
        return this.testDonateStarted;
    }
    
    @Generated
    public LegacyTitleConfiguration getTestDonateStartedTitle() {
        return this.testDonateStartedTitle;
    }
    
    @Generated
    public ComponentWrapper getTestDonateTesting() {
        return this.testDonateTesting;
    }
    
    @Generated
    public LegacyTitleConfiguration getTestDonateTestingTitle() {
        return this.testDonateTestingTitle;
    }
    
    @Generated
    public ComponentWrapper getTestDonateBuy() {
        return this.testDonateBuy;
    }
    
    @Generated
    public LegacyTitleConfiguration getTestDonateBuyTitle() {
        return this.testDonateBuyTitle;
    }
    
    @Generated
    public void setDoNotHavePermissions(final ComponentWrapper doNotHavePermissions) {
        this.doNotHavePermissions = doNotHavePermissions;
    }
    
    @Generated
    public void setOnlyPlayer(final ComponentWrapper onlyPlayer) {
        this.onlyPlayer = onlyPlayer;
    }
    
    @Generated
    public void setConfigurationReloaded(final ComponentWrapper configurationReloaded) {
        this.configurationReloaded = configurationReloaded;
    }
    
    @Generated
    public void setPlayerNotFound(final ComponentWrapper playerNotFound) {
        this.playerNotFound = playerNotFound;
    }
    
    @Generated
    public void setMultiAccountDetected(final ComponentWrapper multiAccountDetected) {
        this.multiAccountDetected = multiAccountDetected;
    }
    
    @Generated
    public void setDonateGiveProhibition(final ComponentWrapper donateGiveProhibition) {
        this.donateGiveProhibition = donateGiveProhibition;
    }
    
    @Generated
    public void setGrantGiveProhibition(final ComponentWrapper grantGiveProhibition) {
        this.grantGiveProhibition = grantGiveProhibition;
    }
    
    @Generated
    public void setBlockedCommand(final ComponentWrapper blockedCommand) {
        this.blockedCommand = blockedCommand;
    }
    
    @Generated
    public void setNeedPlayTime(final ComponentWrapper needPlayTime) {
        this.needPlayTime = needPlayTime;
    }
    
    @Generated
    public void setTestDonateStarted(final ComponentWrapper testDonateStarted) {
        this.testDonateStarted = testDonateStarted;
    }
    
    @Generated
    public void setTestDonateStartedTitle(final LegacyTitleConfiguration testDonateStartedTitle) {
        this.testDonateStartedTitle = testDonateStartedTitle;
    }
    
    @Generated
    public void setTestDonateTesting(final ComponentWrapper testDonateTesting) {
        this.testDonateTesting = testDonateTesting;
    }
    
    @Generated
    public void setTestDonateTestingTitle(final LegacyTitleConfiguration testDonateTestingTitle) {
        this.testDonateTestingTitle = testDonateTestingTitle;
    }
    
    @Generated
    public void setTestDonateBuy(final ComponentWrapper testDonateBuy) {
        this.testDonateBuy = testDonateBuy;
    }
    
    @Generated
    public void setTestDonateBuyTitle(final LegacyTitleConfiguration testDonateBuyTitle) {
        this.testDonateBuyTitle = testDonateBuyTitle;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MessagesConfiguration)) {
            return false;
        }
        final MessagesConfiguration other = (MessagesConfiguration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$doNotHavePermissions = this.getDoNotHavePermissions();
        final Object other$doNotHavePermissions = other.getDoNotHavePermissions();
        Label_0065: {
            if (this$doNotHavePermissions == null) {
                if (other$doNotHavePermissions == null) {
                    break Label_0065;
                }
            }
            else if (this$doNotHavePermissions.equals(other$doNotHavePermissions)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$onlyPlayer = this.getOnlyPlayer();
        final Object other$onlyPlayer = other.getOnlyPlayer();
        Label_0102: {
            if (this$onlyPlayer == null) {
                if (other$onlyPlayer == null) {
                    break Label_0102;
                }
            }
            else if (this$onlyPlayer.equals(other$onlyPlayer)) {
                break Label_0102;
            }
            return false;
        }
        final Object this$configurationReloaded = this.getConfigurationReloaded();
        final Object other$configurationReloaded = other.getConfigurationReloaded();
        Label_0139: {
            if (this$configurationReloaded == null) {
                if (other$configurationReloaded == null) {
                    break Label_0139;
                }
            }
            else if (this$configurationReloaded.equals(other$configurationReloaded)) {
                break Label_0139;
            }
            return false;
        }
        final Object this$playerNotFound = this.getPlayerNotFound();
        final Object other$playerNotFound = other.getPlayerNotFound();
        Label_0176: {
            if (this$playerNotFound == null) {
                if (other$playerNotFound == null) {
                    break Label_0176;
                }
            }
            else if (this$playerNotFound.equals(other$playerNotFound)) {
                break Label_0176;
            }
            return false;
        }
        final Object this$multiAccountDetected = this.getMultiAccountDetected();
        final Object other$multiAccountDetected = other.getMultiAccountDetected();
        Label_0213: {
            if (this$multiAccountDetected == null) {
                if (other$multiAccountDetected == null) {
                    break Label_0213;
                }
            }
            else if (this$multiAccountDetected.equals(other$multiAccountDetected)) {
                break Label_0213;
            }
            return false;
        }
        final Object this$donateGiveProhibition = this.getDonateGiveProhibition();
        final Object other$donateGiveProhibition = other.getDonateGiveProhibition();
        Label_0250: {
            if (this$donateGiveProhibition == null) {
                if (other$donateGiveProhibition == null) {
                    break Label_0250;
                }
            }
            else if (this$donateGiveProhibition.equals(other$donateGiveProhibition)) {
                break Label_0250;
            }
            return false;
        }
        final Object this$grantGiveProhibition = this.getGrantGiveProhibition();
        final Object other$grantGiveProhibition = other.getGrantGiveProhibition();
        Label_0287: {
            if (this$grantGiveProhibition == null) {
                if (other$grantGiveProhibition == null) {
                    break Label_0287;
                }
            }
            else if (this$grantGiveProhibition.equals(other$grantGiveProhibition)) {
                break Label_0287;
            }
            return false;
        }
        final Object this$blockedCommand = this.getBlockedCommand();
        final Object other$blockedCommand = other.getBlockedCommand();
        Label_0324: {
            if (this$blockedCommand == null) {
                if (other$blockedCommand == null) {
                    break Label_0324;
                }
            }
            else if (this$blockedCommand.equals(other$blockedCommand)) {
                break Label_0324;
            }
            return false;
        }
        final Object this$needPlayTime = this.getNeedPlayTime();
        final Object other$needPlayTime = other.getNeedPlayTime();
        Label_0361: {
            if (this$needPlayTime == null) {
                if (other$needPlayTime == null) {
                    break Label_0361;
                }
            }
            else if (this$needPlayTime.equals(other$needPlayTime)) {
                break Label_0361;
            }
            return false;
        }
        final Object this$testDonateStarted = this.getTestDonateStarted();
        final Object other$testDonateStarted = other.getTestDonateStarted();
        Label_0398: {
            if (this$testDonateStarted == null) {
                if (other$testDonateStarted == null) {
                    break Label_0398;
                }
            }
            else if (this$testDonateStarted.equals(other$testDonateStarted)) {
                break Label_0398;
            }
            return false;
        }
        final Object this$testDonateStartedTitle = this.getTestDonateStartedTitle();
        final Object other$testDonateStartedTitle = other.getTestDonateStartedTitle();
        Label_0435: {
            if (this$testDonateStartedTitle == null) {
                if (other$testDonateStartedTitle == null) {
                    break Label_0435;
                }
            }
            else if (this$testDonateStartedTitle.equals(other$testDonateStartedTitle)) {
                break Label_0435;
            }
            return false;
        }
        final Object this$testDonateTesting = this.getTestDonateTesting();
        final Object other$testDonateTesting = other.getTestDonateTesting();
        Label_0472: {
            if (this$testDonateTesting == null) {
                if (other$testDonateTesting == null) {
                    break Label_0472;
                }
            }
            else if (this$testDonateTesting.equals(other$testDonateTesting)) {
                break Label_0472;
            }
            return false;
        }
        final Object this$testDonateTestingTitle = this.getTestDonateTestingTitle();
        final Object other$testDonateTestingTitle = other.getTestDonateTestingTitle();
        Label_0509: {
            if (this$testDonateTestingTitle == null) {
                if (other$testDonateTestingTitle == null) {
                    break Label_0509;
                }
            }
            else if (this$testDonateTestingTitle.equals(other$testDonateTestingTitle)) {
                break Label_0509;
            }
            return false;
        }
        final Object this$testDonateBuy = this.getTestDonateBuy();
        final Object other$testDonateBuy = other.getTestDonateBuy();
        Label_0546: {
            if (this$testDonateBuy == null) {
                if (other$testDonateBuy == null) {
                    break Label_0546;
                }
            }
            else if (this$testDonateBuy.equals(other$testDonateBuy)) {
                break Label_0546;
            }
            return false;
        }
        final Object this$testDonateBuyTitle = this.getTestDonateBuyTitle();
        final Object other$testDonateBuyTitle = other.getTestDonateBuyTitle();
        if (this$testDonateBuyTitle == null) {
            if (other$testDonateBuyTitle == null) {
                return true;
            }
        }
        else if (this$testDonateBuyTitle.equals(other$testDonateBuyTitle)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof MessagesConfiguration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $doNotHavePermissions = this.getDoNotHavePermissions();
        result = result * 59 + (($doNotHavePermissions == null) ? 43 : $doNotHavePermissions.hashCode());
        final Object $onlyPlayer = this.getOnlyPlayer();
        result = result * 59 + (($onlyPlayer == null) ? 43 : $onlyPlayer.hashCode());
        final Object $configurationReloaded = this.getConfigurationReloaded();
        result = result * 59 + (($configurationReloaded == null) ? 43 : $configurationReloaded.hashCode());
        final Object $playerNotFound = this.getPlayerNotFound();
        result = result * 59 + (($playerNotFound == null) ? 43 : $playerNotFound.hashCode());
        final Object $multiAccountDetected = this.getMultiAccountDetected();
        result = result * 59 + (($multiAccountDetected == null) ? 43 : $multiAccountDetected.hashCode());
        final Object $donateGiveProhibition = this.getDonateGiveProhibition();
        result = result * 59 + (($donateGiveProhibition == null) ? 43 : $donateGiveProhibition.hashCode());
        final Object $grantGiveProhibition = this.getGrantGiveProhibition();
        result = result * 59 + (($grantGiveProhibition == null) ? 43 : $grantGiveProhibition.hashCode());
        final Object $blockedCommand = this.getBlockedCommand();
        result = result * 59 + (($blockedCommand == null) ? 43 : $blockedCommand.hashCode());
        final Object $needPlayTime = this.getNeedPlayTime();
        result = result * 59 + (($needPlayTime == null) ? 43 : $needPlayTime.hashCode());
        final Object $testDonateStarted = this.getTestDonateStarted();
        result = result * 59 + (($testDonateStarted == null) ? 43 : $testDonateStarted.hashCode());
        final Object $testDonateStartedTitle = this.getTestDonateStartedTitle();
        result = result * 59 + (($testDonateStartedTitle == null) ? 43 : $testDonateStartedTitle.hashCode());
        final Object $testDonateTesting = this.getTestDonateTesting();
        result = result * 59 + (($testDonateTesting == null) ? 43 : $testDonateTesting.hashCode());
        final Object $testDonateTestingTitle = this.getTestDonateTestingTitle();
        result = result * 59 + (($testDonateTestingTitle == null) ? 43 : $testDonateTestingTitle.hashCode());
        final Object $testDonateBuy = this.getTestDonateBuy();
        result = result * 59 + (($testDonateBuy == null) ? 43 : $testDonateBuy.hashCode());
        final Object $testDonateBuyTitle = this.getTestDonateBuyTitle();
        result = result * 59 + (($testDonateBuyTitle == null) ? 43 : $testDonateBuyTitle.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "MessagesConfiguration(doNotHavePermissions=" + String.valueOf(this.getDoNotHavePermissions()) + ", onlyPlayer=" + String.valueOf(this.getOnlyPlayer()) + ", configurationReloaded=" + String.valueOf(this.getConfigurationReloaded()) + ", playerNotFound=" + String.valueOf(this.getPlayerNotFound()) + ", multiAccountDetected=" + String.valueOf(this.getMultiAccountDetected()) + ", donateGiveProhibition=" + String.valueOf(this.getDonateGiveProhibition()) + ", grantGiveProhibition=" + String.valueOf(this.getGrantGiveProhibition()) + ", blockedCommand=" + String.valueOf(this.getBlockedCommand()) + ", needPlayTime=" + String.valueOf(this.getNeedPlayTime()) + ", testDonateStarted=" + String.valueOf(this.getTestDonateStarted()) + ", testDonateStartedTitle=" + String.valueOf(this.getTestDonateStartedTitle()) + ", testDonateTesting=" + String.valueOf(this.getTestDonateTesting()) + ", testDonateTestingTitle=" + String.valueOf(this.getTestDonateTestingTitle()) + ", testDonateBuy=" + String.valueOf(this.getTestDonateBuy()) + ", testDonateBuyTitle=" + String.valueOf(this.getTestDonateBuyTitle());
    }
}
