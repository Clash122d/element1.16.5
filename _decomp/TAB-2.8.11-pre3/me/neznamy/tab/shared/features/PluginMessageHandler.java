// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features;

import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.placeholders.PlayerPlaceholder;
import com.google.common.io.ByteArrayDataInput;
import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;
import me.neznamy.tab.api.TabPlayer;

public interface PluginMessageHandler
{
    public static final String CHANNEL_NAME = "tab:placeholders";
    
    default void requestPlaceholder(final TabPlayer player, final String placeholder) {
        final ByteArrayDataOutput out = ByteStreams.newDataOutput();
        out.writeUTF("Placeholder");
        out.writeUTF(placeholder);
        this.sendPluginMessage(player, out.toByteArray());
    }
    
    default void requestAttribute(final TabPlayer player, final String attribute) {
        final ByteArrayDataOutput out = ByteStreams.newDataOutput();
        out.writeUTF("Attribute");
        out.writeUTF(attribute);
        this.sendPluginMessage(player, out.toByteArray());
    }
    
    default boolean onPluginMessage(final TabPlayer player, final ByteArrayDataInput in) {
        final String subChannel = in.readUTF();
        if (subChannel.equalsIgnoreCase("Placeholder")) {
            final String placeholder = in.readUTF();
            final String output = in.readUTF();
            final long cpu = in.readLong();
            final PlayerPlaceholder pl = (PlayerPlaceholder)TAB.getInstance().getPlaceholderManager().getPlaceholder(placeholder);
            if (pl != null) {
                pl.lastValue.put(player.getName(), output);
                pl.forceUpdate.add(player.getName());
                TAB.getInstance().getCPUManager().addBridgePlaceholderTime(pl.getIdentifier(), cpu);
            }
            else {
                TAB.getInstance().debug("Received output for unknown placeholder " + placeholder);
            }
            return true;
        }
        if (subChannel.equals("Attribute")) {
            final String attribute = in.readUTF();
            final String value = in.readUTF();
            player.setAttribute(attribute, value);
            return true;
        }
        if (subChannel.equals("Group")) {
            final String group = in.readUTF();
            player.setGroup(group, true);
        }
        return false;
    }
    
    void sendPluginMessage(final TabPlayer p0, final byte[] p1);
}
