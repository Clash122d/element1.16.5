// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.portal;

import java.util.Objects;
import com.sekwah.advancedportals.core.serializeddata.PlayerLocation;
import com.sekwah.advancedportals.core.serializeddata.PlayerData;
import com.sekwah.advancedportals.core.warphandler.ActivationData;
import java.util.Random;
import com.sekwah.advancedportals.core.util.Lang;
import com.sekwah.advancedportals.core.warphandler.TriggerType;
import com.sekwah.advancedportals.core.connector.containers.PlayerContainer;
import java.util.Iterator;
import java.util.Comparator;
import com.sekwah.advancedportals.core.warphandler.Tag;
import java.util.Map;
import java.util.ArrayList;
import com.sekwah.advancedportals.core.repository.ConfigRepository;
import com.sekwah.advancedportals.core.services.PlayerDataServices;
import com.sekwah.advancedportals.core.serializeddata.DataTag;
import java.util.List;
import java.util.HashMap;
import com.sekwah.advancedportals.core.serializeddata.BlockLocation;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.registry.TagRegistry;
import com.sekwah.advancedportals.core.registry.TagTarget;

public class AdvancedPortal implements TagTarget
{
    @Inject
    private transient TagRegistry tagRegistry;
    private BlockLocation maxLoc;
    private BlockLocation minLoc;
    private final HashMap<String, String[]> args;
    private transient List<DataTag> portalTags;
    private transient boolean isSorted;
    @Inject
    private transient PlayerDataServices playerDataServices;
    @Inject
    transient ConfigRepository configRepository;
    
    public AdvancedPortal() {
        this.args = new HashMap<String, String[]>();
        this.portalTags = new ArrayList<DataTag>();
        this.isSorted = false;
        this.minLoc = new BlockLocation();
        this.maxLoc = new BlockLocation();
    }
    
    public AdvancedPortal(final BlockLocation minLoc, final BlockLocation maxLoc, final TagRegistry tagRegistry, final PlayerDataServices playerDataServices) {
        this.args = new HashMap<String, String[]>();
        this.portalTags = new ArrayList<DataTag>();
        this.isSorted = false;
        this.tagRegistry = tagRegistry;
        this.playerDataServices = playerDataServices;
        this.updateBounds(minLoc, maxLoc);
    }
    
    public BlockLocation getMaxLoc() {
        return this.maxLoc;
    }
    
    public BlockLocation getMinLoc() {
        return this.minLoc;
    }
    
    @Override
    public String[] getArgValues(final String argName) {
        return this.args.get(argName);
    }
    
    @Override
    public void setArgValues(final String argName, final String[] argValues) {
        this.isSorted = false;
        this.args.put(argName, argValues);
    }
    
    @Override
    public void addArg(final String argName, final String argValues) {
    }
    
    public void updatePortalTagList() {
        this.portalTags.clear();
        final int i = 0;
        for (final Map.Entry<String, String[]> entry : this.args.entrySet()) {
            this.portalTags.add(new DataTag(entry.getKey(), (String[])entry.getValue()));
        }
        this.portalTags.sort(Comparator.comparingInt(o -> {
            final Tag tagPriority$temp;
            final Tag tag = tagPriority$temp = this.tagRegistry.getTag(o.NAME);
            if (tagPriority$temp instanceof final Tag.OrderPriority tagPriority) {
                return tagPriority.getPriority().ordinal();
            }
            else {
                return Tag.Priority.NORMAL.ordinal();
            }
        }));
        this.isSorted = true;
    }
    
    @Override
    public void removeArg(final String arg) {
        this.isSorted = false;
        this.args.remove(arg);
    }
    
    public void updateBounds(final BlockLocation loc1, final BlockLocation loc2) {
        final int minX = Math.min(loc1.getPosX(), loc2.getPosX());
        final int minY = Math.min(loc1.getPosY(), loc2.getPosY());
        final int minZ = Math.min(loc1.getPosZ(), loc2.getPosZ());
        final int maxX = Math.max(loc1.getPosX(), loc2.getPosX());
        final int maxY = Math.max(loc1.getPosY(), loc2.getPosY());
        final int maxZ = Math.max(loc1.getPosZ(), loc2.getPosZ());
        this.minLoc = new BlockLocation(loc1.getWorldName(), minX, minY, minZ);
        this.maxLoc = new BlockLocation(loc2.getWorldName(), maxX, maxY, maxZ);
    }
    
