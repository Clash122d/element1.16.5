// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc.hologram;

import io.github.gonalez.znpcs.configuration.ConfigurationValue;
import io.github.gonalez.znpcs.configuration.Configuration;
import java.lang.reflect.InvocationTargetException;
import io.github.gonalez.znpcs.npc.hologram.replacer.LineReplacer;
import javax.annotation.Nullable;
import io.github.gonalez.znpcs.utility.Utils;
import java.util.Iterator;
import org.bukkit.Location;
import io.github.gonalez.znpcs.UnexpectedCallException;
import io.github.gonalez.znpcs.configuration.ConfigurationConstants;
import io.github.gonalez.znpcs.user.ZUser;
import java.lang.reflect.Method;
import io.github.gonalez.znpcs.cache.CacheRegistry;
import java.lang.reflect.Constructor;
import java.util.function.Consumer;
import java.util.ArrayList;
import io.github.gonalez.znpcs.npc.NPC;
import java.util.List;

public class Hologram
{
    private static final String WHITESPACE = " ";
    private static final boolean NEW_METHOD;
    private static final double LINE_SPACING;
    private final List<HologramLine> hologramLines;
    private final NPC npc;
    
    public Hologram(final NPC npc) {
        this.hologramLines = new ArrayList<HologramLine>();
        this.npc = npc;
    }
    
    public void createHologram() {
        this.npc.getViewers().forEach(this::delete);
        try {
            this.hologramLines.clear();
            double y = 0.0;
            final Location location = this.npc.getLocation();
            for (final String line : this.npc.getNpcPojo().getHologramLines()) {
                final boolean visible = !line.equalsIgnoreCase("%space%");
                final Object armorStand = CacheRegistry.ENTITY_CONSTRUCTOR.load().newInstance(CacheRegistry.GET_HANDLE_WORLD_METHOD.load().invoke(location.getWorld(), new Object[0]), location.getX(), location.getY() - 0.15 + y, location.getZ());
                if (visible) {
                    CacheRegistry.SET_CUSTOM_NAME_VISIBLE_METHOD.load().invoke(armorStand, true);
                    this.updateLine(line, armorStand, null);
                }
                CacheRegistry.SET_INVISIBLE_METHOD.load().invoke(armorStand, true);
                this.hologramLines.add(new HologramLine(line.replace(ConfigurationConstants.SPACE_SYMBOL, " "), armorStand, (int)CacheRegistry.GET_ENTITY_ID.load().invoke(armorStand, new Object[0])));
                y += Hologram.LINE_SPACING;
            }
            this.setLocation(location, 0.0);
            this.npc.getPackets().flushCache("getHologramSpawnPacket");
            this.npc.getViewers().forEach(this::spawn);
        }
        catch (final ReflectiveOperationException operationException) {
            throw new UnexpectedCallException(operationException);
        }
    }
    
    public void spawn(final ZUser user) {
        this.hologramLines.forEach(hologramLine -> {
            try {
                final Object entityPlayerPacketSpawn = this.npc.getPackets().getProxyInstance().getHologramSpawnPacket(hologramLine.armorStand);
                Utils.sendPackets(user, entityPlayerPacketSpawn);
            }
            catch (final ReflectiveOperationException operationException) {
                this.delete(user);
            }
        });
    }
    
    public void delete(final ZUser user) {
        this.hologramLines.forEach(hologramLine -> {
            try {
                Utils.sendPackets(user, this.npc.getPackets().getProxyInstance().getDestroyPacket(hologramLine.id));
            }
            catch (final ReflectiveOperationException operationException) {
                throw new UnexpectedCallException(operationException);
            }
        });
    }
    
    public void updateNames(final ZUser user) {
        for (final HologramLine hologramLine : this.hologramLines) {
            try {
                this.updateLine(hologramLine.line, hologramLine.armorStand, user);
                final Object metaData = this.npc.getPackets().getProxyInstance().getMetadataPacket(hologramLine.id, hologramLine.armorStand);
                Utils.sendPackets(user, metaData);
            }
            catch (final ReflectiveOperationException operationException) {
                throw new UnexpectedCallException(operationException);
            }
        }
    }
    
    public void updateLocation() {
        this.hologramLines.forEach(hologramLine -> {
            try {
                final Object packet = CacheRegistry.PACKET_PLAY_OUT_ENTITY_TELEPORT_CONSTRUCTOR.load().newInstance(hologramLine.armorStand);
                this.npc.getViewers().forEach(player -> Utils.sendPackets(player, packet));
            }
            catch (final ReflectiveOperationException operationException) {
                throw new UnexpectedCallException(operationException);
            }
        });
    }
    
    public void setLocation(Location location, final double height) {
        location = location.clone().add(0.0, height, 0.0);
        try {
            double y = this.npc.getNpcPojo().getHologramHeight();
            for (final HologramLine hologramLine : this.hologramLines) {
                CacheRegistry.SET_LOCATION_METHOD.load().invoke(hologramLine.armorStand, location.getX(), location.getY() - 0.15 + y, location.getZ(), location.getYaw(), location.getPitch());
                y += Hologram.LINE_SPACING;
            }
            this.updateLocation();
        }
        catch (final ReflectiveOperationException operationException) {
            throw new UnexpectedCallException(operationException);
        }
    }
    
    private void updateLine(final String line, final Object armorStand, @Nullable final ZUser user) throws InvocationTargetException, IllegalAccessException {
        if (Hologram.NEW_METHOD) {
            CacheRegistry.SET_CUSTOM_NAME_NEW_METHOD.load().invoke(armorStand, CacheRegistry.CRAFT_CHAT_MESSAGE_METHOD.load().invoke(null, LineReplacer.makeAll(user, line)));
        }
        else {
            CacheRegistry.SET_CUSTOM_NAME_OLD_METHOD.load().invoke(armorStand, LineReplacer.makeAll(user, line));
        }
    }
    
    static {
        NEW_METHOD = (Utils.BUKKIT_VERSION > 12);
        LINE_SPACING = Configuration.CONFIGURATION.getValue(ConfigurationValue.LINE_SPACING);
    }
    
    private static class HologramLine
    {
        private final String line;
        private final Object armorStand;
        private final int id;
        
        protected HologramLine(final String line, final Object armorStand, final int id) {
            this.line = line;
            this.armorStand = armorStand;
            this.id = id;
        }
    }
}
