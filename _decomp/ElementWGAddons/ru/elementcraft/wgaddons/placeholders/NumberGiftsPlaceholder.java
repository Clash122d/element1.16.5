// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.wgaddons.placeholders;

import org.bukkit.OfflinePlayer;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import net.milkbowl.vault.permission.Permission;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.wgaddons.configuration.NumberGiftsConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.Metadata;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00004
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010	\u001a\u00020
                                                   H\u0016J\b\u0010\u000b\u001a\u00020
                                                   H\u0016J\b\u0010\f\u001a\u00020
                                                   H\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020
                                                   2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020
                                                   H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u0013""" }, d2 = { "Lru/elementcraft/wgaddons/placeholders/NumberGiftsPlaceholder;", "Lme/clip/placeholderapi/expansion/PlaceholderExpansion;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/wgaddons/configuration/NumberGiftsConfiguration;", "permission", "Lnet/milkbowl/vault/permission/Permission;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lnet/milkbowl/vault/permission/Permission;)V", "getIdentifier", "", "getAuthor", "getVersion", "persist", "", "onRequest", "player", "Lorg/bukkit/OfflinePlayer;", "params", "element-wg-addons" })
public final class NumberGiftsPlaceholder extends PlaceholderExpansion
{
    @NotNull
    private final ConfigurationProvider<NumberGiftsConfiguration> configurationProvider;
    @NotNull
    private final Permission permission;
    
    @Inject
    public NumberGiftsPlaceholder(@NotNull final ConfigurationProvider<NumberGiftsConfiguration> configurationProvider, @NotNull final Permission permission) {
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)permission, "permission");
        this.configurationProvider = configurationProvider;
        this.permission = permission;
    }
    
    @NotNull
    public String getIdentifier() {
        return "numbergifts";
    }
    
    @NotNull
    public String getAuthor() {
        return "BoomEaro";
    }
    
    @NotNull
    public String getVersion() {
        return "1.0";
    }
    
    public boolean persist() {
        return true;
    }
    
    @NotNull
    public String onRequest(@NotNull final OfflinePlayer player, @NotNull final String params) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)params, "params");
        final String primaryGroup = this.permission.getPrimaryGroup((String)null, player);
        if (primaryGroup == null) {
            return "0";
        }
        final String group = primaryGroup;
        final Integer n = ((NumberGiftsConfiguration)this.configurationProvider.get()).getGroups().get(group);
        if (n != null) {
            final int value = n;
            return "" + value;
        }
        return "0";
    }
}
