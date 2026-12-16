// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_21to1_21_2.storage;

import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.Protocol1_21To1_21_2;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.packet.ServerboundPackets1_20_5;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet;
import com.viaversion.viaversion.libs.fastutil.ints.IntSet;
import com.viaversion.viaversion.api.connection.StorableObject;

public class PlayerPositionStorage implements StorableObject
{
    private final IntSet pendingPongs;
    private boolean captureNextPlayerPositionPacket;
    private PlayerPosition playerPosition;
    
    public PlayerPositionStorage() {
        this.pendingPongs = new IntOpenHashSet();
    }
    
    public void addPendingPong(final int id) {
        if (!this.pendingPongs.add(id)) {
            throw new IllegalStateException("Pong already pending for id " + id);
        }
    }
    
    public boolean checkPong(final int id) {
        if (this.pendingPongs.remove(id)) {
            this.reset();
            return this.captureNextPlayerPositionPacket = true;
        }
        return false;
    }
    
    public boolean checkCaptureNextPlayerPositionPacket() {
        if (this.captureNextPlayerPositionPacket) {
            this.captureNextPlayerPositionPacket = false;
            return true;
        }
        this.reset();
        return false;
    }
    
    public void setPlayerPosition(final PlayerPosition playerPosition) {
        this.playerPosition = playerPosition;
    }
    
    public boolean checkHasPlayerPosition() {
        if (this.playerPosition != null) {
            return true;
        }
        this.reset();
        return false;
    }
    
    public void sendMovePlayerPosRot(final UserConnection user) {
        final PacketWrapper movePlayerPosRot = PacketWrapper.create(ServerboundPackets1_20_5.MOVE_PLAYER_POS_ROT, user);
        movePlayerPosRot.write(Types.DOUBLE, this.playerPosition.x);
        movePlayerPosRot.write(Types.DOUBLE, this.playerPosition.y);
        movePlayerPosRot.write(Types.DOUBLE, this.playerPosition.z);
        movePlayerPosRot.write(Types.FLOAT, this.playerPosition.yaw);
        movePlayerPosRot.write(Types.FLOAT, this.playerPosition.pitch);
        movePlayerPosRot.write(Types.BOOLEAN, this.playerPosition.onGround);
        movePlayerPosRot.sendToServer(Protocol1_21To1_21_2.class);
        this.reset();
    }
    
    private void reset() {
        this.captureNextPlayerPositionPacket = false;
        this.playerPosition = null;
    }
    
    record PlayerPosition(double x, double y, double z, float yaw, float pitch, boolean onGround) {}
}
