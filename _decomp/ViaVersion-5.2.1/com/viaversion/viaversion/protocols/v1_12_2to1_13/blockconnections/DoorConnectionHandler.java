// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_12_2to1_13.blockconnections;

import java.util.HashMap;
import com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap;
import com.viaversion.viaversion.api.minecraft.BlockPosition;
import com.viaversion.viaversion.api.connection.UserConnection;
import java.util.List;
import com.viaversion.viaversion.api.minecraft.BlockFace;
import java.util.Locale;
import java.util.LinkedList;
import java.util.Map;
import com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap;

public class DoorConnectionHandler implements ConnectionHandler
{
    private static final Int2ObjectMap<DoorData> DOOR_DATA_MAP;
    private static final Map<Short, Integer> CONNECTED_STATES;
    
    static ConnectionData.ConnectorInitAction init() {
        final List<String> baseDoors = new LinkedList<String>();
        baseDoors.add("minecraft:oak_door");
        baseDoors.add("minecraft:birch_door");
        baseDoors.add("minecraft:jungle_door");
        baseDoors.add("minecraft:dark_oak_door");
        baseDoors.add("minecraft:acacia_door");
        baseDoors.add("minecraft:spruce_door");
        baseDoors.add("minecraft:iron_door");
        final DoorConnectionHandler connectionHandler = new DoorConnectionHandler();
        return blockData -> {
            final int type = baseDoors.indexOf(blockData.getMinecraftKey());
            if (type != -1) {
                final int id = blockData.getSavedBlockStateId();
                final DoorData doorData = new DoorData(blockData.getValue("half").equals("lower"), blockData.getValue("hinge").equals("right"), blockData.getValue("powered").equals("true"), blockData.getValue("open").equals("true"), BlockFace.valueOf(blockData.getValue("facing").toUpperCase(Locale.ROOT)), type);
                DoorConnectionHandler.DOOR_DATA_MAP.put(id, doorData);
                DoorConnectionHandler.CONNECTED_STATES.put(getStates(doorData), id);
                ConnectionData.connectionHandlerMap.put(id, connectionHandler);
            }
        };
    }
    
    private static short getStates(final DoorData doorData) {
        short s = 0;
        if (doorData.lower()) {
            s |= 0x1;
        }
        if (doorData.open()) {
            s |= 0x2;
        }
        if (doorData.powered()) {
            s |= 0x4;
        }
        if (doorData.rightHinge()) {
            s |= 0x8;
        }
        s |= (short)(doorData.facing().ordinal() << 4);
        s |= (short)((doorData.type() & 0x7) << 6);
        return s;
    }
    
    @Override
    public int connect(final UserConnection user, final BlockPosition position, final int blockState) {
        final DoorData doorData = DoorConnectionHandler.DOOR_DATA_MAP.get(blockState);
        if (doorData == null) {
            return blockState;
        }
        short s = 0;
        s |= (short)((doorData.type() & 0x7) << 6);
        if (doorData.lower()) {
            final DoorData upperHalf = DoorConnectionHandler.DOOR_DATA_MAP.get(this.getBlockData(user, position.getRelative(BlockFace.TOP)));
            if (upperHalf == null) {
                return blockState;
            }
            s |= 0x1;
            if (doorData.open()) {
                s |= 0x2;
            }
            if (upperHalf.powered()) {
                s |= 0x4;
            }
            if (upperHalf.rightHinge()) {
                s |= 0x8;
            }
            s |= (short)(doorData.facing().ordinal() << 4);
        }
        else {
            final DoorData lowerHalf = DoorConnectionHandler.DOOR_DATA_MAP.get(this.getBlockData(user, position.getRelative(BlockFace.BOTTOM)));
            if (lowerHalf == null) {
                return blockState;
            }
            if (lowerHalf.open()) {
                s |= 0x2;
            }
            if (doorData.powered()) {
                s |= 0x4;
            }
            if (doorData.rightHinge()) {
                s |= 0x8;
            }
            s |= (short)(lowerHalf.facing().ordinal() << 4);
        }
        final Integer newBlockState = DoorConnectionHandler.CONNECTED_STATES.get(s);
        return (newBlockState == null) ? blockState : newBlockState;
    }
    
    static {
        DOOR_DATA_MAP = new Int2ObjectOpenHashMap<DoorData>();
        CONNECTED_STATES = new HashMap<Short, Integer>();
    }
    
    record DoorData(boolean lower, boolean rightHinge, boolean powered, boolean open, BlockFace facing, int type) {}
}
