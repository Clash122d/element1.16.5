// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.entity;

import com.fastasyncworldedit.core.configuration.Caption;
import com.fastasyncworldedit.core.internal.exception.FaweClipboardVersionMismatchException;
import com.sk89q.worldedit.EmptyClipboardException;
import com.fastasyncworldedit.core.util.MainUtil;
import java.io.File;
import com.fastasyncworldedit.core.Fawe;
import com.sk89q.worldedit.util.formatting.text.Component;
import java.util.Iterator;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.session.ClipboardHolder;
import com.sk89q.worldedit.extent.clipboard.BlockArrayClipboard;
import com.fastasyncworldedit.core.extent.clipboard.DiskOptimizedClipboard;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.fastasyncworldedit.core.configuration.Settings;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.regions.RegionSelector;
import com.sk89q.worldedit.IncompleteRegionException;
import com.fastasyncworldedit.core.regions.FaweMaskManager;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.internal.util.NonAbstractForCompatibility;
import com.sk89q.worldedit.internal.util.DeprecationUtil;
import com.sk89q.worldedit.math.Vector3;
import javax.annotation.Nullable;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.world.gamemode.GameMode;
import com.sk89q.worldedit.extent.inventory.BlockBag;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.blocks.BaseItemStack;
import com.sk89q.worldedit.util.HandSide;
import com.sk89q.worldedit.util.Direction;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.extension.platform.Actor;

public interface Player extends Entity, Actor
{
    World getWorld();
    
    boolean isHoldingPickAxe();
    
    Direction getCardinalDirection(final int yawOffset);
    
    BaseItemStack getItemInHand(final HandSide handSide);
    
    BaseBlock getBlockInHand(final HandSide handSide) throws WorldEditException;
    
    void giveItem(final BaseItemStack itemStack);
    
    BlockBag getInventoryBlockBag();
    
    GameMode getGameMode();
    
    void setGameMode(final GameMode gameMode);
    
    void findFreePosition(final Location searchPos);
    
    void setOnGround(final Location searchPos);
    
    void findFreePosition();
    
    boolean ascendLevel();
    
    boolean descendLevel();
    
    boolean ascendToCeiling(final int clearance);
    
    boolean ascendToCeiling(final int clearance, final boolean alwaysGlass);
    
    boolean ascendUpwards(final int distance);
    
    boolean ascendUpwards(final int distance, final boolean alwaysGlass);
    
    void floatAt(final int x, final int y, final int z, final boolean alwaysGlass);
    
    @Deprecated
    default Location getBlockIn() {
        return this.getBlockLocation();
    }
    
    Location getBlockOn();
    
    Location getBlockTrace(final int range, final boolean useLastBlock);
    
    Location getBlockTrace(final int range, final boolean useLastBlock, @Nullable final Mask stopMask);
    
    Location getBlockTraceFace(final int range, final boolean useLastBlock);
    
    Location getBlockTraceFace(final int range, final boolean useLastBlock, @Nullable final Mask stopMask);
    
    Location getBlockTrace(final int range);
    
    Location getSolidBlockTrace(final int range);
    
    Direction getCardinalDirection();
    
    boolean passThroughForwardWall(final int range);
    
    @Deprecated
    default void setPosition(final Vector3 pos, final float pitch, final float yaw) {
        this.trySetPosition(pos, pitch, yaw);
    }
    
    @NonAbstractForCompatibility(delegateName = "setPosition", delegateParams = { Vector3.class, float.class, float.class })
    default boolean trySetPosition(final Vector3 pos, final float pitch, final float yaw) {
        DeprecationUtil.checkDelegatingOverride(this.getClass());
        this.setPosition(pos, pitch, yaw);
        return true;
    }
    
     <B extends BlockStateHolder<B>> void sendFakeBlock(final BlockVector3 pos, @Nullable final B block);
    
    Region[] getAllowedRegions();
    
    Region[] getAllowedRegions(final FaweMaskManager.MaskType type);
    
