// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bukkit.nms.datawatcher;

import java.util.Optional;
import me.neznamy.tab.shared.packets.IChatBaseComponent;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.platforms.bukkit.BukkitPacketBuilder;
import me.neznamy.tab.shared.ProtocolVersion;
import me.neznamy.tab.platforms.bukkit.nms.NMSHook;

public class DataWatcherHelper
{
    private final int ARMOR_STAND_BYTEFLAGS_POSITION;
    private DataWatcher data;
    private DataWatcherRegistry registry;
    
    public DataWatcherHelper(final DataWatcher data) {
        this.ARMOR_STAND_BYTEFLAGS_POSITION = this.getArmorStandFlagsPosition();
        this.data = data;
        this.registry = NMSHook.registry;
    }
    
    private int getArmorStandFlagsPosition() {
        if (ProtocolVersion.SERVER_VERSION.getMinorVersion() >= 15) {
            return 14;
        }
        if (ProtocolVersion.SERVER_VERSION.getMinorVersion() >= 14) {
            return 13;
        }
        if (ProtocolVersion.SERVER_VERSION.getMinorVersion() >= 10) {
            return 11;
        }
        return 10;
    }
    
    public void setEntityFlags(final byte flags) {
        this.data.setValue(new DataWatcherObject(0, this.registry.Byte), flags);
    }
    
    public void setCustomName(final String customName, final ProtocolVersion clientVersion) {
        if (ProtocolVersion.SERVER_VERSION.getMinorVersion() >= 13) {
            try {
                this.data.setValue(new DataWatcherObject(2, this.registry.Optional_IChatBaseComponent), Optional.ofNullable(((BukkitPacketBuilder)TAB.getInstance().getPacketBuilder()).stringToComponent(IChatBaseComponent.optimizedComponent(customName).toString(clientVersion))));
            }
            catch (final Exception e) {
                TAB.getInstance().getErrorManager().printError("Failed to create component", e);
            }
        }
        else if (ProtocolVersion.SERVER_VERSION.getMinorVersion() >= 8) {
            this.data.setValue(new DataWatcherObject(2, this.registry.String), customName);
        }
        else {
            final String cutName = (customName.length() > 64) ? customName.substring(0, 64) : customName;
            this.data.setValue(new DataWatcherObject(10, this.registry.String), cutName);
        }
    }
    
    public void setCustomNameVisible(final boolean visible) {
        if (ProtocolVersion.SERVER_VERSION.getMinorVersion() >= 9) {
            this.data.setValue(new DataWatcherObject(3, this.registry.Boolean), visible);
        }
        else {
            this.data.setValue(new DataWatcherObject(3, this.registry.Byte), (byte)(byte)(visible ? 1 : 0));
        }
    }
    
    public void setHealth(final float health) {
        this.data.setValue(new DataWatcherObject(6, this.registry.Float), health);
    }
    
    public void setArmorStandFlags(final byte flags) {
        this.data.setValue(new DataWatcherObject(this.ARMOR_STAND_BYTEFLAGS_POSITION, this.registry.Byte), flags);
    }
}
