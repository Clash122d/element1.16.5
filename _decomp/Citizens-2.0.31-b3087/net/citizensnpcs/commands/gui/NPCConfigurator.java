// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.commands.gui;

import org.bukkit.Material;
import java.util.function.Consumer;
import net.citizensnpcs.util.Util;
import com.google.common.collect.Maps;
import net.citizensnpcs.api.gui.InputMenus;
import net.citizensnpcs.api.gui.InventoryMenuSlot;
import java.util.Iterator;
import net.citizensnpcs.api.gui.CitizensInventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import net.citizensnpcs.api.gui.MenuContext;
import java.util.Map;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.inventory.InventoryType;
import net.citizensnpcs.api.gui.Menu;
import net.citizensnpcs.api.gui.InventoryMenuPage;

@Menu(title = "Configure NPC", type = InventoryType.CHEST, dimensions = { 5, 9 })
public class NPCConfigurator extends InventoryMenuPage
{
    private final NPC npc;
    private static final Map<Integer, ConfiguratorInfo> SLOT_MAP;
    
    private NPCConfigurator() {
        throw new UnsupportedOperationException();
    }
    
    public NPCConfigurator(final NPC npc) {
        this.npc = npc;
    }
    
    @Override
    public void initialise(final MenuContext ctx) {
        for (final Map.Entry<Integer, ConfiguratorInfo> entry : NPCConfigurator.SLOT_MAP.entrySet()) {
            final ConfiguratorInfo info = entry.getValue();
            final InventoryMenuSlot slot = ctx.getSlot(entry.getKey());
            slot.setItemStack(new ItemStack(info.material, 1));
            slot.setClickHandler(evt -> info.clickHandler.accept(new ConfiguratorEvent(ctx, this.npc, slot, evt)));
            info.clickHandler.accept(new ConfiguratorEvent(ctx, this.npc, slot, null));
        }
    }
    
    static {
        (SLOT_MAP = Maps.newHashMap()).put(0, new ConfiguratorInfo(Util.getFallbackMaterial("OAK_SIGN", "SIGN"), evt -> {
            evt.slot.setDescription("Edit NPC name\n" + evt.npc.getName());
            if (evt.event != null) {
                evt.ctx.getMenu().transition(InputMenus.stringSetter(() -> evt.npc.getName(), input -> evt.npc.setName(input)));
            }
        }));
    }
    
    private static class ConfiguratorEvent
    {
        private final MenuContext ctx;
        private final CitizensInventoryClickEvent event;
        private final NPC npc;
        private final InventoryMenuSlot slot;
        
        public ConfiguratorEvent(final MenuContext ctx, final NPC npc, final InventoryMenuSlot slot, final CitizensInventoryClickEvent evt) {
            this.ctx = ctx;
            this.npc = npc;
            this.slot = slot;
            this.event = evt;
        }
    }
    
    private static class ConfiguratorInfo
    {
        private final Consumer<ConfiguratorEvent> clickHandler;
        private final Material material;
        
        public ConfiguratorInfo(final Material mat, final Consumer<ConfiguratorEvent> con) {
            this.material = mat;
            this.clickHandler = con;
        }
    }
}
