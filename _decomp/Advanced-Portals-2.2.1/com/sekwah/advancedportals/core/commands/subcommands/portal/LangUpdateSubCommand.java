// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.commands.subcommands.portal;

import com.sekwah.advancedportals.core.connector.containers.HasPermission;
import com.sekwah.advancedportals.core.permissions.Permissions;
import java.io.InputStream;
import java.util.List;
import java.util.Iterator;
import java.io.ByteArrayInputStream;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Map;
import com.sekwah.advancedportals.core.util.Lang;
import com.sekwah.advancedportals.core.connector.containers.CommandSenderContainer;
import com.sekwah.advancedportals.core.repository.ConfigRepository;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.AdvancedPortalsCore;
import com.sekwah.advancedportals.core.commands.SubCommand;

public class LangUpdateSubCommand implements SubCommand
{
    @Inject
    private AdvancedPortalsCore portalsCore;
    @Inject
    private ConfigRepository configRepository;
    
    @Override
    public void onCommand(final CommandSenderContainer sender, final String[] args) {
        if (args.length > 1 && args[1].equalsIgnoreCase("overwrite")) {
            this.portalsCore.getDataStorage().copyDefaultFile("lang/" + this.configRepository.getTranslation() + ".lang", true);
            sender.sendMessage(Lang.getPositivePrefix() + Lang.translate("translatedata.replaced"));
            Lang.loadLanguage(this.configRepository.getTranslation());
        }
        else {
            final Lang lang = Lang.instance;
            final Map<String, String> internalTranslation = lang.getInternalLanguageMap("en_GB");
            internalTranslation.putAll(lang.getInternalLanguageMap(this.configRepository.getTranslation()));
            final Map<String, String> currentTranslation = lang.getLanguageMap(this.configRepository.getTranslation());
            for (final Map.Entry<String, String> entry : currentTranslation.entrySet()) {
                internalTranslation.remove(entry.getKey());
            }
            final List<String> newTranslations = new ArrayList<String>();
            for (Map.Entry<String, String> entry2 : internalTranslation.entrySet()) {
                newTranslations.add((String)entry2.getKey() + "=" + (String)entry2.getValue());
            }
            final String appendText = String.join("\n", newTranslations);
            final InputStream translationFile = this.portalsCore.getDataStorage().loadResource("lang/" + this.configRepository.getTranslation() + ".lang");
            final String result = new BufferedReader(new InputStreamReader(translationFile)).lines().collect(Collectors.joining("\n"));
            final InputStream withExtras = new ByteArrayInputStream(result.concat("\n").concat(appendText).getBytes());
            this.portalsCore.getDataStorage().writeResource(withExtras, "lang/" + this.configRepository.getTranslation() + ".lang");
            Lang.loadLanguage(this.configRepository.getTranslation());
            sender.sendMessage(Lang.getPositivePrefix() + Lang.translateInsertVariables("translatedata.updated", newTranslations.size()));
        }
    }
    
    @Override
    public boolean hasPermission(final CommandSenderContainer sender) {
        return Permissions.LANG_UPDATE.hasPermission(sender);
    }
    
    @Override
    public List<String> onTabComplete(final CommandSenderContainer sender, final String[] args) {
        return null;
    }
    
    @Override
    public String getBasicHelpText() {
        return Lang.translate("command.lang.help");
    }
    
    @Override
    public String getDetailedHelpText() {
        return Lang.translate("command.lang.help");
    }
}
