// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packettype;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;

public class PacketType$Play$Client
{
    public static final byte TELEPORT_ACCEPT = -114;
    public static final byte TILE_NBT_QUERY = -113;
    public static final byte DIFFICULTY_CHANGE = -112;
    public static final byte CHAT = -111;
    public static final byte CLIENT_COMMAND = -110;
    public static final byte SETTINGS = -109;
    public static final byte TAB_COMPLETE = -108;
    public static final byte TRANSACTION = -107;
    public static final byte ENCHANT_ITEM = -106;
    public static final byte WINDOW_CLICK = -105;
    public static final byte CLOSE_WINDOW = -104;
    public static final byte CUSTOM_PAYLOAD = -103;
    public static final byte B_EDIT = -102;
    public static final byte ENTITY_NBT_QUERY = -101;
    public static final byte USE_ENTITY = -100;
    public static final byte JIGSAW_GENERATE = -99;
    public static final byte KEEP_ALIVE = -98;
    public static final byte DIFFICULTY_LOCK = -97;
    public static final byte POSITION = -96;
    public static final byte POSITION_LOOK = -95;
    public static final byte LOOK = -94;
    public static final byte FLYING = -93;
    public static final byte VEHICLE_MOVE = -92;
    public static final byte BOAT_MOVE = -91;
    public static final byte PICK_ITEM = -90;
    public static final byte AUTO_RECIPE = -89;
    public static final byte ABILITIES = -88;
    public static final byte BLOCK_DIG = -87;
    public static final byte ENTITY_ACTION = -86;
    public static final byte STEER_VEHICLE = -85;
    public static final byte RECIPE_DISPLAYED = -84;
    public static final byte ITEM_NAME = -83;
    public static final byte RESOURCE_PACK_STATUS = -82;
    public static final byte ADVANCEMENTS = -81;
    public static final byte TR_SEL = -80;
    public static final byte BEACON = -79;
    public static final byte HELD_ITEM_SLOT = -78;
    public static final byte SET_COMMAND_BLOCK = -77;
    public static final byte SET_COMMAND_MINECART = -76;
    public static final byte SET_CREATIVE_SLOT = -75;
    public static final byte SET_JIGSAW = -74;
    public static final byte STRUCT = -73;
    public static final byte UPDATE_SIGN = -72;
    public static final byte ARM_ANIMATION = -71;
    public static final byte SPECTATE = -70;
    public static final byte USE_ITEM = -69;
    public static final byte BLOCK_PLACE = -68;
    public static final byte PONG = 28;
    private static final long a;
    
    private static void Vulcan_b(final Object[] array) {
        final long n = PacketType$Play$Client.a ^ (long)array[0] ^ 0x41F6612706DBL;
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.TELEPORT_ACCEPT, -114, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.TILE_NBT_QUERY, -113, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.DIFFICULTY_CHANGE, -112, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.CHAT, -111, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.CLIENT_COMMAND, -110, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.SETTINGS, -109, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.TAB_COMPLETE, -108, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.TRANSACTION, -107, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.ENCHANT_ITEM, -106, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.WINDOW_CLICK, -105, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.CLOSE_WINDOW, -104, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.CUSTOM_PAYLOAD, -103, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.B_EDIT, -102, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.ENTITY_NBT_QUERY, -101, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.USE_ENTITY, -100, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.JIGSAW_GENERATE, -99, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.KEEP_ALIVE, -98, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.DIFFICULTY_LOCK, -97, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.POSITION, -96, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.POSITION_LOOK, -95, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.LOOK, -94, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.GROUND, -93, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.VEHICLE_MOVE, -92, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.BOAT_MOVE, -91, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.PICK_ITEM, -90, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.AUTO_RECIPE, -89, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.ABILITIES, -88, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.BLOCK_DIG, -87, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.ENTITY_ACTION, -86, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.STEER_VEHICLE, -85, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.RECIPE_DISPLAYED, -84, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.ITEM_NAME, -83, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.RESOURCE_PACK_STATUS, -82, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.ADVANCEMENTS, -81, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.TR_SEL, -80, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.BEACON, -79, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.HELD_ITEM_SLOT, -78, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.SET_COMMAND_BLOCK, -77, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.SET_COMMAND_MINECART, -76, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.SET_CREATIVE_SLOT, -75, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.SET_JIGSAW, -74, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.STRUCT, -73, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.UPDATE_SIGN, -72, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.ARM_ANIMATION, -71, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.SPECTATE, -70, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.USE_ITEM, -69, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.BLOCK_PLACE, -68, n });
        PacketType.Vulcan_w(new Object[] { PacketTypeClasses$Play$Client.PONG, 28, n });
    }
    
    static void Vulcan_q(final Object[] array) {
        Vulcan_b(new Object[] { PacketType$Play$Client.a ^ (long)array[0] ^ 0x7CFE09ADB4AAL });
    }
    
    static {
        a = Vulcan_a.a(-2216140437865339905L, -3828936105506221369L, MethodHandles.lookup().lookupClass()).a(152757354509686L);
    }
}
