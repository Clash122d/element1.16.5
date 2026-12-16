// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customitems.data.items;

import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.EntityType;
import org.bukkit.plugin.Plugin;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Bukkit;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TranslatableComponent;
import ru.cwcode.cwutils.items.ItemStackUtils;
import org.bukkit.block.Block;
import org.bukkit.block.BlockState;
import ru.cwcode.cwutils.numbers.Rand;
import org.bukkit.block.CreatureSpawner;
import org.bukkit.Material;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.EventPriority;
import lombok.Generated;
import java.util.logging.Logger;

public class SpawnerBreakerTNT extends AbstractCustomTNT
{
    @Generated
    private static final Logger log;
    public static final String SPAWNER_BREAKER_TNT_TAG = "spawner_breaker_tnt";
    private double spawnerDropChance;
    private String baseSpawnerSNBT;
    
    public SpawnerBreakerTNT() {
        this.spawnerDropChance = 0.5;
        this.baseSpawnerSNBT = "{id:\"minecraft:spawner\",rtagDataVersion:16.03f,tag:{BlockEntityTag:{SpawnData:{id:\"{TYPE}\"},SpawnPotentials:[{Weight:1,Entity:{id:\"{TYPE}\"}}]}},Count:1b}";
    }
    
    @Override
    protected void initializeEventHandlers() {
        this.initializeExplosionHandler(EventPriority.MONITOR);
    }
    
    @Override
    protected String getTntTypeTag() {
        return "spawner_breaker_tnt";
    }
    
    @Override
    protected void handleExplosion(final EntityExplodeEvent event, final TNTPrimed tnt) {
        event.blockList().removeIf(block -> {
            if (block.getType() == Material.SPAWNER) {
                final BlockState patt1446$temp = block.getState();
                if (patt1446$temp instanceof final CreatureSpawner creatureSpawner) {
                    if (Rand.testChance(this.spawnerDropChance)) {
                        this.dropSpawnerItem(block, creatureSpawner);
                    }
                }
                block.setType(Material.AIR);
                return true;
            }
            else {
                return true;
            }
        });
    }
    
    private void dropSpawnerItem(final Block block, final CreatureSpawner creatureSpawner) {
        final EntityType spawnedType = creatureSpawner.getSpawnedType();
        final ItemStack spawnerItem = ItemStackUtils.fromSNBT(this.baseSpawnerSNBT.replace("{TYPE}", spawnedType.getKey().toString()));
        if (spawnerItem == null) {
            SpawnerBreakerTNT.log.warning("Cannot create spawner item");
            return;
        }
        spawnerItem.editMeta(itemMeta -> itemMeta.displayName(((TranslatableComponent)((TranslatableComponent)Component.translatable(Material.SPAWNER.getTranslationKey()).append((Component)Component.space())).append((Component)Component.translatable(Bukkit.getUnsafe().getTranslationKey(spawnedType)))).decoration(TextDecoration.ITALIC, TextDecoration.State.FALSE)));
        Bukkit.getScheduler().runTask((Plugin)this.plugin, () -> block.getLocation().getWorld().dropItemNaturally(block.getLocation().toCenterLocation(), spawnerItem));
    }
    
    static {
        log = Logger.getLogger(SpawnerBreakerTNT.class.getName());
    }
}
