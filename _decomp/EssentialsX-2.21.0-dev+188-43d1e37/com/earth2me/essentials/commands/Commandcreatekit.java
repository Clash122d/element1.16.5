// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import com.earth2me.essentials.libs.configurate.ConfigurationNodeFactory;
import com.earth2me.essentials.libs.configurate.loader.AbstractConfigurationLoader;
import java.util.concurrent.CompletableFuture;
import com.earth2me.essentials.libs.configurate.ConfigurationNode;
import java.util.logging.Level;
import com.earth2me.essentials.utils.DateUtil;
import com.earth2me.essentials.I18n;
import java.util.Collections;
import com.earth2me.essentials.utils.PasteUtil;
import com.earth2me.essentials.libs.configurate.yaml.NodeStyle;
import java.io.Writer;
import java.io.BufferedWriter;
import com.earth2me.essentials.libs.configurate.yaml.YamlConfigurationLoader;
import java.io.StringWriter;
import com.earth2me.essentials.CommandSource;
import java.util.List;
import org.bukkit.inventory.ItemStack;
import com.earth2me.essentials.libs.snakeyaml.external.biz.base64Coder.Base64Coder;
import org.bukkit.Material;
import net.ess3.api.TranslatableException;
import net.ess3.provider.SerializationProvider;
import java.util.ArrayList;
import com.earth2me.essentials.craftbukkit.Inventories;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandcreatekit extends EssentialsCommand
{
    public Commandcreatekit() {
        super("createkit");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (args.length != 2) {
            throw new NotEnoughArgumentsException();
        }
        final long delay = Long.parseLong(args[1]);
        final String kitname = args[0];
        final ItemStack[] items = Inventories.getInventory(user.getBase(), true);
        final List<String> list = new ArrayList<String>();
        final SerializationProvider serializationProvider = this.ess.provider(SerializationProvider.class);
        boolean useSerializationProvider = this.ess.getSettings().isUseBetterKits();
        if (useSerializationProvider && serializationProvider == null) {
            this.ess.showError(user.getSource(), new TranslatableException("createKitUnsupported", new Object[0]), commandLabel);
            useSerializationProvider = false;
        }
        for (final ItemStack is : items) {
            if (is != null && is.getType() != null && is.getType() != Material.AIR) {
                String serialized;
                if (useSerializationProvider) {
                    serialized = "@" + Base64Coder.encodeLines(serializationProvider.serializeItem(is));
                }
                else {
                    serialized = this.ess.getItemDb().serialize(is);
                }
                list.add(serialized);
            }
        }
        if (!this.ess.getSettings().isPastebinCreateKit()) {
            this.ess.getKits().addKit(kitname, list, delay);
            user.sendTl("createdKit", kitname, list.size(), delay);
        }
        else {
            this.uploadPaste(user.getSource(), kitname, delay, list);
        }
    }
    
    private void uploadPaste(final CommandSource sender, final String kitName, final long delay, final List<String> list) {
        this.ess.runTaskAsynchronously(() -> {
            try {
                final StringWriter sw = new StringWriter();
                final YamlConfigurationLoader loader = ((AbstractConfigurationLoader.Builder<YamlConfigurationLoader.Builder, L>)YamlConfigurationLoader.builder()).sink(() -> new BufferedWriter(sw)).indent(2).nodeStyle(NodeStyle.BLOCK).build();
                final ConfigurationNode config = ((ConfigurationNodeFactory<ConfigurationNode>)loader).createNode();
                config.node("kits", kitName, "delay").set(delay);
                config.node("kits", kitName, "items").set(list);
                sw.append("# Copy the kit code below into the kits section in your config.yml file\n");
                loader.save(config);
                final String fileContents = sw.toString();
                new PasteUtil.PasteFile("kit_" + kitName + ".yml", fileContents);
                final PasteUtil.PasteFile o;
                final CompletableFuture<PasteUtil.PasteResult> future = PasteUtil.createPaste(Collections.singletonList(o));
                future.thenAccept(result -> {
                    if (result != null) {
                        final String separator = I18n.tlLiteral("createKitSeparator", new Object[0]);
                        final String delayFormat = (delay <= 0L) ? "0" : DateUtil.formatDateDiff(System.currentTimeMillis() + delay * 1000L);
                        sender.sendMessage(separator);
                        sender.sendTl("createKitSuccess", kitName, delayFormat, result.getPasteUrl());
                        sender.sendMessage(separator);
                        if (this.ess.getSettings().isDebug()) {
                            this.ess.getLogger().info(sender.getSender().getName() + " created a kit: " + result.getPasteUrl());
                        }
                    }
                    return;
                });
                future.exceptionally(throwable -> {
                    sender.sendTl("createKitFailed", kitName);
                    this.ess.getLogger().log(Level.SEVERE, "Error creating kit: ", throwable);
                    return null;
                });
            }
            catch (final Exception e) {
                sender.sendTl("createKitFailed", kitName);
                this.ess.getLogger().log(Level.SEVERE, "Error creating kit: ", e);
            }
        });
    }
}
