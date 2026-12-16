// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.player.PlayerEvent;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;
import org.bukkit.event.player.PlayerItemBreakEvent;
import dev.lone.LoneLibs.armorequip.ArmorEquipEvent;
import org.bukkit.event.player.PlayerBucketFillEvent;
import org.bukkit.event.player.PlayerBucketEmptyEvent;
import org.bukkit.event.player.PlayerPickupItemEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.player.PlayerItemHeldEvent;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerFishEvent;
import org.bukkit.event.player.PlayerEditBookEvent;
import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.block.BlockBreakEvent;

public enum bw
{
    BLOCK_BREAK("block_break"), 
    ATTACK("attack"), 
    KILL("kill"), 
    INTERACT_ENTITY("interact.entity"), 
    INTERACT_LEFT("interact.left"), 
    INTERACT_LEFT_SHIFT("interact.left_shift"), 
    INTERACT_RIGHT("interact.right"), 
    INTERACT_RIGHT_SHIFT("interact.right_shift"), 
    INTERACT_MAINHAND_LEFT("interact_mainhand.left"), 
    INTERACT_MAINHAND_LEFT_SHIFT("interact_mainhand.left_shift"), 
    INTERACT_MAINHAND_RIGHT("interact_mainhand.right"), 
    INTERACT_MAINHAND_RIGHT_SHIFT("interact_mainhand.right_shift"), 
    INTERACT_OFFHAND_LEFT("interact_offhand.left"), 
    INTERACT_OFFHAND_LEFT_SHIFT("interact_offhand.left_shift"), 
    INTERACT_OFFHAND_RIGHT("interact_offhand.right"), 
    INTERACT_OFFHAND_RIGHT_SHIFT("interact_offhand.right_shift"), 
    DROP("drop"), 
    PICKUP("pickup"), 
    EAT("eat"), 
    DRINK("drink"), 
    BOW_SHOT("bow_shot"), 
    GUN_SHOT("gun_shot"), 
    GUN_NO_AMMO("gun_no_ammo"), 
    GUN_RELOAD("gun_reload"), 
    BOOK_WRITE("book_write"), 
    BOOK_READ("book_read"), 
    FISHING_START("fishing_start"), 
    FISHING_CAUGHT("fishing_caught"), 
    FISHING_FAILED("fishing_failed"), 
    FISHING_CANCEL("fishing_cancel"), 
    FISHING_BITE("fishing_bite"), 
    FISHING_IN_GROUND("fishing_in_ground"), 
    WEAR("wear"), 
    UNWEAR("unwear"), 
    HELD("held"), 
    UNHELD("unheld"), 
    HELD_OFFHAND("held_offhand"), 
    UNHELD_OFFHAND("unheld_offhand"), 
    ITEM_THROW("item_throw"), 
    ITEM_HIT_GROUND("item_hit_ground"), 
    ITEM_HIT_ENTITY("item_hit_entity"), 
    ITEM_BREAK("item_break"), 
    PLACED_BLOCK_INTERACT("placed_block.interact"), 
    PLACED_BLOCK_BREAK("placed_block.break"), 
    PLACED_FURNITURE_INTERACT("placed_furniture.interact"), 
    PLACED_FURNITURE_BREAK("placed_furniture.break"), 
    @Deprecated
    PLACED_ARMORSTAND_INTERACT("placed_armorstand.interact"), 
    @Deprecated
    PLACED_ARMORSTAND_BREAK("placed_armorstand.break"), 
    @Deprecated
    PLACED_ITEMFRAME_INTERACT("placed_itemframe.interact"), 
    @Deprecated
    PLACED_ITEMFRAME_BREAK("placed_itemframe.break"), 
    ITEM_FRAME_PUT_ITEM("item_frame.put_item"), 
    ITEM_FRAME_REMOVE_ITEM("item_frame.remove_item"), 
    ARMOR_STAND_PUT_ITEM("armor_stand.put_item"), 
    ARMOR_STAND_REMOVE_ITEM("armor_stand.remove_item"), 
    HOLDING_ITEM_PLAYER_DAMAGED_BY_ENTITY("holding_item.player_damaged_by_entity"), 
    HOLDING_ITEM_OFFHAND_PLAYER_DAMAGED_BY_ENTITY("holding_item_offhand.player_damaged_by_entity"), 
    EQUIPPED_ARMOR_ITEM_PLAYER_DAMAGED_BY_ENTITY("equipped_armor_item.player_damaged_by_entity"), 
    BUCKET_EMPTY("bucket_empty"), 
    BUCKET_FILL("bucket_fill");
    
    private final String text;
    
    private bw(final String text) {
        this.text = text;
    }
    
    @Override
    public String toString() {
        return this.text;
    }
    
    public void a(final BlockBreakEvent blockBreakEvent, final eL el, final ItemStack itemStack, final Player player) {
        el.a((Entity)player, this, ei -> ei.a(blockBreakEvent2, el2, itemStack2));
    }
    
    public void a(final cu cu, final eL el, final ItemStack itemStack, final Player player) {
        el.a((Entity)player, this, ei -> ei.a(cu2, el2, itemStack2));
    }
    
    public void a(final PlayerInteractEvent playerInteractEvent, final eL el, final ItemStack itemStack, final Player player) {
        el.a((Entity)player, this, ei -> ei.i(playerInteractEvent2, el2, itemStack2));
    }
    
    public void a(final EntityDamageByEntityEvent entityDamageByEntityEvent, final eL el, final ItemStack itemStack, final Player player) {
        el.a((Entity)player, this, ei -> ei.a(entityDamageByEntityEvent2, el2, itemStack2));
    }
    
