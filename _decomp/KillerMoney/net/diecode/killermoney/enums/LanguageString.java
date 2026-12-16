// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.enums;

import lombok.Generated;

public enum LanguageString
{
    GENERAL_PREFIX("&7[ &aKillerMoney &7] > "), 
    GENERAL_CURRENCY("$"), 
    GENERAL_YOU_KILLED_AN_ENTITY_AND_EARN_MONEY("&7You killed a(n) entity (&a{0}&7, &a{1}&7). You earned &a${5}&7. ({3} + [x{2}] {4}. Your damage was: &a{6}"), 
    GENERAL_YOU_KILLED_AN_ENTITY_AND_LOSE_MONEY("&7You killed a(n) entity (&a{0}&7, &a{1}&7). You lost &a${2}&7. Your damage was: &a{3}"), 
    GENERAL_YOU_PICKED_UP_MONEY("&7You picked up &a${1}&f from mob &7(bonus +&2{2}&7)."), 
    GENERAL_YOU_PICKED_UP_MONEY_FROM_PLAYER("&7You picked up &a${0}&7 from {1}."), 
    GENERAL_CONFIGS_ARE_RELOADED("&7Configs are reloaded"), 
    GENERAL_LIMIT_REACHED("&aLimit reached. &7Limit will be reset after {0}"), 
    GENERAL_YOU_KILLED_A_PLAYER("&7You killed a player (&a{0}&7). You earned &a${1}&7. Your damage was: &a{2}"), 
    GENERAL_YOU_KILLED_BY_PLAYER("&7You killed by players (&a{0}&7). You lost &a${1}&7."), 
    GENERAL_KILLED_PLAYER_HAS_BYPASS("&7\u0423\u0431\u0438\u0442\u044b\u0439 \u0432\u0430\u043c\u0438 \u0438\u0433\u0440\u043e\u043a (&a{0}&7) \u0438\u043c\u0435\u0435\u0442 \u0431\u0430\u0439\u043f\u0430\u0441\u0441, \u043f\u043e\u044d\u0442\u043e\u043c\u0443 \u0432\u044b \u043d\u0435 \u043f\u043e\u043b\u0443\u0447\u0438\u043b\u0438 \u0441 \u043d\u0435\u0433\u043e \u0434\u0435\u043d\u0435\u0433."), 
    MULTIPLIER_SET_NEW_MULTIPLIER_VALUE("&7You set multiplier to &a{0}x&7. Time left: &a{1}"), 
    MULTIPLIER_GET_CURRENT_MULTIPLIER("&7Current multiplier value is &a{0}x&7. Time left: &a{1}"), 
    MULTIPLIER_CANCEL_CUSTOM_MULTIPLIER("&7You cancelled custom multiplier value. Set it to default value (&a1x&7)"), 
    MULTIPLIER_THERE_IS_NOT_CUSTOM_MULTIPLIER_SET("&7There is not custom multiplier set"), 
    MULTIPLIER_THE_MULTIPLIER_MUST_BE_GREATER_THAN_ZERO("&7The multiplier must be greater than 0"), 
    MULTIPLIER_THE_MINUTE_MUST_BE_GREATER_THAN_ZERO("&7The minute must be greater than 0"), 
    MULTIPLIER_INVALID_VALUE("&7Invalid value: Multiplier and minutes must be a positive number and greater than 0"), 
    COMMANDS_SHARED_THIS_COMMAND_ONLY_USABLE_BY_PLAYER("&7This command is only usable by player"), 
    COMMANDS_SHARED_THIS_COMMAND_ONLY_USABLE_BY_CONSOLE("&7This command is only usable by console"), 
    COMMANDS_SHARED_YOU_HAVE_NOT_ENOUGH_PERMISSION("&7You have not enough permission (&a{0}&7)"), 
    COMMANDS_SHARED_INVALID_VALUE("&7Invalid value: Must be on or off"), 
    COMMANDS_KM_MESSAGES_ENABLED("&7Kill messages &aenabled&7."), 
    COMMANDS_KM_MESSAGES_DISABLED("&7Kill messages &cdisabled&7."), 
    COMMANDS_KM_MESSAGES_CURRENTLY_ENABLED("&7The kill messages enabled. You can disable it with &a/km enable-messages off"), 
    COMMANDS_KM_MESSAGES_CURRENTLY_DISABLED("&7The kill messages disabled. You can enable it with &a/km enable-messages on"), 
    COMMANDS_KMADMIN_LIMIT_RESET("&7You reset all limit values to 0."), 
    COMMANDS_KMADMIN_COMMAND_MULTIPLIER_USAGE("&7Usage: &a/km multiplier &7<&aset&7, &aget&7, &acancel&7>"), 
    COMMANDS_KMADMIN_COMMAND_MULTIPLIER_SET_USAGE("&7Usage: &a/km multiplier set &7<&amultiplier value&7> <&aminute&7>"), 
    COMMANDS_KMADMIN_COMMAND_LIMIT_USAGE("&7Missing parameter. Usage: &a/km limit reset");
    
    private final String string;
    
    public static boolean isValid(final String str) {
        for (final LanguageString ls : values()) {
            if (ls.name().equals(str)) {
                return true;
            }
        }
        return false;
    }
    
    @Generated
    public String getString() {
        return this.string;
    }
    
    @Generated
    private LanguageString(final String string) {
        this.string = string;
    }
}
