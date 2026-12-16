// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.ndev.handlers;

import java.io.IOException;
import java.io.File;
import dev.norska.uar.UltimateAutoRestart;
import dev.norska.uar.config.CommentedConfiguration;

public class ConfigHandler
{
    private CommentedConfiguration configFile;
    private CommentedConfiguration msgFile;
    private CommentedConfiguration soundsFile;
    private CommentedConfiguration webhookFile;
    private CommentedConfiguration webhookPremium;
    
    public void generateFiles(final UltimateAutoRestart main) {
        final File file = new File(main.getDataFolder(), "config.yml");
        if (!file.exists()) {
            main.saveResource("config.yml", false);
        }
        this.configFile = CommentedConfiguration.loadConfiguration(file);
        try {
            this.configFile.syncWithConfig(file, main.getResource("config.yml"), "settings");
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        final File file2 = new File(main.getDataFolder(), "messages.yml");
        if (!file2.exists()) {
            main.saveResource("messages.yml", false);
        }
        this.msgFile = CommentedConfiguration.loadConfiguration(file2);
        try {
            this.msgFile.syncWithConfig(file2, main.getResource("messages.yml"), "no");
        }
        catch (final IOException e2) {
            e2.printStackTrace();
        }
        final File file3 = new File(main.getDataFolder(), "sounds.yml");
        if (!file3.exists()) {
            main.saveResource("sounds.yml", false);
        }
        this.soundsFile = CommentedConfiguration.loadConfiguration(file3);
        try {
            this.soundsFile.syncWithConfig(file3, main.getResource("sounds.yml"), "no");
        }
        catch (final IOException e3) {
            e3.printStackTrace();
        }
        final File file4 = new File(main.getDataFolder(), "webhook.yml");
        if (!file4.exists()) {
            main.saveResource("webhook.yml", false);
        }
        this.webhookFile = CommentedConfiguration.loadConfiguration(file4);
        try {
            this.webhookFile.syncWithConfig(file4, main.getResource("webhook.yml"), "no");
        }
        catch (final IOException e4) {
            e4.printStackTrace();
        }
        if (UltimateAutoRestart.premium) {
            final File file5 = new File(main.getDataFolder(), "webhook-premium.yml");
            if (!file5.exists()) {
                main.saveResource("webhook-premium.yml", false);
            }
            this.webhookPremium = CommentedConfiguration.loadConfiguration(file5);
            try {
                this.webhookPremium.syncWithConfig(file5, main.getResource("webhook-premium.yml"), "messages");
            }
            catch (final IOException e5) {
                e5.printStackTrace();
            }
        }
    }
    
    public CommentedConfiguration getConfigFile() {
        return this.configFile;
    }
    
    public CommentedConfiguration getMsgFile() {
        return this.msgFile;
    }
    
    public CommentedConfiguration getSoundsFile() {
        return this.soundsFile;
    }
    
    public CommentedConfiguration getWebhookFile() {
        return this.webhookFile;
    }
    
    public CommentedConfiguration getWebhookPremium() {
        return this.webhookPremium;
    }
}
