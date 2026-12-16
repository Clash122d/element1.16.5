// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.editor;

import org.bukkit.inventory.ItemStack;
import org.bukkit.DyeColor;
import net.citizensnpcs.trait.WoolColor;
import org.bukkit.material.Dye;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.util.Messaging;
import net.citizensnpcs.trait.SheepTrait;
import org.bukkit.Material;
import org.bukkit.entity.Sheep;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.entity.Player;

public class SheepEquipper implements Equipper
{
    @Override
    public void equip(final Player equipper, final NPC toEquip) {
        final ItemStack hand = equipper.getInventory().getItemInHand();
        final Sheep sheep = (Sheep)toEquip.getEntity();
        if (hand.getType() == Material.SHEARS) {
            Messaging.sendTr((CommandSender)equipper, toEquip.getOrAddTrait(SheepTrait.class).toggleSheared() ? "citizens.editors.equipment.sheared-set" : "citizens.editors.equipment.sheared-stopped", toEquip.getName());
        }
        else if (hand.getType() != null && hand.getType().name().contains("INK_SAC")) {
            final Dye dye = (Dye)hand.getData();
            if (sheep.getColor() == dye.getColor()) {
                return;
            }
            final DyeColor color = dye.getColor();
            toEquip.getOrAddTrait(WoolColor.class).setColor(color);
            Messaging.sendTr((CommandSender)equipper, "citizens.editors.equipment.sheep-coloured", toEquip.getName(), color.name().toLowerCase().replace("_", " "));
            hand.setAmount(hand.getAmount() - 1);
        }
        else {
            toEquip.getOrAddTrait(WoolColor.class).setColor(DyeColor.WHITE);
            Messaging.sendTr((CommandSender)equipper, "citizens.editors.equipment.sheep-coloured", toEquip.getName(), "white");
        }
        equipper.getInventory().setItemInHand(hand);
    }
}
