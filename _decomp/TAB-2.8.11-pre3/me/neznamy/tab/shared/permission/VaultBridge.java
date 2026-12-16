// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.permission;

import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.features.PluginMessageHandler;

public class VaultBridge implements PermissionPlugin
{
    private PluginMessageHandler plm;
    
    public VaultBridge(final PluginMessageHandler plm) {
        this.plm = plm;
    }
    
    @Override
    public String getPrimaryGroup(final TabPlayer p) {
        final ByteArrayDataOutput out = ByteStreams.newDataOutput();
        out.writeUTF("Group");
        this.plm.sendPluginMessage(p, out.toByteArray());
        return p.getGroup();
    }
    
    @Override
    public String[] getAllGroups(final TabPlayer p) {
        final ByteArrayDataOutput out = ByteStreams.newDataOutput();
        out.writeUTF("Group");
        this.plm.sendPluginMessage(p, out.toByteArray());
        return new String[] { p.getGroup() };
    }
    
    @Override
    public String getName() {
        return "Vault through BukkitBridge";
    }
    
    @Override
    public String getVersion() {
        return "-";
    }
}
