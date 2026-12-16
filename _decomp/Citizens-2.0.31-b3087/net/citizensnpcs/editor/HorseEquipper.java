// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.editor;

import net.citizensnpcs.util.NMS;
import org.bukkit.entity.Tameable;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.entity.Player;

public class HorseEquipper implements Equipper
{
    @Override
    public void equip(final Player equipper, final NPC toEquip) {
        final Tameable horse = (Tameable)toEquip.getEntity();
        NMS.openHorseScreen(horse, equipper);
    }
}
