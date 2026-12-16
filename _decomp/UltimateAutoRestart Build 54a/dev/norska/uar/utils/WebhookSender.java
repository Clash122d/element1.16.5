// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.utils;

import java.util.Iterator;
import java.io.IOException;
import org.bukkit.configuration.ConfigurationSection;
import java.awt.Color;
import java.util.Objects;
import java.util.Date;
import java.text.SimpleDateFormat;
import dev.norska.uar.UltimateAutoRestart;

public class WebhookSender
{
    public static void sendWebhook(final UltimateAutoRestart main, final String type) {
        if (UltimateAutoRestart.premium) {
            final SimpleDateFormat formatter = new SimpleDateFormat(main.getNHandler().getCacheHandler().getWebhookTimestampPlaceholder());
            final Date now = new Date();
            final String timestamp = formatter.format(now);
            final DiscordWebhook webhook = new DiscordWebhook(main.getNHandler().getConfigurationHandler().getWebhookPremium().getString("webhook.url"));
            if (main.getNHandler().getConfigurationHandler().getWebhookPremium().getBoolean("messages." + type + ".settings.content.enabled")) {
                webhook.setContent(Objects.requireNonNull(main.getNHandler().getConfigurationHandler().getWebhookPremium().getString("messages." + type + ".settings.content.message")).replace("{TIMESTAMP}", timestamp));
            }
            webhook.setAvatarUrl(main.getNHandler().getConfigurationHandler().getWebhookPremium().getString("messages." + type + ".settings.avatarURL"));
            webhook.setUsername(main.getNHandler().getConfigurationHandler().getWebhookPremium().getString("messages." + type + ".settings.username"));
            webhook.setTts(main.getNHandler().getConfigurationHandler().getWebhookPremium().getBoolean("messages." + type + ".settings.textToSpeech"));
            if (main.getNHandler().getConfigurationHandler().getWebhookPremium().getBoolean("messages." + type + ".settings.embed.enabled")) {
                final DiscordWebhook.EmbedObject embed = new DiscordWebhook.EmbedObject();
                embed.setTitle(Objects.requireNonNull(main.getNHandler().getConfigurationHandler().getWebhookPremium().getString("messages." + type + ".settings.embed.title")).replace("{TIMESTAMP}", timestamp)).setDescription(Objects.requireNonNull(main.getNHandler().getConfigurationHandler().getWebhookPremium().getString("messages." + type + ".settings.embed.description")).replace("{TIMESTAMP}", timestamp)).setColor(Color.decode(Objects.requireNonNull(main.getNHandler().getConfigurationHandler().getWebhookPremium().getString("messages." + type + ".settings.embed.color")))).setThumbnail(main.getNHandler().getConfigurationHandler().getWebhookPremium().getString("messages." + type + ".settings.embed.thumbnail"));
                if (main.getNHandler().getConfigurationHandler().getWebhookPremium().getBoolean("messages." + type + ".settings.embed.footer.enabled")) {
                    embed.setFooter(Objects.requireNonNull(main.getNHandler().getConfigurationHandler().getWebhookPremium().getString("messages." + type + ".settings.embed.footer.message")).replace("{TIMESTAMP}", timestamp), main.getNHandler().getConfigurationHandler().getWebhookPremium().getString("messages." + type + ".settings.embed.footer.image"));
                }
                if (main.getNHandler().getConfigurationHandler().getWebhookPremium().getBoolean("messages." + type + ".settings.embed.author.enabled")) {
                    embed.setAuthor(Objects.requireNonNull(main.getNHandler().getConfigurationHandler().getWebhookPremium().getString("messages." + type + ".settings.embed.author.message")).replace("{TIMESTAMP}", timestamp), main.getNHandler().getConfigurationHandler().getWebhookPremium().getString("messages." + type + ".settings.embed.author.link"), main.getNHandler().getConfigurationHandler().getWebhookPremium().getString("messages." + type + ".settings.embed.author.image"));
                }
                if (main.getNHandler().getConfigurationHandler().getWebhookPremium().getBoolean("messages." + type + ".settings.embed.url.enabled")) {
                    embed.setUrl(main.getNHandler().getConfigurationHandler().getWebhookPremium().getString("messages." + type + ".settings.embed.url.link"));
                }
                if (main.getNHandler().getConfigurationHandler().getWebhookPremium().isConfigurationSection("messages." + type + ".settings.embed.fields")) {
                    for (final String field : Objects.requireNonNull(main.getNHandler().getConfigurationHandler().getWebhookPremium().getConfigurationSection("messages." + type + ".settings.embed.fields")).getKeys(false)) {
                        embed.addField(Objects.requireNonNull(main.getNHandler().getConfigurationHandler().getWebhookPremium().getString("messages." + type + ".settings.embed.fields." + field + ".title")).replace("{TIMESTAMP}", timestamp), Objects.requireNonNull(main.getNHandler().getConfigurationHandler().getWebhookPremium().getString("messages." + type + ".settings.embed.fields." + field + ".description")).replace("{TIMESTAMP}", timestamp), main.getNHandler().getConfigurationHandler().getWebhookPremium().getBoolean("messages." + type + ".settings.embed.fields." + field + ".inline"));
                    }
                }
                webhook.addEmbed(embed);
            }
            try {
                webhook.execute();
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
        else {
            final DiscordWebhook webhook2 = new DiscordWebhook(main.getNHandler().getConfigurationHandler().getWebhookFile().getString("webhook.url"));
            webhook2.setUsername("UltimateAutoRestart");
            webhook2.addEmbed(new DiscordWebhook.EmbedObject().setDescription(main.getNHandler().getConfigurationHandler().getWebhookFile().getString("messages." + type + ".content")).setThumbnail("https://i.imgur.com/ngZFpUl.png").setAuthor("UltimateAutoRestart", "https://norska.dev/r/spigot/uar/", "https://i.imgur.com/ecamIyC.png"));
            try {
                webhook2.execute();
            }
            catch (final IOException e2) {
                e2.printStackTrace();
            }
        }
    }
}
