// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import com.earth2me.essentials.utils.EnumUtil;
import java.util.Collections;
import com.google.common.collect.Lists;
import java.util.List;
import org.bukkit.profile.PlayerProfile;
import com.earth2me.essentials.craftbukkit.Inventories;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.UUID;
import java.net.MalformedURLException;
import java.net.URL;
import com.google.gson.JsonObject;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.inventory.ItemStack;
import com.earth2me.essentials.utils.MaterialUtil;
import net.ess3.api.TranslatableException;
import com.google.gson.JsonParser;
import java.util.Base64;
import com.earth2me.essentials.User;
import org.bukkit.Server;
import org.bukkit.Material;
import java.util.regex.Pattern;

public class Commandskull extends EssentialsCommand
{
    private static final Pattern NAME_PATTERN;
    private static final Pattern URL_VALUE_PATTERN;
    private static final Pattern BASE_64_PATTERN;
    private static final Material SKULL_ITEM;
    private final boolean playerProfileSupported;
    
    public Commandskull() {
        super("skull");
        boolean playerProfileSupported = true;
        try {
            Class.forName("org.bukkit.profile.PlayerProfile");
        }
        catch (final ClassNotFoundException e) {
            playerProfileSupported = false;
        }
        this.playerProfileSupported = playerProfileSupported;
    }
    
    @Override
    protected void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        User player;
        if (args.length == 2) {
            player = this.getPlayer(server, args, 1, false, false);
        }
        else {
            player = user;
        }
        String owner;
        if (args.length > 0 && player.isAuthorized("essentials.skull.others")) {
            if (Commandskull.BASE_64_PATTERN.matcher(args[0]).matches()) {
                try {
                    final String decoded = new String(Base64.getDecoder().decode(args[0]));
                    final JsonObject jsonObject = JsonParser.parseString(decoded).getAsJsonObject();
                    final String url = jsonObject.getAsJsonObject("textures").getAsJsonObject("SKIN").get("url").getAsString();
                    owner = url.substring(url.lastIndexOf("/") + 1);
                }
                catch (final Exception e) {
                    throw new TranslatableException("skullInvalidBase64", new Object[0]);
                }
                if (!Commandskull.URL_VALUE_PATTERN.matcher(owner).matches()) {
                    throw new TranslatableException("skullInvalidBase64", new Object[0]);
                }
            }
            else {
                if (!Commandskull.NAME_PATTERN.matcher(args[0]).matches()) {
                    throw new TranslatableException("alphaNames", new Object[0]);
                }
                owner = args[0];
            }
        }
        else {
            owner = user.getName();
        }
        ItemStack itemSkull = user.getItemInHand();
        boolean spawn = false;
        SkullMeta metaSkull = null;
        Label_0328: {
            if (itemSkull == null || !MaterialUtil.isPlayerHead(itemSkull) || user != player) {
                if (user == player) {
                    if (!user.isAuthorized("essentials.skull.spawn")) {
                        throw new TranslatableException("invalidSkull", new Object[0]);
                    }
                }
                else if (!user.isAuthorized("essentials.skull.spawn.others")) {
                    throw new TranslatableException("invalidSkull", new Object[0]);
                }
                itemSkull = new ItemStack(Commandskull.SKULL_ITEM, 1, (short)3);
                metaSkull = (SkullMeta)itemSkull.getItemMeta();
                spawn = true;
                break Label_0328;
            }
            metaSkull = (SkullMeta)itemSkull.getItemMeta();
        }
        if (metaSkull.hasOwner() && !user.isAuthorized("essentials.skull.modify")) {
            throw new TranslatableException("noPermissionSkull", new Object[0]);
        }
        this.editSkull(user, player, itemSkull, metaSkull, owner, spawn);
    }
    
    private void editSkull(final User user, final User receive, final ItemStack stack, final SkullMeta skullMeta, final String owner, final boolean spawn) {
        this.ess.runTaskAsynchronously(() -> {
            String shortOwnerName;
            if (Commandskull.URL_VALUE_PATTERN.matcher(owner).matches()) {
                if (!this.playerProfileSupported) {
                    user.sendTl("unsupportedFeature", new Object[0]);
                    return;
                }
                else {
                    URL url;
                    try {
                        new URL("https://textures.minecraft.net/texture/" + owner);
                        final URL url2;
                        url = url2;
                    }
                    catch (final MalformedURLException e) {
                        throw new RuntimeException(e);
                    }
                    final PlayerProfile profile = this.ess.getServer().createPlayerProfile(UUID.randomUUID());
                    profile.getTextures().setSkin(url);
                    skullMeta.setOwnerProfile(profile);
                    shortOwnerName = owner.substring(0, 7);
                }
            }
            else {
                skullMeta.setOwner(owner);
                shortOwnerName = owner;
            }
            skullMeta.setDisplayName("§fSkull of " + shortOwnerName);
            this.ess.scheduleSyncDelayedTask(() -> {
                stack.setItemMeta((ItemMeta)skullMeta);
                if (spawn) {
                    Inventories.addItem(receive.getBase(), stack);
                    receive.sendTl("givenSkull", shortOwnerName);
                    if (user != receive) {
                        user.sendTl("givenSkullOther", receive.getDisplayName(), shortOwnerName);
                    }
                }
                else {
                    user.sendTl("skullChanged", shortOwnerName);
                }
            });
        });
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            if (user.isAuthorized("essentials.skull.others")) {
                return this.getPlayers(server, user);
            }
            return Lists.newArrayList((Object[])new String[] { user.getName() });
        }
        else {
            if (args.length != 2) {
                return Collections.emptyList();
            }
            if (user.isAuthorized("essentials.skull.others")) {
                return this.getPlayers(server, user);
            }
            return Lists.newArrayList((Object[])new String[] { user.getName() });
        }
    }
    
    static {
        NAME_PATTERN = Pattern.compile("^[A-Za-z0-9_]+$");
        URL_VALUE_PATTERN = Pattern.compile("^[0-9a-fA-F]{64}$");
        BASE_64_PATTERN = Pattern.compile("^[A-Za-z0-9+/=]{180}$");
        SKULL_ITEM = EnumUtil.getMaterial("PLAYER_HEAD", "SKULL_ITEM");
    }
}
