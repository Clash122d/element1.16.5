// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import org.bukkit.DyeColor;
import com.google.common.collect.Lists;
import java.util.List;
import org.bukkit.FireworkEffect;
import org.bukkit.util.Vector;
import org.bukkit.inventory.ItemStack;
import com.earth2me.essentials.MetaItemStack;
import com.earth2me.essentials.MobCompat;
import org.bukkit.entity.Firework;
import com.earth2me.essentials.utils.NumberUtil;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.FireworkMeta;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.utils.MaterialUtil;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandfirework extends EssentialsCommand
{
    public Commandfirework() {
        super("firework");
    }
    
    @Override
    protected void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (args.length == 0) {
            throw new NotEnoughArgumentsException();
        }
        final ItemStack stack = user.getItemInHand();
        if (!MaterialUtil.isFirework(stack.getType())) {
            throw new TranslatableException("holdFirework", new Object[0]);
        }
        if (args[0].equalsIgnoreCase("clear")) {
            final FireworkMeta fmeta = (FireworkMeta)stack.getItemMeta();
            fmeta.clearEffects();
            stack.setItemMeta((ItemMeta)fmeta);
            user.sendTl("fireworkEffectsCleared", new Object[0]);
        }
        else if (args.length > 1 && (args[0].equalsIgnoreCase("power") || args[0].equalsIgnoreCase("p"))) {
            final FireworkMeta fmeta = (FireworkMeta)stack.getItemMeta();
            try {
                final int power = Integer.parseInt(args[1]);
                fmeta.setPower((power > 3) ? 4 : power);
            }
            catch (final NumberFormatException e) {
                throw new TranslatableException("invalidFireworkFormat", new Object[] { args[1], args[0] });
            }
            stack.setItemMeta((ItemMeta)fmeta);
        }
        else if ((args[0].equalsIgnoreCase("fire") || args[0].equalsIgnoreCase("f")) && user.isAuthorized("essentials.firework.fire")) {
            int amount = 1;
            boolean direction = false;
            if (args.length > 1) {
                if (NumberUtil.isInt(args[1])) {
                    final int serverLimit = this.ess.getSettings().getSpawnMobLimit();
                    amount = Integer.parseInt(args[1]);
                    if (amount > serverLimit) {
                        amount = serverLimit;
                        user.sendTl("mobSpawnLimit", new Object[0]);
                    }
                }
                else {
                    direction = true;
                }
            }
            for (int i = 0; i < amount; ++i) {
                final Firework firework = (Firework)user.getWorld().spawnEntity(user.getLocation(), MobCompat.FIREWORK_ROCKET);
                final FireworkMeta fmeta2 = (FireworkMeta)stack.getItemMeta();
                if (direction) {
                    final Vector vector = user.getBase().getEyeLocation().getDirection().multiply(0.07);
                    if (fmeta2.getPower() > 1) {
                        fmeta2.setPower(1);
                    }
                    firework.setVelocity(vector);
                }
                firework.setFireworkMeta(fmeta2);
            }
        }
        else {
            final MetaItemStack mStack = new MetaItemStack(stack);
            for (final String arg : args) {
                try {
                    mStack.addFireworkMeta(user.getSource(), true, arg, this.ess);
                }
                catch (final Exception e2) {
                    user.sendTl("fireworkSyntax", new Object[0]);
                    throw e2;
                }
            }
            if (!mStack.isValidFirework()) {
                user.sendTl("fireworkSyntax", new Object[0]);
                throw new TranslatableException("fireworkColor", new Object[0]);
            }
            final FireworkMeta fmeta3 = (FireworkMeta)mStack.getItemStack().getItemMeta();
            final FireworkEffect effect = mStack.getFireworkBuilder().build();
            if (fmeta3.getEffects().size() > 0 && !user.isAuthorized("essentials.firework.multiple")) {
                throw new TranslatableException("multipleCharges", new Object[0]);
            }
            fmeta3.addEffect(effect);
            stack.setItemMeta((ItemMeta)fmeta3);
        }
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            final List<String> options = Lists.newArrayList();
            if (args[0].startsWith("color:")) {
                String prefix;
                if (args[0].contains(",")) {
                    prefix = args[0].substring(0, args[0].lastIndexOf(44) + 1);
                }
                else {
                    prefix = "color:";
                }
                for (final DyeColor color : DyeColor.values()) {
                    options.add(prefix + color.name().toLowerCase() + ",");
                }
                return options;
            }
            options.add("clear");
            options.add("power");
            options.add("color:");
            if (user.isAuthorized("essentials.firework.fire")) {
                options.add("fire");
            }
            return options;
        }
        else if (args.length == 2) {
            if (args[0].equals("power")) {
                return Lists.newArrayList((Object[])new String[] { "1", "2", "3", "4" });
            }
            if (args[0].equals("fire")) {
                return Lists.newArrayList((Object[])new String[] { "1" });
            }
            if (args[0].startsWith("color:")) {
                final List<String> options = Lists.newArrayList();
                if (!args[1].startsWith("fade:")) {
                    args[1] = "fade:";
                }
                String prefix;
                if (args[1].contains(",")) {
                    prefix = args[1].substring(0, args[1].lastIndexOf(44) + 1);
                }
                else {
                    prefix = "fade:";
                }
                for (final DyeColor color : DyeColor.values()) {
                    options.add(prefix + color.name().toLowerCase() + ",");
                }
                return options;
            }
            return Collections.emptyList();
        }
        else {
            if (args.length == 3 && args[0].startsWith("color:")) {
                return Lists.newArrayList((Object[])new String[] { "shape:star", "shape:ball", "shape:large", "shape:creeper", "shape:burst" });
            }
            if (args.length == 4 && args[0].startsWith("color:")) {
                return Lists.newArrayList((Object[])new String[] { "effect:trail", "effect:twinkle", "effect:trail,twinkle", "effect:twinkle,trail" });
            }
            return Collections.emptyList();
        }
    }
}
