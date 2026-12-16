// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import com.google.common.collect.Lists;
import java.util.List;
import java.util.Iterator;
import java.util.Set;
import org.bukkit.inventory.ItemStack;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.MetaItemStack;
import org.bukkit.entity.LivingEntity;
import org.bukkit.potion.PotionEffect;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.PotionMeta;
import com.earth2me.essentials.utils.VersionUtil;
import org.bukkit.Material;
import com.earth2me.essentials.utils.StringUtil;
import java.util.Locale;
import org.bukkit.potion.PotionEffectType;
import java.util.Map;
import com.earth2me.essentials.Potions;
import java.util.TreeSet;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandpotion extends EssentialsCommand
{
    public Commandpotion() {
        super("potion");
    }
    
    @Override
    protected void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        final ItemStack stack = user.getItemInHand();
        if (args.length == 0) {
            final Set<String> potionslist = new TreeSet<String>();
            for (final Map.Entry<String, PotionEffectType> entry : Potions.entrySet()) {
                final String potionName = entry.getValue().getName().toLowerCase(Locale.ENGLISH);
                if (potionslist.contains(potionName) || user.isAuthorized("essentials.potions." + potionName)) {
                    potionslist.add(entry.getKey());
                }
            }
            throw new NotEnoughArgumentsException(user.playerTl("potions", StringUtil.joinList(potionslist.toArray())));
        }
        boolean holdingPotion = stack.getType() == Material.POTION;
        if (!holdingPotion && VersionUtil.getServerBukkitVersion().isHigherThanOrEqualTo(VersionUtil.v1_9_R01)) {
            holdingPotion = (stack.getType() == Material.SPLASH_POTION || stack.getType() == Material.LINGERING_POTION);
        }
        if (holdingPotion) {
            PotionMeta pmeta = (PotionMeta)stack.getItemMeta();
            if (args[0].equalsIgnoreCase("clear")) {
                pmeta.clearCustomEffects();
                stack.setItemMeta((ItemMeta)pmeta);
            }
            else if (args[0].equalsIgnoreCase("apply") && user.isAuthorized("essentials.potion.apply")) {
                for (final PotionEffect effect : pmeta.getCustomEffects()) {
                    effect.apply((LivingEntity)user.getBase());
                }
            }
            else {
                if (args.length < 3) {
                    throw new NotEnoughArgumentsException();
                }
                final MetaItemStack mStack = new MetaItemStack(stack);
                for (final String arg : args) {
                    mStack.addPotionMeta(user.getSource(), true, arg, this.ess);
                }
                if (!mStack.completePotion()) {
                    user.sendTl("invalidPotion", new Object[0]);
                    throw new NotEnoughArgumentsException();
                }
                pmeta = (PotionMeta)mStack.getItemStack().getItemMeta();
                stack.setItemMeta((ItemMeta)pmeta);
            }
            return;
        }
        throw new TranslatableException("holdPotion", new Object[0]);
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            final List<String> options = Lists.newArrayList();
            options.add("clear");
            if (user.isAuthorized("essentials.potion.apply")) {
                options.add("apply");
            }
            for (final Map.Entry<String, PotionEffectType> entry : Potions.entrySet()) {
                final String potionName = entry.getValue().getName().toLowerCase(Locale.ENGLISH);
                if (user.isAuthorized("essentials.potions." + potionName)) {
                    options.add("effect:" + entry.getKey());
                }
            }
            return options;
        }
        if (args.length == 2 && args[0].startsWith("effect:")) {
            return Lists.newArrayList((Object[])new String[] { "power:1", "power:2", "power:3", "power:4", "amplifier:0", "amplifier:1", "amplifier:2", "amplifier:3" });
        }
        if (args.length == 3 && args[0].startsWith("effect:")) {
            final List<String> options = Lists.newArrayList();
            for (final String duration : Commandpotion.COMMON_DURATIONS) {
                options.add("duration:" + duration);
            }
            return options;
        }
        if (args.length == 4 && args[0].startsWith("effect:")) {
            return Lists.newArrayList((Object[])new String[] { "splash:true", "splash:false" });
        }
        return Collections.emptyList();
    }
}
