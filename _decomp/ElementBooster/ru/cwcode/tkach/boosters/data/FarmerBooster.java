// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.boosters.data;

import org.bukkit.block.BlockState;
import org.bukkit.block.data.Ageable;
import org.bukkit.entity.Item;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import ru.cwcode.cwutils.numbers.Rand;
import org.bukkit.event.block.BlockDropItemEvent;
import ru.cwcode.cwutils.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.block.BlockBreakEvent;
import java.util.concurrent.atomic.AtomicBoolean;
import org.bukkit.Material;
import java.util.Set;

public class FarmerBooster extends BoosterData
{
    Set<Material> affected;
    private double dropBlockModifier;
    
    public FarmerBooster() {
        this.affected = Set.of(Material.CARROT);
        this.dropBlockModifier = 1.25;
        final AtomicBoolean lastBlockBreakIsFullyGrow = new AtomicBoolean();
        this.subscribe(BlockBreakEvent.class, EventPriority.MONITOR, (EventHandler.TemporaryEvent<BlockBreakEvent>)(event -> {
            if (event.isCancelled()) {
                return;
            }
            final BlockState patt868$temp = event.getBlock().getState();
            boolean newValue = false;
            Label_0051: {
                if (patt868$temp instanceof final Ageable ageable) {
                    if (ageable.getAge() == ageable.getMaximumAge()) {
                        newValue = true;
                        break Label_0051;
                    }
                }
                newValue = false;
            }
            lastBlockBreakIsFullyGrow.set(newValue);
        }));
        this.subscribe(BlockDropItemEvent.class, EventPriority.MONITOR, (EventHandler.TemporaryEvent<BlockDropItemEvent>)(event -> {
            if (event.isCancelled()) {
                return;
            }
            if (!lastBlockBreakIsFullyGrow.get()) {
                return;
            }
            final Player player = event.getPlayer();
            if (this.hasBooster(player)) {
                event.getItems().forEach(item -> {
                    final ItemStack itemStack = item.getItemStack();
                    if (this.affected.contains(itemStack.getType())) {
                        itemStack.setAmount((int)(itemStack.getAmount() * this.dropBlockModifier));
                        if (Rand.testChance(this.dropBlockModifier - (int)this.dropBlockModifier)) {
                            itemStack.add();
                        }
                    }
                });
            }
        }));
    }
}