    Region[] getDisallowedRegions();
    
    Region[] getDisallowedRegions(final FaweMaskManager.MaskType type);
    
    Region getLargestRegion();
    
    void setSelection(final Region region);
    
    default Region getSelection() throws IncompleteRegionException {
        return this.getSession().getSelection(this.getWorld());
    }
    
    default void setSelection(final RegionSelector selector) {
        this.getSession().setRegionSelector(this.getWorld(), selector);
    }
    
    default World getWorldForEditing() {
        return WorldEdit.getInstance().getPlatformManager().getWorldForEditing(this.getWorld());
    }
    
    default void unregister() {
        this.cancel(true);
        final LocalSession session = this.getSession();
        if (Settings.settings().CLIPBOARD.USE_DISK && Settings.settings().CLIPBOARD.DELETE_ON_LOGOUT) {
            final ClipboardHolder holder = session.getExistingClipboard();
            if (holder != null) {
                for (final Clipboard clipboard : holder.getClipboards()) {
                    DiskOptimizedClipboard doc;
                    if (clipboard instanceof final DiskOptimizedClipboard diskOptimizedClipboard) {
                        doc = diskOptimizedClipboard;
                    }
                    else {
                        if (!(clipboard instanceof BlockArrayClipboard) || !(((BlockArrayClipboard)clipboard).getParent() instanceof DiskOptimizedClipboard)) {
                            continue;
                        }
                        doc = (DiskOptimizedClipboard)((BlockArrayClipboard)clipboard).getParent();
                    }
                    WorldEdit.getInstance().getExecutorService().submit(() -> {
                        doc.close();
                        doc.getFile().delete();
                        return;
                    });
                }
            }
        }
        else if (Settings.settings().CLIPBOARD.DELETE_ON_LOGOUT || Settings.settings().CLIPBOARD.USE_DISK) {
            WorldEdit.getInstance().getExecutorService().submit(() -> session.setClipboard(null));
        }
        if (Settings.settings().HISTORY.DELETE_ON_LOGOUT) {
            session.clearHistory();
        }
    }
    
    void sendTitle(final Component title, final Component sub);
    
    default void loadClipboardFromDisk() {
        final File file = MainUtil.getFile(Fawe.platform().getDirectory(), Settings.settings().PATHS.CLIPBOARD + File.separator + this.getUniqueId() + ".bd");
        try {
            if (file.exists() && file.length() > 5L) {
                final LocalSession session = this.getSession();
                try {
                    if (session.getClipboard() != null) {
                        return;
                    }
                }
                catch (final EmptyClipboardException ex) {}
                final DiskOptimizedClipboard doc = DiskOptimizedClipboard.loadFromFile(file);
                final Clipboard clip = doc.toClipboard();
                final ClipboardHolder holder = new ClipboardHolder(clip);
                session.setClipboard(holder);
            }
        }
        catch (final FaweClipboardVersionMismatchException e) {
            this.print(e.getComponent());
        }
        catch (final RuntimeException e2) {
            this.print(Caption.of("fawe.error.clipboard.invalid", new Object[0]));
            e2.printStackTrace();
            this.print(Caption.of("fawe.error.stacktrace", new Object[0]));
            this.print(Caption.of("fawe.error.clipboard.load.failure", new Object[0]));
            this.print(Caption.of("fawe.error.clipboard.invalid.info", file.getName(), file.length()));
            this.print(Caption.of("fawe.error.stacktrace", new Object[0]));
        }
        catch (final Exception e3) {
            this.print(Caption.of("fawe.error.clipboard.invalid", new Object[0]));
            e3.printStackTrace();
            this.print(Caption.of("fawe.error.stacktrace", new Object[0]));
            this.print(Caption.of("fawe.error.no-failure", new Object[0]));
            this.print(Caption.of("fawe.error.clipboard.invalid.info", file.getName(), file.length()));
            this.print(Caption.of("fawe.error.stacktrace", new Object[0]));
        }
    }
}
