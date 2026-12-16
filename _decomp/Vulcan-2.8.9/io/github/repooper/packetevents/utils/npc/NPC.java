// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.npc;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.packetwrappers.play.out.entitydestroy.WrappedPacketOutEntityDestroy;
import io.github.repooper.packetevents.packetwrappers.play.out.namedentityspawn.WrappedPacketOutNamedEntitySpawn;
import io.github.repooper.packetevents.packetwrappers.play.out.playerinfo.WrappedPacketOutPlayerInfo;
import io.github.repooper.packetevents.utils.player.GameMode;
import io.github.repooper.packetevents.packetwrappers.play.out.playerinfo.WrappedPacketOutPlayerInfo$PlayerInfo;
import io.github.repooper.packetevents.packetwrappers.play.out.playerinfo.WrappedPacketOutPlayerInfo$PlayerInfoAction;
import java.util.Iterator;
import java.util.List;
import io.github.repooper.packetevents.packetwrappers.play.out.entityheadrotation.WrappedPacketOutEntityHeadRotation;
import io.github.repooper.packetevents.packetwrappers.play.out.entity.WrappedPacketOutEntity$WrappedPacketOutEntityLook;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.packetwrappers.play.out.entity.WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.play.out.entity.WrappedPacketOutEntity$WrappedPacketOutRelEntityMove;
import io.github.repooper.packetevents.packetwrappers.play.out.entityteleport.WrappedPacketOutEntityTeleport;
import io.github.repooper.packetevents.PacketEvents;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.CompletableFuture;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import java.util.concurrent.ConcurrentHashMap;
import io.github.repooper.packetevents.utils.vector.Vector3d;
import java.util.Map;
import io.github.repooper.packetevents.utils.gameprofile.WrappedGameProfile;
import java.util.UUID;

public class NPC
{
    private final String name;
    private final int entityID;
    private final UUID uuid;
    private final WrappedGameProfile gameProfile;
    private final Map spawnedForPlayerMap;
    private Vector3d position;
    private float yaw;
    private float pitch;
    private boolean onGround;
    private static final long a;
    
    public NPC(final String name) {
        final long n = NPC.a ^ 0x112A032F7861L;
        final long l = n ^ 0x41ADCE221BFBL;
        final long i = n ^ 0x67C008490395L;
        this.spawnedForPlayerMap = new ConcurrentHashMap();
        this.name = name;
        this.entityID = NMSUtils.Vulcan_m(new Object[] { l });
        this.uuid = NMSUtils.Vulcan_M(new Object[] { i });
        this.gameProfile = new WrappedGameProfile(this.uuid, name);
        this.position = new Vector3d(0.0, 0.0, 0.0);
        this.yaw = 0.0f;
        this.pitch = 0.0f;
    }
    
    public NPC(final String name, final int entityID, final UUID uuid, final WrappedGameProfile gameProfile) {
        this.spawnedForPlayerMap = new ConcurrentHashMap();
        this.name = name;
        this.entityID = entityID;
        this.uuid = uuid;
        this.gameProfile = gameProfile;
        this.position = new Vector3d(0.0, 0.0, 0.0);
        this.yaw = 0.0f;
        this.pitch = 0.0f;
    }
    
    public NPC(final String name, final Vector3d position, final float yaw, final float pitch) {
        final long n = NPC.a ^ 0x6D7E358705F5L;
        final long l = n ^ 0x3DF9F88A666FL;
        final long i = n ^ 0x1B943EE17E01L;
        this.spawnedForPlayerMap = new ConcurrentHashMap();
        this.name = name;
        this.entityID = NMSUtils.Vulcan_m(new Object[] { l });
        this.uuid = NMSUtils.Vulcan_M(new Object[] { i });
        this.gameProfile = new WrappedGameProfile(this.uuid, name);
        this.position = position;
        this.yaw = yaw;
        this.pitch = pitch;
    }
    
    public NPC(final String s, final Location location) {
        this(s, new Vector3d(location.getX(), location.getY(), location.getZ()), location.getYaw(), location.getPitch());
    }
    
