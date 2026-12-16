// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import com.google.common.collect.Lists;
import java.util.List;
import org.bukkit.inventory.PlayerInventory;
import com.earth2me.essentials.utils.TriState;
import com.earth2me.essentials.craftbukkit.Inventories;
import org.bukkit.inventory.ItemStack;
import org.bukkit.enchantments.Enchantment;
import com.earth2me.essentials.utils.VersionUtil;
import org.bukkit.Material;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandhat extends EssentialsCommand
{
    public static final String PERM_PREFIX = "essentials.hat.prevent-type.";
    
    public Commandhat() {
        super("hat");
    }
    
    @Override
    protected void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (args.length != 0 && (args[0].contains("rem") || args[0].contains("off") || args[0].equalsIgnoreCase("0"))) {
            final PlayerInventory inv = user.getBase().getInventory();
            final ItemStack head = inv.getHelmet();
            if (head == null || head.getType() == Material.AIR) {
                user.sendTl("hatEmpty", new Object[0]);
            }
            else if (VersionUtil.getServerBukkitVersion().isHigherThan(VersionUtil.v1_9_4_R01) && head.getEnchantments().containsKey(Enchantment.BINDING_CURSE) && !user.isAuthorized("essentials.hat.ignore-binding")) {
                user.sendTl("hatCurse", new Object[0]);
            }
            else {
                final ItemStack air = new ItemStack(Material.AIR);
                inv.setHelmet(air);
                Inventories.addItem(user.getBase(), head);
                user.sendTl("hatRemoved", new Object[0]);
            }
            return;
        }
        final ItemStack hand = Inventories.getItemInMainHand(user.getBase());
        if (hand == null || hand.getType() == Material.AIR) {
            user.sendTl("hatFail", new Object[0]);
            return;
        }
        final TriState wildcard = user.isAuthorizedExact("essentials.hat.prevent-type.*");
        final TriState material = user.isAuthorizedExact("essentials.hat.prevent-type." + hand.getType().name().toLowerCase());
        if ((wildcard == TriState.TRUE && material != TriState.FALSE) || (wildcard != TriState.TRUE && material == TriState.TRUE)) {
            user.sendTl("hatFail", new Object[0]);
            return;
        }
        if (hand.getType().getMaxDurability() != 0) {
            user.sendTl("hatArmor", new Object[0]);
            return;
        }
        final PlayerInventory inv2 = user.getBase().getInventory();
        final ItemStack head2 = inv2.getHelmet();
        if (VersionUtil.getServerBukkitVersion().isHigherThan(VersionUtil.v1_9_4_R01) && head2 != null && head2.getEnchantments().containsKey(Enchantment.BINDING_CURSE) && !user.isAuthorized("essentials.hat.ignore-binding")) {
            user.sendTl("hatCurse", new Object[0]);
            return;
        }
        inv2.setHelmet(hand);
        Inventories.setItemInMainHand(user.getBase(), head2);
        user.sendTl("hatPlaced", new Object[0]);
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return Lists.newArrayList((Object[])new String[] { "remove", "wear" });
        }
        return Collections.emptyList();
    }
}