    public void a(final EntityDeathEvent entityDeathEvent, final eL el, final ItemStack itemStack, final Player player) {
        el.a((Entity)player, this, ei -> ei.a(entityDeathEvent2, el2, itemStack2));
    }
    
    public void a(final PlayerInteractEntityEvent playerInteractEntityEvent, final eL el, final ItemStack itemStack, final Player player) {
        el.a((Entity)player, this, ei -> ei.a(playerInteractEntityEvent2, el2, itemStack2));
    }
    
    public void a(final PlayerDropItemEvent playerDropItemEvent, final eL el, final ItemStack itemStack, final Player player) {
        el.a((Entity)player, this, ei -> ei.a(playerDropItemEvent2, el2, itemStack2));
    }
    
    public void a(final EntityShootBowEvent entityShootBowEvent, final eL el, final ItemStack itemStack, final Player player) {
        el.a((Entity)player, this, ei -> ei.a(entityShootBowEvent2, el2, itemStack2));
    }
    
    public void a(final iF if1, final eL el, final ItemStack itemStack, final Player player) {
        el.a((Entity)player, this, ei -> ei.a(if2, el2, itemStack2));
    }
    
    public void a(final PlayerItemConsumeEvent playerItemConsumeEvent, final eL el, final ItemStack itemStack, final Player player) {
        el.a((Entity)player, this, ei -> ei.b(playerItemConsumeEvent2, el2, itemStack2));
    }
    
    public void a(final FoodLevelChangeEvent foodLevelChangeEvent, final eL el, final ItemStack itemStack, final Player player) {
        el.a((Entity)player, this, ei -> ei.a(foodLevelChangeEvent2, el2, itemStack2));
    }
    
    public void a(final PlayerEditBookEvent playerEditBookEvent, final eL el, final ItemStack itemStack, final Player player) {
        el.a((Entity)player, this, ei -> ei.a(playerEditBookEvent2, el2, itemStack2));
    }
    
    public void a(final PlayerFishEvent playerFishEvent, final eL el, final ItemStack itemStack, final Player player) {
        el.a((Entity)player, this, ei -> ei.a(playerFishEvent2, el2, itemStack2));
    }
    
    public void a(final InventoryClickEvent inventoryClickEvent, final eL el, final ItemStack itemStack, final Player player) {
        el.a((Entity)player, this, ei -> ei.e(inventoryClickEvent2, el2, itemStack2));
    }
    
    public void a(final ProjectileLaunchEvent projectileLaunchEvent, final eL el, final ItemStack itemStack, final Player player) {
        el.a((Entity)player, this, ei -> ei.a(projectileLaunchEvent2, el2, itemStack2));
    }
    
    public void a(final ProjectileHitEvent projectileHitEvent, final eL el, final ItemStack itemStack, final Player player) {
        el.a((Entity)player, this, ei -> ei.a(projectileHitEvent2, el2, itemStack2));
    }
    
    public void a(final PlayerItemHeldEvent playerItemHeldEvent, final eL el, final ItemStack itemStack, final Player player) {
        el.a((Entity)player, this, ei -> ei.a(playerItemHeldEvent2, el2, itemStack2));
    }
    
    public void a(final InventoryDragEvent inventoryDragEvent, final eL el, final ItemStack itemStack, final Player player) {
        el.a((Entity)player, this, ei -> ei.a(inventoryDragEvent2, el2, itemStack2));
    }
    
    public void a(final PlayerPickupItemEvent playerPickupItemEvent, final eL el, final ItemStack itemStack, final Player player) {
        el.a((Entity)player, this, ei -> ei.a(playerPickupItemEvent2, el2, itemStack2));
    }
    
    public void a(final PlayerBucketEmptyEvent playerBucketEmptyEvent, final eL el, final ItemStack itemStack, final Player player) {
        el.a((Entity)player, this, ei -> ei.a(playerBucketEmptyEvent2, el2, itemStack2));
    }
    
    public void a(final PlayerBucketFillEvent playerBucketFillEvent, final eL el, final ItemStack itemStack, final Player player) {
        el.a((Entity)player, this, ei -> ei.a(playerBucketFillEvent2, el2, itemStack2));
    }
    
    public void a(final ArmorEquipEvent armorEquipEvent, final eL el, final ItemStack itemStack, final Player player) {
        el.a((Entity)player, this, ei -> ei.a(armorEquipEvent2, el2, itemStack2));
    }
    
    public void a(final PlayerItemBreakEvent playerItemBreakEvent, final eL el, final ItemStack itemStack, final Player player) {
        el.a((Entity)player, this, ei -> ei.a(playerItemBreakEvent2, el2, itemStack2));
    }
    
    public void a(final PlayerSwapHandItemsEvent playerSwapHandItemsEvent, final eL el, final ItemStack itemStack, final Player player) {
        el.a((Entity)player, this, ei -> ei.a(playerSwapHandItemsEvent2, el2, itemStack2));
    }
    
    public void a(final PlayerEvent playerEvent, final eL el, final ItemStack itemStack, final Player player) {
        el.a((Entity)player, this, ei -> ei.a(playerEvent2, el2, itemStack2));
    }
    
    public void a(final eD ed, final eL el, final ItemStack itemStack) {
        el.a((Entity)ed.tM, this, ei -> ei.b(ed2, el2, itemStack2));
    }
    
    public void a(final eB eb, final eL el, final ItemStack itemStack) {
        el.a((Entity)eb.tJ, this, ei -> ei.b(eb2, el2, itemStack2));
    }
    
    public void a(final eE ee, final eL el, final ItemStack itemStack) {
        el.a((Entity)ee.tO, this, ei -> ei.b(ee2, el2, itemStack2));
    }
}