    public ActivationResult activate(final PlayerContainer player, final TriggerType triggerType) {
        if (!this.isSorted) {
            this.updatePortalTagList();
        }
        final PlayerData playerData = this.playerDataServices.getPlayerData(player);
        if (playerData.hasJoinCooldown()) {
            final int cooldown = (int)Math.ceil(playerData.getJoinCooldownLeft() / 1000.0);
            player.sendMessage(Lang.translateInsertVariables("portal.cooldown.join", cooldown, Lang.translate((cooldown == 1) ? "time.second" : "time.seconds")));
            if (this.configRepository.playFailSound()) {
                final Random rand = new Random();
                player.playSound("block.portal.travel", 0.05f, rand.nextFloat() * 0.4f + 0.8f);
            }
            return ActivationResult.FAILED_DO_KNOCKBACK;
        }
        final ActivationData data = new ActivationData(triggerType);
        for (final DataTag portalTag : this.portalTags) {
            final Tag.Activation activationHandler = this.tagRegistry.getActivationHandler(portalTag.NAME, Tag.TagType.PORTAL);
            if (activationHandler != null) {
                final boolean preActivated = activationHandler.preActivated(this, player, data, this.getArgValues(portalTag.NAME));
                if (!preActivated) {
                    final Tag.Activation activation = activationHandler;
                    if (activation instanceof final Tag.DenyBehavior denyBehavior) {
                        if (denyBehavior.getDenyBehavior() == Tag.DenyBehavior.Behaviour.SILENT) {
                            return ActivationResult.FAILED_DO_NOTHING;
                        }
                    }
                    return ActivationResult.FAILED_DO_KNOCKBACK;
                }
                continue;
            }
        }
        for (final DataTag portalTag : this.portalTags) {
            final Tag.Activation activationHandler = this.tagRegistry.getActivationHandler(portalTag.NAME, Tag.TagType.PORTAL);
            if (activationHandler != null && !activationHandler.activated(this, player, data, this.getArgValues(portalTag.NAME))) {
                return ActivationResult.FAILED_DO_KNOCKBACK;
            }
        }
        for (final DataTag portalTag : this.portalTags) {
            final Tag.Activation activationHandler = this.tagRegistry.getActivationHandler(portalTag.NAME, Tag.TagType.PORTAL);
            if (activationHandler != null) {
                activationHandler.postActivated(this, player, data, this.getArgValues(portalTag.NAME));
            }
        }
        if (data.hasActivated()) {
            playerData.setPortalBlockCooldown(1000L);
            playerData.setInPortal(this.getName());
            return ActivationResult.SUCCESS;
        }
        return ActivationResult.FAILED_DO_KNOCKBACK;
    }
    
    public boolean isLocationInPortal(final BlockLocation loc) {
        return this.isLocationInPortal(loc, 0);
    }
    
    public boolean isLocationInPortal(final PlayerLocation loc) {
        return this.isLocationInPortal(loc.toBlockPos(), 0);
    }
    
    public boolean isLocationInPortal(final PlayerLocation loc, final int additionalArea) {
        return this.isLocationInPortal(loc.toBlockPos(), additionalArea);
    }
    
    public boolean isLocationInPortal(final BlockLocation loc, final int additionalArea) {
        final double playerX = loc.getPosX();
        final double playerY = loc.getPosY();
        final double playerZ = loc.getPosZ();
        return Objects.equals(loc.getWorldName(), this.minLoc.getWorldName()) && playerX >= this.minLoc.getPosX() - additionalArea && playerX < this.maxLoc.getPosX() + 1 + additionalArea && playerY >= this.minLoc.getPosY() - additionalArea && playerY < this.maxLoc.getPosY() + 1 + additionalArea && playerZ >= this.minLoc.getPosZ() - additionalArea && playerZ < this.maxLoc.getPosZ() + 1 + additionalArea;
    }
    
    public void setArgValues(final DataTag portalTag) {
        this.setArgValues(portalTag.NAME, portalTag.VALUES);
    }
    
    public ArrayList<DataTag> getArgs() {
        final ArrayList<DataTag> tagList = new ArrayList<DataTag>();
        for (final Map.Entry<String, String[]> entry : this.args.entrySet()) {
            tagList.add(new DataTag(entry.getKey(), (String[])entry.getValue()));
        }
        return tagList;
    }
    
    public boolean isTriggerBlock(final String blockMaterial) {
        final String[] triggerBlocks = this.getArgValues("triggerblock");
        if (triggerBlocks != null) {
            for (final String triggerBlock : triggerBlocks) {
                if (blockMaterial.equals(triggerBlock)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public String getName() {
        return this.getArgValues("name")[0];
    }
}
