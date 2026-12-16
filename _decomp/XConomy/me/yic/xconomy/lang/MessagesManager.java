// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.lang;

import java.io.IOException;
import java.io.File;
import me.yic.xconomy.XConomyLoad;
import me.yic.xconomy.adapter.comp.CConfig;
import me.yic.xconomy.XConomy;

public class MessagesManager
{
    private static final XConomy plugin;
    public static CConfig messageFile;
    public static CConfig langFile;
    public static Messages smessageList;
    
    public static void loadsysmess() {
        XConomy.getInstance().logger(null, 0, "Language: " + XConomyLoad.Config.LANGUAGE.toUpperCase());
        MessagesManager.langFile = new CConfig("/lang/sys", "/" + XConomyLoad.Config.LANGUAGE.toLowerCase() + ".yml");
    }
    
    public static void loadlangmess() {
        final File mfile = new File(XConomy.getInstance().getDataFolder(), "message.yml");
        boolean translate = false;
        if (!mfile.exists()) {
            try {
                if (!mfile.createNewFile()) {
                    MessagesManager.plugin.logger("create-language-file-fail", 1, null);
                }
                translate = true;
                MessagesManager.plugin.logger("create-language-file-success", 0, null);
            }
            catch (final IOException e) {
                e.printStackTrace();
                MessagesManager.plugin.logger("create-language-file-fail", 1, null);
            }
        }
        MessagesManager.messageFile = new CConfig(mfile);
        LanguagesManager.compare(XConomyLoad.Config.LANGUAGE, mfile);
        if (translate) {
            LanguagesManager.translatorName(mfile);
        }
    }
    
    public static String systemMessage(final String message) {
        return MessagesManager.langFile.getString(MessagesManager.smessageList.gettag(message));
    }
    
    public static String getAuthor() {
        if (XConomyLoad.Config.LANGUAGE.equalsIgnoreCase("Chinese") | XConomyLoad.Config.LANGUAGE.equalsIgnoreCase("ChineseTW")) {
            return "\u4f0aC";
        }
        return "YiC";
    }
    
    public static String getTranslatorS() {
        final String trm = MessagesManager.langFile.getString("translation-author");
        if (!trm.equalsIgnoreCase("None")) {
            return trm;
        }
        return null;
    }
    
    static {
        plugin = XConomy.getInstance();
        MessagesManager.smessageList = new Messages();
    }
}
