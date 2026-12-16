// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bukkit.features;

import me.neznamy.tab.shared.cpu.TabFeature;
import java.util.Iterator;
import me.neznamy.tab.platforms.bukkit.nms.datawatcher.DataWatcher;
import me.neznamy.tab.platforms.bukkit.nms.datawatcher.DataWatcherItem;
import java.util.ArrayList;
import java.util.List;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.ProtocolVersion;
import java.util.HashMap;
import me.neznamy.tab.platforms.bukkit.nms.NMSStorage;
import java.util.Map;
import me.neznamy.tab.shared.features.interfaces.QuitEventListener;
import me.neznamy.tab.shared.features.interfaces.RawPacketFeature;

public class PetFix implements RawPacketFeature, QuitEventListener
{
    private int PET_OWNER_POSITION;
    private Map<String, Long> lastInteractFix;
    private NMSStorage nms;
    
    public PetFix(final NMSStorage nms) {
        this.PET_OWNER_POSITION = this.getPetOwnerPosition();
        this.lastInteractFix = new HashMap<String, Long>();
        this.nms = nms;
    }
    
    private int getPetOwnerPosition() {
        if (ProtocolVersion.SERVER_VERSION.getMinorVersion() >= 15) {
            return 17;
        }
        if (ProtocolVersion.SERVER_VERSION.getMinorVersion() >= 14) {
            return 16;
        }
        if (ProtocolVersion.SERVER_VERSION.getMinorVersion() >= 10) {
            return 14;
        }
        return 13;
    }
    
    @Override
    public Object onPacketReceive(final TabPlayer sender, final Object packet) throws Throwable {
        if (this.nms.PacketPlayInUseEntity.isInstance(packet)) {
            if (this.lastInteractFix.containsKey(sender.getName()) && System.currentTimeMillis() - this.lastInteractFix.get(sender.getName()) < 5L) {
                return null;
            }
            if (this.nms.PacketPlayInUseEntity_ACTION.get(packet).toString().equals("INTERACT")) {
                this.lastInteractFix.put(sender.getName(), System.currentTimeMillis());
            }
        }
        return packet;
    }
    
    @Override
    public void onPacketSend(final TabPlayer receiver, final Object packet) throws Throwable {
        if (this.nms.PacketPlayOutEntityMetadata.isInstance(packet)) {
            final List<Object> items = (List<Object>)this.nms.PacketPlayOutEntityMetadata_LIST.get(packet);
            if (items == null) {
                return;
            }
            final List<Object> newList = new ArrayList<Object>();
            for (final Object item : items) {
                final DataWatcherItem i = DataWatcherItem.fromNMS(item);
                if (i.type.position == this.PET_OWNER_POSITION && i.value.toString().startsWith("Optional")) {
                    continue;
                }
                newList.add(this.nms.newDataWatcherItem.newInstance(this.nms.newDataWatcherObject.newInstance(i.type.position, i.type.classType), i.value));
            }
            this.nms.PacketPlayOutEntityMetadata_LIST.set(packet, newList);
        }
        if (this.nms.PacketPlayOutSpawnEntityLiving.isInstance(packet) && this.nms.PacketPlayOutSpawnEntityLiving_DATAWATCHER != null) {
            final DataWatcher watcher = DataWatcher.fromNMS(this.nms.PacketPlayOutSpawnEntityLiving_DATAWATCHER.get(packet));
            final DataWatcherItem petOwner = watcher.getItem(this.PET_OWNER_POSITION);
            if (petOwner != null && petOwner.value.toString().startsWith("Optional")) {
                watcher.removeValue(this.PET_OWNER_POSITION);
            }
            this.nms.PacketPlayOutSpawnEntityLiving_DATAWATCHER.set(packet, watcher.toNMS());
        }
    }
    
    @Override
    public TabFeature getFeatureType() {
        return TabFeature.PET_NAME_FIX;
    }
    
    @Override
    public void onQuit(final TabPlayer disconnectedPlayer) {
        this.lastInteractFix.remove(disconnectedPlayer.getName());
    }
}
