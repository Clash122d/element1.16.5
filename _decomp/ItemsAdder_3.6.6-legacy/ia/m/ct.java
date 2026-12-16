// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.Instrument;
import org.bukkit.block.data.type.Observer;
import org.bukkit.event.Event;
import dev.lone.LoneLibs.nbt.nbtapi.NBTItem;
import dev.lone.itemsadder.Main;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.GameMode;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.block.Block;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.block.BlockFace;
import org.bukkit.event.block.Action;
import org.bukkit.event.Event$Result;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.block.NotePlayEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.block.data.BlockData;
import org.bukkit.Note;
import org.bukkit.block.data.type.NoteBlock;
import org.bukkit.Material;
import org.bukkit.event.block.BlockPhysicsEvent;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

public final class cT implements U
{
    public void register(final Plugin plugin) {
        sf.a((Listener)this, plugin);
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    private void d(final BlockPhysicsEvent blockPhysicsEvent) {
        if (blockPhysicsEvent.getBlock().getType() != Material.NOTE_BLOCK) {
            return;
        }
        if (B(blockPhysicsEvent.getBlock())) {
            return;
        }
        final di b = G.k().b(blockPhysicsEvent.getBlock());
        if (b.isCustomBlock(blockPhysicsEvent.getBlock())) {
            blockPhysicsEvent.setCancelled(true);
            if (G.k().r(b.W(blockPhysicsEvent.getBlock())) != null) {
                rA.d(() -> ej.aw(blockPhysicsEvent2.getBlock()));
                this.w(blockPhysicsEvent.getBlock());
            }
            else {
                final NoteBlock noteBlock = (NoteBlock)blockPhysicsEvent.getBlock().getBlockData();
                final byte id = noteBlock.getNote().getId();
                int n;
                if (id == 0) {
                    n = 24;
                }
                else {
                    n = (byte)(id - 1);
                }
                noteBlock.setNote(new Note(n));
                blockPhysicsEvent.getBlock().setBlockData((BlockData)noteBlock, false);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    private void a(final NotePlayEvent notePlayEvent) {
        if (B(notePlayEvent.getBlock())) {
            return;
        }
        if (G.isCustomBlock(notePlayEvent.getBlock())) {
            notePlayEvent.setCancelled(true);
            return;
        }
        notePlayEvent.setCancelled(true);
        boolean b = false;
        final di b2 = G.k().b(notePlayEvent.getBlock());
        if (b2.P(notePlayEvent.getBlock())) {
            final byte b3 = b2.b(notePlayEvent.getBlock(), (byte)0);
            if (b3 != -1) {
                jr.jR().c(notePlayEvent.getBlock(), b3);
                notePlayEvent.setInstrument(jr.a(b3));
                b = true;
            }
        }
        if (!b) {
            final jv az = jr.jR().aZ(notePlayEvent.getBlock());
            if (az != null) {
                notePlayEvent.setInstrument(jr.a(az.GQ.getType()));
            }
        }
        this.y(notePlayEvent.getBlock());
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    private void g(final PlayerInteractEvent playerInteractEvent) {
        final Block clickedBlock = playerInteractEvent.getClickedBlock();
        if (clickedBlock == null || clickedBlock.getType() != Material.NOTE_BLOCK) {
            return;
        }
        if (playerInteractEvent.useInteractedBlock() == Event$Result.DENY || playerInteractEvent.useItemInHand() == Event$Result.DENY) {
            return;
        }
        final boolean customBlock = G.k().a(clickedBlock.getChunk()).isCustomBlock(clickedBlock);
        if (playerInteractEvent.getAction() == Action.LEFT_CLICK_BLOCK) {
            this.w(clickedBlock);
            if (iY.Gl && !customBlock && rm.ac(clickedBlock.getRelative(BlockFace.UP).getType())) {
                jr.jR().aZ(clickedBlock);
            }
        }
        else if (playerInteractEvent.getAction() == Action.RIGHT_CLICK_BLOCK) {
            final boolean b = playerInteractEvent.useItemInHand() != Event$Result.DENY;
            playerInteractEvent.setCancelled(true);
            if (B(clickedBlock)) {
                return;
            }
            if (playerInteractEvent.getPlayer().isSneaking() || customBlock) {
                this.a(playerInteractEvent.getPlayer().getInventory().getItemInMainHand(), playerInteractEvent, EquipmentSlot.HAND, b);
                this.a(playerInteractEvent.getPlayer().getInventory().getItemInOffHand(), playerInteractEvent, EquipmentSlot.OFF_HAND, b);
            }
            else {
                this.a(playerInteractEvent, true);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    private void a(final BlockBreakEvent blockBreakEvent) {
        if (sf.g(blockBreakEvent)) {
            return;
        }
        final Block block = blockBreakEvent.getBlock();
        if (block.getType() == Material.NOTE_BLOCK) {
            if (blockBreakEvent.getPlayer().getGameMode() == GameMode.SURVIVAL && G.isCustomBlock(block)) {
                return;
            }
            G.k().b(block).ae(block);
        }
        else {
            Block block2 = block.getRelative(BlockFace.UP);
            if (block2.getType() != Material.NOTE_BLOCK) {
                block2 = block.getRelative(BlockFace.DOWN);
            }
            if (block2.getType() != Material.NOTE_BLOCK) {
                return;
            }
            if (G.isCustomBlock(block2) && !G.c(block2.getLocation())) {
                this.A(block2);
                G.k().by.k(blockBreakEvent.getBlock().getLocation());
            }
            else {
                rA.b(() -> {
                    if (block3.getType() == Material.NOTE_BLOCK) {
                        this.x(block3);
                    }
                }, 1L);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    private void e(final BlockPlaceEvent blockPlaceEvent) {
        if (sf.j(blockPlaceEvent)) {
            return;
        }
        final Block blockPlaced = blockPlaceEvent.getBlockPlaced();
        final Block relative = blockPlaced.getRelative(BlockFace.UP);
        if (relative.getType() == Material.NOTE_BLOCK) {
            G.k().by.k(blockPlaced.getLocation());
        }
        if (cv.X(blockPlaceEvent.getPlayer())) {
            return;
        }
        if (blockPlaced.getType() == Material.NOTE_BLOCK) {
            if (G.isCustomBlock(blockPlaced)) {
                rA.b(() -> this.A(block), 1L);
                return;
            }
            if (!a(blockPlaced, blockPlaceEvent.getItemInHand(), (NoteBlock)blockPlaced.getBlockData())) {
                C(blockPlaced);
                return;
            }
            rA.b(() -> this.x(block2), 1L);
        }
        if (relative.getType() == Material.NOTE_BLOCK) {
            if (G.isCustomBlock(relative)) {
                rA.b(() -> this.A(block3), 1L);
            }
            else {
                rA.b(() -> this.x(block4), 1L);
            }
        }
        if (iY.Gl) {
            final Block relative2 = blockPlaced.getRelative(BlockFace.DOWN);
            if (relative2.getType() == Material.NOTE_BLOCK) {
                if (G.isCustomBlock(relative2)) {
                    rA.b(() -> this.A(block5), 1L);
                }
                else {
                    rA.b(() -> this.x(block6), 1L);
                }
            }
        }
    }
    
    private void a(final ItemStack itemStack, final PlayerInteractEvent playerInteractEvent, final EquipmentSlot equipmentSlot, final boolean b) {
        if (itemStack == null || itemStack.getType() == Material.AIR) {
            return;
        }
        final Block relative = playerInteractEvent.getClickedBlock().getRelative(playerInteractEvent.getBlockFace());
        final eS es = new eS(itemStack);
        if (!es.hd()) {
            if (sf.pO()) {
                return;
            }
            if (Main.Am) {
                final NBTItem nbtItem = new NBTItem(itemStack);
                if (nbtItem.hasNBTData() && nbtItem.hasKey("PublicBukkitValues") && nbtItem.getCompound("PublicBukkitValues").hasKey("slimefun:slimefun_item")) {
                    return;
                }
            }
            if (itemStack.getType().isBlock()) {
                if (sf.a((Event)new sh(relative, relative.getState(), playerInteractEvent.getClickedBlock(), itemStack, playerInteractEvent.getPlayer(), b))) {
                    mW.a(playerInteractEvent.getPlayer(), itemStack, equipmentSlot, playerInteractEvent.getClickedBlock(), playerInteractEvent.getBlockFace());
                }
            }
            else {
                mW.a(playerInteractEvent.getPlayer(), itemStack, equipmentSlot, playerInteractEvent.getClickedBlock(), playerInteractEvent.getBlockFace());
            }
        }
        else {
            if (!es.he()) {
                mW.a(playerInteractEvent.getPlayer(), itemStack, equipmentSlot, playerInteractEvent.getClickedBlock(), playerInteractEvent.getBlockFace());
            }
            if (rs.b(relative, playerInteractEvent.getPlayer()) && !rs.d(playerInteractEvent.getPlayer(), relative)) {
                if (es.he()) {
                    if (jr.aM(relative) && G.k().bj.a(playerInteractEvent.getPlayer(), itemStack, relative, playerInteractEvent.getClickedBlock(), false) == cw.PLACED) {
                        if (playerInteractEvent.getPlayer().getGameMode() != GameMode.CREATIVE) {
                            itemStack.setAmount(itemStack.getAmount() - 1);
                        }
                        if (playerInteractEvent.getPlayer().isSneaking() && playerInteractEvent.getClickedBlock().getType() == Material.NOTE_BLOCK) {
                            mW.a(playerInteractEvent.getPlayer(), equipmentSlot);
                        }
                        rs.a(relative, playerInteractEvent.getPlayer(), playerInteractEvent.getClickedBlock(), itemStack);
                    }
                }
                else if (es.hd() && itemStack.getType().isBlock()) {
                    sf.a((Event)new BlockPlaceEvent(relative, relative.getState(), playerInteractEvent.getClickedBlock(), itemStack, playerInteractEvent.getPlayer(), true, equipmentSlot));
                }
            }
        }
    }
    
    public void a(final PlayerInteractEvent playerInteractEvent, final boolean b) {
        if (playerInteractEvent.getHand() != EquipmentSlot.OFF_HAND) {
            final Block clickedBlock = playerInteractEvent.getClickedBlock();
            if (clickedBlock.getType() == Material.NOTE_BLOCK) {
                if (b && G.k().a(clickedBlock.getChunk()).isCustomBlock(clickedBlock)) {
                    return;
                }
                this.a(clickedBlock, playerInteractEvent.getAction(), true);
                this.w(clickedBlock);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    private void f(final BlockPlaceEvent blockPlaceEvent) {
        if (sf.j(blockPlaceEvent)) {
            return;
        }
        if (cv.X(blockPlaceEvent.getPlayer())) {
            return;
        }
        final Block block = blockPlaceEvent.getBlock();
        if (block.getType() == Material.NOTE_BLOCK && G.k().b(block).isCustomBlock(block)) {
            blockPlaceEvent.setCancelled(true);
        }
    }
    
    private void w(final Block block) {
        for (final BlockFace blockFace : rR.Uv) {
            final Block relative = block.getRelative(blockFace);
            if (relative.getType() == Material.OBSERVER && ((Observer)relative.getBlockData()).getFacing().getOppositeFace().equals((Object)blockFace)) {
                jQ.jW().l(relative, true);
                jQ.jW().bh(relative);
            }
        }
    }
    
    private void a(final Block block, final Action action, final boolean b) {
        final NoteBlock noteBlock = (NoteBlock)block.getBlockData();
        int id = noteBlock.getNote().getId();
        if (action == Action.RIGHT_CLICK_BLOCK) {
            ++id;
        }
        if (id > 24) {
            id = 0;
        }
        noteBlock.setInstrument(Instrument.PIANO);
        noteBlock.setNote(new Note(id));
        kY.ku().a(block, (BlockData)noteBlock, true);
        final di b2 = G.k().b(block);
        if (!b2.P(block)) {
            final Instrument bb = jr.jR().bb(block);
            if (bb != null) {
                b2.a(block, bb.getType());
            }
        }
        if (b) {
            sf.a((Event)new NotePlayEvent(block, noteBlock.getInstrument(), noteBlock.getNote()));
        }
    }
    
    private void x(final Block block) {
        this.a(block, jr.jR().bb(block).getType());
    }
    
    private void a(final Block block, final byte b) {
        G.k().b(block).a(block, b);
        this.y(block);
    }
    
    private void y(final Block block) {
        final NoteBlock noteBlock = (NoteBlock)block.getBlockData();
        noteBlock.setInstrument(Instrument.PIANO);
        block.setBlockData((BlockData)noteBlock, false);
    }
    
    private void z(final Block block) {
        final NoteBlock noteBlock = (NoteBlock)block.getBlockData();
        noteBlock.setInstrument(Instrument.PIANO);
        kY.ku().setBlockData(block, (BlockData)noteBlock);
    }
    
    private void A(final Block block) {
        final eJ r = G.k().r(G.k().b(block).W(block));
        if (r == null) {
            return;
        }
        r.aw(block);
    }
    
    private static boolean a(final Block block, final ItemStack itemStack, final NoteBlock noteBlock) {
        return itemStack.getType() == Material.NOTE_BLOCK || (noteBlock.getInstrument() == fh.aG(block.getRelative(BlockFace.DOWN)) && noteBlock.getNote().getId() == 0);
    }
    
    private static boolean B(final Block block) {
        return G.k().b(block).ad(block);
    }
    
    private static void C(final Block block) {
        G.k().b(block).b(block, true);
    }
}