    public void Vulcan_c(final Object[] array) {
        final Player player = (Player)array[0];
        final long n = NPC.a ^ (long)array[1];
        final int[] vulcan_s = NPCManager.Vulcan_s();
        final boolean booleanValue = this.spawnedForPlayerMap.getOrDefault(player.getUniqueId(), false);
        final int[] array2 = vulcan_s;
        Label_0104: {
            try {
                this.spawnedForPlayerMap.remove(player.getUniqueId());
                if (array2 != null) {
                    break Label_0104;
                }
                if (!booleanValue) {
                    return;
                }
            }
            catch (final InterruptedException ex) {
                throw a(ex);
            }
            try {
                CompletableFuture.runAsync(this::lambda$despawn$0).get();
            }
            catch (final InterruptedException | ExecutionException ex2) {
                ((Throwable)ex2).printStackTrace();
            }
        }
    }
    
    public boolean Vulcan_K(final Object[] array) {
        return this.spawnedForPlayerMap.getOrDefault(((Player)array[0]).getUniqueId(), false);
    }
    
    public void Vulcan_X(final Object[] array) {
        final long longValue = (long)array[0];
        final Player player = (Player)array[1];
        final long n = NPC.a ^ longValue;
        final int[] vulcan_s = NPCManager.Vulcan_s();
        try {
            NPC npc = null;
            Player player3 = null;
            Label_0061: {
                Player player2;
                try {
                    npc = this;
                    player2 = (player3 = player);
                    if (vulcan_s != null) {
                        break Label_0061;
                    }
                    final int n2 = 1;
                    final Object[] array2 = new Object[n2];
                    final int n3 = 0;
                    array2[n3] = player2;
                    final boolean b = this.Vulcan_K(array2);
                    if (!b) {
                        break Label_0061;
                    }
                    return;
                }
                catch (final InterruptedException ex) {
                    throw a(ex);
                }
                try {
                    final int n2 = 1;
                    final Object[] array2 = new Object[n2];
                    final int n3 = 0;
                    array2[n3] = player2;
                    final boolean b = this.Vulcan_K(array2);
                    if (b) {
                        return;
                    }
                    npc = this;
                    player3 = player;
                }
                catch (final InterruptedException ex2) {
                    throw a(ex2);
                }
            }
            CompletableFuture.runAsync(npc::lambda$spawn$1).get();
        }
        catch (final InterruptedException | ExecutionException ex3) {
            ((Throwable)ex3).printStackTrace();
        }
    }
    
    public String Vulcan_f(final Object[] array) {
        return this.name;
    }
    
    public int Vulcan_W(final Object[] array) {
        return this.entityID;
    }
    
    public UUID Vulcan_f(final Object[] array) {
        return this.uuid;
    }
    
    public WrappedGameProfile Vulcan_U(final Object[] array) {
        return this.gameProfile;
    }
    
    public boolean Vulcan_k(final Object[] array) {
        return this.onGround;
    }
    
    public void Vulcan_t(final Object[] array) {
        this.onGround = (boolean)array[0];
    }
    
    public Vector3d Vulcan_v(final Object[] array) {
        return this.position;
    }
    
    public float Vulcan_s(final Object[] array) {
        return this.pitch;
    }
    
    public float Vulcan_L(final Object[] array) {
        return this.yaw;
    }
    
