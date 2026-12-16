// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.hooks;

import net.skinsrestorer.bukkit.utils.SkinApplyBukkitAdapter;
import org.bukkit.entity.Player;
import net.skinsrestorer.api.PropertyUtils;
import java.util.Optional;
import net.skinsrestorer.api.exception.DataRequestException;
import net.skinsrestorer.api.property.SkinProperty;
import net.skinsrestorer.api.property.SkinIdentifier;
import java.util.Locale;
import org.bukkit.OfflinePlayer;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.injector.Injector;
import org.bukkit.plugin.PluginDescriptionFile;
import net.skinsrestorer.shared.log.SRLogger;
import net.skinsrestorer.api.SkinsRestorer;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;

public class SRPlaceholderAPIExpansion extends PlaceholderExpansion
{
    private static final String STEVE_URL = "https://textures.minecraft.net/texture/6d3b06c38504ffc0229b9492147c69fcf59fd2ed7885f78502152f77b4d50de1";
    private static final String ALEX_URL = "https://textures.minecraft.net/texture/fb9ab3483f8106ecc9e76bd47c71312b0f16a58784d606864f3b3e9cb1fd7b6c";
    private static final String ERROR_MESSAGE = "Error";
    private final SkinsRestorer api;
    private final SRLogger logger;
    private final PluginDescriptionFile description;
    private final Injector injector;
    
    @NotNull
    public String getIdentifier() {
        return "skinsrestorer";
    }
    
    @NotNull
    public String getAuthor() {
        return String.join(", ", this.description.getAuthors());
    }
    
    @NotNull
    public String getVersion() {
        return this.description.getVersion();
    }
    
    public boolean persist() {
        return true;
    }
    
    public String onRequest(final OfflinePlayer offlinePlayer, @NotNull String params) {
        params = params.toLowerCase(Locale.ROOT);
        if (params.startsWith("skin_name")) {
            if (offlinePlayer == null) {
                return "Error";
            }
            final Optional<SkinIdentifier> skin = this.api.getPlayerStorage().getSkinIdOfPlayer(offlinePlayer.getUniqueId());
            if (skin.isPresent()) {
                return skin.get().getIdentifier();
            }
            if (params.startsWith("skin_name_")) {
                final String subString = params.substring("skin_name_".length());
                if (subString.equalsIgnoreCase("or_empty")) {
                    return "";
                }
                if (subString.equalsIgnoreCase("or_player_name")) {
                    return offlinePlayer.getName();
                }
            }
            return "Error";
        }
        else if (params.startsWith("texture_url")) {
            if (offlinePlayer == null) {
                return "Error";
            }
            try {
                final Optional<SkinProperty> skin2 = this.getCurrentProperties(offlinePlayer);
                if (skin2.isPresent()) {
                    return this.extractUrl(skin2.get());
                }
                if (params.startsWith("texture_url_")) {
                    final String subString = params.substring("texture_url_".length());
                    if (subString.equalsIgnoreCase("or_empty")) {
                        return "";
                    }
                    if (subString.equalsIgnoreCase("or_steve")) {
                        return "https://textures.minecraft.net/texture/6d3b06c38504ffc0229b9492147c69fcf59fd2ed7885f78502152f77b4d50de1";
                    }
                    if (subString.equalsIgnoreCase("or_alex")) {
                        return "https://textures.minecraft.net/texture/fb9ab3483f8106ecc9e76bd47c71312b0f16a58784d606864f3b3e9cb1fd7b6c";
                    }
                }
            }
            catch (final DataRequestException e) {
                this.logger.severe("Failed to get skin data of player " + offlinePlayer.getUniqueId(), e);
            }
            return "Error";
        }
        else {
            if (!params.startsWith("texture_id")) {
                return null;
            }
            if (offlinePlayer == null) {
                return "Error";
            }
            try {
                final Optional<SkinProperty> skin2 = this.getCurrentProperties(offlinePlayer);
                if (skin2.isPresent()) {
                    return this.extractUrlStripped(skin2.get());
                }
                if (params.startsWith("texture_id_")) {
                    final String subString = params.substring("texture_id_".length());
                    if (subString.equalsIgnoreCase("or_empty")) {
                        return "";
                    }
                    if (subString.equalsIgnoreCase("or_steve")) {
                        return "https://textures.minecraft.net/texture/6d3b06c38504ffc0229b9492147c69fcf59fd2ed7885f78502152f77b4d50de1";
                    }
                    if (subString.equalsIgnoreCase("or_alex")) {
                        return "https://textures.minecraft.net/texture/fb9ab3483f8106ecc9e76bd47c71312b0f16a58784d606864f3b3e9cb1fd7b6c";
                    }
                }
            }
            catch (final DataRequestException e) {
                this.logger.severe("Failed to get skin data of player " + offlinePlayer.getUniqueId(), e);
            }
            return "Error";
        }
    }
    
    private String extractUrl(final SkinProperty property) {
        return PropertyUtils.getSkinTextureUrl(property);
    }
    
    private String extractUrlStripped(final SkinProperty property) {
        return PropertyUtils.getSkinTextureUrlStripped(property);
    }
    
    private Optional<SkinProperty> getCurrentProperties(final OfflinePlayer offlinePlayer) throws DataRequestException {
        if (offlinePlayer instanceof Player) {
            final Player player = (Player)offlinePlayer;
            return this.injector.getSingleton(SkinApplyBukkitAdapter.class).getSkinProperty(player);
        }
        return this.api.getPlayerStorage().getSkinForPlayer(offlinePlayer.getUniqueId(), offlinePlayer.getName());
    }
    
    public SRPlaceholderAPIExpansion(final SkinsRestorer api, final SRLogger logger, final PluginDescriptionFile description, final Injector injector) {
        this.api = api;
        this.logger = logger;
        this.description = description;
        this.injector = injector;
    }
}