    public void Vulcan_i(final Object[] array) {
        final Player player = (Player)array[0];
        final Vector3d position = (Vector3d)array[1];
        final long longValue = (long)array[2];
        final float floatValue = (float)array[3];
        final float floatValue2 = (float)array[4];
        final long l = NPC.a ^ longValue ^ 0x751E0C8B3107L;
        try {
            this.position = position;
            this.yaw = floatValue;
            this.pitch = floatValue2;
            if (this.Vulcan_K(new Object[] { player })) {
                PacketEvents.Vulcan_g().Vulcan_R().Vulcan_N(new Object[] { l, player, new WrappedPacketOutEntityTeleport(this.entityID, this.position, floatValue, floatValue2, this.onGround) });
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    public void Vulcan_a(final Object[] array) {
        final Player player = (Player)array[0];
        final Vector3d position = (Vector3d)array[1];
        final long n = NPC.a ^ (long)array[2];
        final long l = n ^ 0x4C41598F18D3L;
        this.position = position;
        final double n2 = position.x - this.position.x;
        final double n3 = position.y - this.position.y;
        final int[] vulcan_s = NPCManager.Vulcan_s();
        final double n4 = position.z - this.position.z;
        final int[] array2 = vulcan_s;
        Label_0176: {
            if (n2 + n3 + n4 > 8.0) {
                final SendableWrapper sendableWrapper = new WrappedPacketOutEntityTeleport(this.entityID, this.position, this.yaw, this.pitch, this.onGround);
                if (n < 0L || array2 == null) {
                    break Label_0176;
                }
            }
            final SendableWrapper sendableWrapper = new WrappedPacketOutEntity$WrappedPacketOutRelEntityMove(this.entityID, n2, n3, n4, this.onGround);
            try {
                if (n > 0L) {
                    if (this.Vulcan_K(new Object[] { player })) {
                        PacketEvents.Vulcan_g().Vulcan_R().Vulcan_N(new Object[] { l, player, sendableWrapper });
                    }
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
        }
    }
    
    public void Vulcan_J(final Object[] array) {
        final Player player = (Player)array[0];
        final Vector3d position = (Vector3d)array[1];
        final float floatValue = (float)array[2];
        final long longValue = (long)array[3];
        final float floatValue2 = (float)array[4];
        final long n = NPC.a ^ longValue;
        final long l = n ^ 0x6C5464563DCCL;
        final int[] vulcan_s = NPCManager.Vulcan_s();
        this.position = position;
        this.yaw = floatValue;
        this.pitch = floatValue2;
        final double n2 = position.x - this.position.x;
        final int[] array2 = vulcan_s;
        final double n3 = position.y - this.position.y;
        final double n4 = position.z - this.position.z;
        Label_0284: {
            boolean b = false;
            Label_0211: {
                if (n2 + n3 + n4 > 8.0) {
                    final SendableWrapper sendableWrapper = new WrappedPacketOutEntityTeleport(this.entityID, this.position, floatValue, floatValue2, this.onGround);
                    if (n <= 0L || array2 == null) {
                        break Label_0211;
                    }
                }
                final SendableWrapper sendableWrapper = new WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook(this.entityID, n2, n3, n4, floatValue, floatValue2, this.onGround);
                try {
                    final boolean vulcan_K;
                    b = (vulcan_K = this.Vulcan_K(new Object[] { player }));
                    if (n < 0L) {
                        break Label_0284;
                    }
                    if (b) {
                        PacketEvents.Vulcan_g().Vulcan_R().Vulcan_N(new Object[] { l, player, sendableWrapper });
                    }
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
            }
            try {
                final int vulcan_K2 = AbstractCheck.Vulcan_K();
                if (n <= 0L || b) {
                    NPCManager.Vulcan_A(new int[vulcan_K2]);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
    }
    
    public void Vulcan_C(final Object[] array) {
        final long longValue = (long)array[0];
        final Player player = (Player)array[1];
        final float floatValue = (float)array[2];
        final float floatValue2 = (float)array[3];
        final long n = NPC.a ^ longValue ^ 0x1303867A7821L;
        this.yaw = floatValue;
        final int[] vulcan_s = NPCManager.Vulcan_s();
        this.pitch = floatValue2;
        final WrappedPacketOutEntity$WrappedPacketOutEntityLook wrappedPacketOutEntity$WrappedPacketOutEntityLook = new WrappedPacketOutEntity$WrappedPacketOutEntityLook(this.entityID, (byte)(floatValue * 256.0f / 360.0f), (byte)(floatValue2 * 256.0f / 360.0f), this.onGround);
        final int[] array2 = vulcan_s;
        final WrappedPacketOutEntityHeadRotation wrappedPacketOutEntityHeadRotation = new WrappedPacketOutEntityHeadRotation(this.entityID, (byte)(floatValue * 256.0f / 360.0f));
        Label_0173: {
            try {
                if (array2 != null) {
                    break Label_0173;
                }
                final NPC npc = this;
                final Player player2 = player;
                final int n2 = 1;
                final Object[] array3 = new Object[n2];
                final int n3 = 0;
                array3[n3] = player2;
                final boolean b = npc.Vulcan_K(array3);
                if (b) {
                    break Label_0173;
                }
                return;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final NPC npc = this;
                final Player player2 = player;
                final int n2 = 1;
                final Object[] array3 = new Object[n2];
                final int n3 = 0;
                array3[n3] = player2;
                final boolean b = npc.Vulcan_K(array3);
                if (!b) {
                    return;
                }
                PacketEvents.Vulcan_g().Vulcan_R().Vulcan_N(new Object[] { n, player, wrappedPacketOutEntity$WrappedPacketOutEntityLook });
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        PacketEvents.Vulcan_g().Vulcan_R().Vulcan_N(new Object[] { n, player, wrappedPacketOutEntityHeadRotation });
    }
    
    public void Vulcan_o(final Object[] array) {
        final List list = (List)array[0];
        final Vector3d position = (Vector3d)array[1];
        final float floatValue = (float)array[2];
        final float floatValue2 = (float)array[3];
        final long n = NPC.a ^ (long)array[4];
        final long l = n ^ 0x150783B93044L;
        final int[] vulcan_s = NPCManager.Vulcan_s();
        this.position = position;
        final int[] array2 = vulcan_s;
        this.yaw = floatValue;
        this.pitch = floatValue2;
        for (final Player player : list) {
            try {
                if (n > 0L) {
                    if (this.Vulcan_K(new Object[] { player })) {
                        PacketEvents.Vulcan_g().Vulcan_R().Vulcan_N(new Object[] { l, player, new WrappedPacketOutEntityTeleport(this.entityID, this.position, floatValue, floatValue2, this.onGround) });
                    }
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            if (array2 != null) {
                break;
            }
        }
    }
    
    public void Vulcan_O(final Object[] array) {
        final List list = (List)array[0];
        final Vector3d position = (Vector3d)array[1];
        final long n = NPC.a ^ (long)array[2];
        final long l = n ^ 0x4C1B49CAAE64L;
        final double n2 = position.x - this.position.x;
        final int[] vulcan_s = NPCManager.Vulcan_s();
        final double n3 = position.y - this.position.y;
        final int[] array2 = vulcan_s;
        final double n4 = position.z - this.position.z;
        final double n5 = n2 + n3 + n4;
        this.position = position;
        SendableWrapper sendableWrapper = null;
        Label_0175: {
            if (n5 > 8.0) {
                sendableWrapper = new WrappedPacketOutEntityTeleport(this.entityID, this.position, this.yaw, this.pitch, this.onGround);
                if (array2 == null) {
                    break Label_0175;
                }
            }
            sendableWrapper = new WrappedPacketOutEntity$WrappedPacketOutRelEntityMove(this.entityID, n2, n3, n4, this.onGround);
        }
        for (final Player player : list) {
            try {
                if (n > 0L) {
                    if (this.Vulcan_K(new Object[] { player })) {
                        PacketEvents.Vulcan_g().Vulcan_R().Vulcan_N(new Object[] { l, player, sendableWrapper });
                    }
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            if (array2 != null) {
                break;
            }
        }
    }
    
    public void Vulcan_d(final Object[] array) {
        final long longValue = (long)array[0];
        final List list = (List)array[1];
        final Vector3d position = (Vector3d)array[2];
        final float floatValue = (float)array[3];
        final float floatValue2 = (float)array[4];
        final long n = NPC.a ^ longValue;
        final long l = n ^ 0x133C8C352CD9L;
        final double n2 = position.x - this.position.x;
        final double n3 = position.y - this.position.y;
        final double n4 = position.z - this.position.z;
        final double n5 = n2 + n3 + n4;
        final int[] vulcan_s = NPCManager.Vulcan_s();
        this.position = position;
        this.yaw = floatValue;
        this.pitch = floatValue2;
        final int[] array2 = vulcan_s;
        SendableWrapper sendableWrapper = null;
        Label_0218: {
            if (n5 > 8.0) {
                sendableWrapper = new WrappedPacketOutEntityTeleport(this.entityID, this.position, floatValue, floatValue2, this.onGround);
                if (array2 == null) {
                    break Label_0218;
                }
                int vulcan_K = AbstractCheck.Vulcan_K();
                AbstractCheck.Vulcan_y(++vulcan_K);
            }
            sendableWrapper = new WrappedPacketOutEntity$WrappedPacketOutRelEntityMoveLook(this.entityID, n2, n3, n4, floatValue, floatValue2, this.onGround);
        }
        for (final Player player : list) {
            try {
                if (n > 0L) {
                    if (this.Vulcan_K(new Object[] { player })) {
                        PacketEvents.Vulcan_g().Vulcan_R().Vulcan_N(new Object[] { l, player, sendableWrapper });
                    }
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            if (array2 != null) {
                break;
            }
        }
    }
    
    public void Vulcan_p(final Object[] array) {
        final List list = (List)array[0];
        final float floatValue = (float)array[1];
        final long longValue = (long)array[2];
        final float floatValue2 = (float)array[3];
        final long n = NPC.a ^ longValue ^ 0x2271330261E2L;
        this.yaw = floatValue;
        this.pitch = floatValue2;
        final WrappedPacketOutEntity$WrappedPacketOutEntityLook wrappedPacketOutEntity$WrappedPacketOutEntityLook = new WrappedPacketOutEntity$WrappedPacketOutEntityLook(this.entityID, (byte)(floatValue * 256.0f / 360.0f), (byte)(floatValue2 * 256.0f / 360.0f), this.onGround);
        final WrappedPacketOutEntityHeadRotation wrappedPacketOutEntityHeadRotation = new WrappedPacketOutEntityHeadRotation(this.entityID, (byte)(floatValue * 256.0f / 360.0f));
        final int[] vulcan_s = NPCManager.Vulcan_s();
        final Iterator iterator = list.iterator();
        final int[] array2 = vulcan_s;
        while (iterator.hasNext()) {
            final Player player = (Player)iterator.next();
            Label_0283: {
                Label_0200: {
                    try {
                        if (array2 != null) {
                            break Label_0200;
                        }
                        final NPC npc = this;
                        final Player player2 = player;
                        final int n2 = 1;
                        final Object[] array3 = new Object[n2];
                        final int n3 = 0;
                        array3[n3] = player2;
                        final boolean b = npc.Vulcan_K(array3);
                        if (b) {
                            break Label_0200;
                        }
                        break Label_0283;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        final NPC npc = this;
                        final Player player2 = player;
                        final int n2 = 1;
                        final Object[] array3 = new Object[n2];
                        final int n3 = 0;
                        array3[n3] = player2;
                        final boolean b = npc.Vulcan_K(array3);
                        if (!b) {
                            break Label_0283;
                        }
                        PacketEvents.Vulcan_g().Vulcan_R().Vulcan_N(new Object[] { n, player, wrappedPacketOutEntity$WrappedPacketOutEntityLook });
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                PacketEvents.Vulcan_g().Vulcan_R().Vulcan_N(new Object[] { n, player, wrappedPacketOutEntityHeadRotation });
            }
            if (array2 != null) {
                break;
            }
        }
    }
    
    @Deprecated
    public void Vulcan_l(final Object[] array) {
        final List list = (List)array[0];
        final long longValue = (long)array[1];
        final Vector3d vector3d = (Vector3d)array[2];
        final long n = NPC.a ^ longValue;
        final long l = n ^ 0x4DB6C3E3EB10L;
        final int[] vulcan_s = NPCManager.Vulcan_s();
        this.position = this.position.Vulcan_z(new Object[] { vector3d });
        final int[] array2 = vulcan_s;
        final WrappedPacketOutEntityTeleport wrappedPacketOutEntityTeleport = new WrappedPacketOutEntityTeleport(this.entityID, this.position, this.yaw, this.pitch, this.onGround);
        for (final Player player : list) {
            try {
                if (n > 0L) {
                    if (this.Vulcan_K(new Object[] { player })) {
                        PacketEvents.Vulcan_g().Vulcan_R().Vulcan_N(new Object[] { l, player, wrappedPacketOutEntityTeleport });
                    }
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            if (array2 != null) {
                break;
            }
        }
    }
    
    @Deprecated
    public void Vulcan_x(final Object[] array) {
        final List list = (List)array[0];
        final Vector3d vector3d = (Vector3d)array[1];
        final long longValue = (long)array[2];
        final float floatValue = (float)array[3];
        final float floatValue2 = (float)array[4];
        final long n = NPC.a ^ longValue;
        final long l = n ^ 0x3796BAD63E2EL;
        this.position = this.position.Vulcan_z(new Object[] { vector3d });
        this.yaw = floatValue;
        final int[] vulcan_s = NPCManager.Vulcan_s();
        this.pitch = floatValue2;
        final int[] array2 = vulcan_s;
        final WrappedPacketOutEntityTeleport wrappedPacketOutEntityTeleport = new WrappedPacketOutEntityTeleport(this.entityID, this.position, floatValue, floatValue2, this.onGround);
        for (final Player player : list) {
            try {
                if (n >= 0L) {
                    if (this.Vulcan_K(new Object[] { player })) {
                        PacketEvents.Vulcan_g().Vulcan_R().Vulcan_N(new Object[] { l, player, wrappedPacketOutEntityTeleport });
                    }
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            if (array2 != null) {
                break;
            }
        }
    }
    
    private void lambda$spawn$1(final Player player) {
        final long n = NPC.a ^ 0x35E4819744BBL ^ 0x6197CB47431DL;
        PacketEvents.Vulcan_g().Vulcan_R().Vulcan_N(new Object[] { n, player, new WrappedPacketOutPlayerInfo(WrappedPacketOutPlayerInfo$PlayerInfoAction.ADD_PLAYER, new WrappedPacketOutPlayerInfo$PlayerInfo[] { new WrappedPacketOutPlayerInfo$PlayerInfo(this.name, this.gameProfile, GameMode.SURVIVAL, 0) }) });
        PacketEvents.Vulcan_g().Vulcan_R().Vulcan_N(new Object[] { n, player, new WrappedPacketOutNamedEntitySpawn(this.entityID, this.uuid, this.position, this.yaw, this.pitch) });
        this.spawnedForPlayerMap.put(player.getUniqueId(), true);
    }
    
    private void lambda$despawn$0(final Player player) {
        final long n = NPC.a ^ 0x4C2DC9EA2946L ^ 0x185E833A2EE0L;
        PacketEvents.Vulcan_g().Vulcan_R().Vulcan_N(new Object[] { n, player, new WrappedPacketOutPlayerInfo(WrappedPacketOutPlayerInfo$PlayerInfoAction.REMOVE_PLAYER, new WrappedPacketOutPlayerInfo$PlayerInfo[] { new WrappedPacketOutPlayerInfo$PlayerInfo(this.name, this.gameProfile, GameMode.SURVIVAL, 0) }) });
        PacketEvents.Vulcan_g().Vulcan_R().Vulcan_N(new Object[] { n, player, new WrappedPacketOutEntityDestroy(this.entityID) });
    }
    
    static {
        a = Vulcan_a.a(623613430534326052L, 3429684446814074987L, MethodHandles.lookup().lookupClass()).a(147187167090611L);
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
