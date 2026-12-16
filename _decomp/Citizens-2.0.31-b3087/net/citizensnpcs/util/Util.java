// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.util;

import net.citizensnpcs.api.ai.speech.TalkableEntity;
import java.util.ArrayList;
import net.citizensnpcs.api.ai.speech.Talkable;
import net.citizensnpcs.Settings;
import net.citizensnpcs.api.ai.speech.SpeechContext;
import org.bukkit.World;
import com.google.common.io.ByteArrayDataOutput;
import net.citizensnpcs.api.CitizensAPI;
import com.google.common.io.ByteStreams;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.util.Placeholders;
import java.util.EnumSet;
import java.util.Set;
import java.util.Iterator;
import net.citizensnpcs.api.util.SpigotUtil;
import com.google.common.base.Splitter;
import org.bukkit.entity.Player;
import com.google.common.base.Joiner;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.entity.EntityType;
import org.bukkit.block.BlockFace;
import java.util.UUID;
import java.util.Random;
import net.citizensnpcs.api.util.BoundingBox;
import org.bukkit.block.Block;
import org.bukkit.entity.LivingEntity;
import java.util.function.Function;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemFlag;
import java.util.List;
import java.util.Arrays;
import net.citizensnpcs.api.util.Messaging;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import net.citizensnpcs.api.event.NPCPushEvent;
import org.bukkit.util.Vector;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import net.citizensnpcs.api.event.NPCCollisionEvent;
import org.bukkit.entity.Entity;
import net.citizensnpcs.api.npc.NPC;
import java.text.DecimalFormat;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.Location;

public class Util
{
    private static final Location AT_LOCATION;
    private static final Scoreboard DUMMY_SCOREBOARD;
    private static String MINECRAFT_REVISION;
    private static final DecimalFormat TWO_DIGIT_DECIMAL;
    
    private Util() {
    }
    
    public static void callCollisionEvent(final NPC npc, final Entity entity) {
        if (NPCCollisionEvent.getHandlerList().getRegisteredListeners().length > 0) {
            Bukkit.getPluginManager().callEvent((Event)new NPCCollisionEvent(npc, entity));
        }
    }
    
    public static Vector callPushEvent(final NPC npc, final double x, final double y, final double z) {
        final boolean allowed = npc == null || !npc.isProtected() || (npc.data().has(NPC.Metadata.COLLIDABLE) && npc.data().get(NPC.Metadata.COLLIDABLE));
        if (NPCPushEvent.getHandlerList().getRegisteredListeners().length == 0) {
            return allowed ? new Vector(x, y, z) : null;
        }
        final Vector vector = new Vector(x, y, z);
        final NPCPushEvent event = new NPCPushEvent(npc, vector);
        event.setCancelled(!allowed);
        Bukkit.getPluginManager().callEvent((Event)event);
        return event.isCancelled() ? null : event.getCollisionVector();
    }
    
    public static float clamp(float angle) {
        while (angle < -180.0f) {
            angle += 360.0f;
        }
        while (angle >= 180.0f) {
            angle -= 360.0f;
        }
        return angle;
    }
    
    public static float clamp(float angle, final float min, final float max, final float d) {
        while (angle < min) {
            angle += d;
        }
        while (angle >= max) {
            angle -= d;
        }
        return angle;
    }
    
    public static int convert(final TimeUnit unit, final Duration delay) {
        return (int)(unit.convert(delay.getSeconds(), TimeUnit.SECONDS) + unit.convert(delay.getNano(), TimeUnit.NANOSECONDS));
    }
    
    public static ItemStack createItem(final Material mat, final String name) {
        return createItem(mat, name, null);
    }
    
    public static ItemStack createItem(final Material mat, final String name, final String description) {
        final ItemStack stack = new ItemStack(mat, 1);
        final ItemMeta meta = stack.getItemMeta();
        meta.setDisplayName(ChatColor.RESET + Messaging.parseComponents(name));
        if (description != null) {
            meta.setLore((List)Arrays.asList(Messaging.parseComponents(description).split("\n")));
        }
        meta.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_ATTRIBUTES });
        stack.setItemMeta(meta);
        return stack;
    }
    
    public static ItemStack editTitle(final ItemStack item, final Function<String, String> transform) {
        final ItemMeta meta = item.getItemMeta();
        meta.setDisplayName((String)transform.apply(meta.hasDisplayName() ? meta.getDisplayName() : ""));
        item.setItemMeta(meta);
        return item;
    }
    
    public static void face(final Entity entity, final float yaw, final float pitch) {
        final double pitchCos = Math.cos(Math.toRadians(pitch));
        final Vector vector = new Vector(Math.sin(Math.toRadians(yaw)) * -pitchCos, -Math.sin(Math.toRadians(pitch)), Math.cos(Math.toRadians(yaw)) * pitchCos).normalize();
        faceLocation(entity, entity.getLocation(Util.AT_LOCATION).clone().add(vector));
    }
    
    public static void faceEntity(final Entity entity, final Entity to) {
        if (to == null || entity == null || entity.getWorld() != to.getWorld()) {
            return;
        }
        if (to instanceof LivingEntity) {
            NMS.look(entity, to);
        }
        else {
            faceLocation(entity, to.getLocation(Util.AT_LOCATION));
        }
    }
    
    public static void faceLocation(final Entity entity, final Location to) {
        faceLocation(entity, to, false);
    }
    
    public static void faceLocation(final Entity entity, final Location to, final boolean headOnly) {
        faceLocation(entity, to, headOnly, true);
    }
    
    public static void faceLocation(final Entity entity, final Location to, final boolean headOnly, final boolean immediate) {
        if (to == null || entity.getWorld() != to.getWorld()) {
            return;
        }
        NMS.look(entity, to, headOnly, immediate);
    }
    
    public static Location getCenterLocation(final Block block) {
        final Location bloc = block.getLocation(Util.AT_LOCATION);
        final Location center = new Location(bloc.getWorld(), bloc.getBlockX() + 0.5, (double)bloc.getBlockY(), bloc.getBlockZ() + 0.5);
        final BoundingBox bb = NMS.getCollisionBox(block);
        if (bb != null && bb.maxY - bb.minY < 0.6) {
            center.setY(center.getY() + (bb.maxY - bb.minY));
        }
        return center;
    }
    
    public static float getDragonYaw(final Entity entity, final double motX, final double motZ) {
        final Location location = entity.getLocation(Util.AT_LOCATION);
        final double x = location.getX();
        final double z = location.getZ();
        final double tX = x + motX;
        final double tZ = z + motZ;
        if (z > tZ) {
            return (float)(-Math.toDegrees(Math.atan((x - tX) / (z - tZ))));
        }
        if (z < tZ) {
            return (float)(-Math.toDegrees(Math.atan((x - tX) / (z - tZ)))) + 180.0f;
        }
        return location.getYaw();
    }
    
    public static Scoreboard getDummyScoreboard() {
        return Util.DUMMY_SCOREBOARD;
    }
    
    public static Location getEyeLocation(final Entity entity) {
        return (entity instanceof LivingEntity) ? ((LivingEntity)entity).getEyeLocation() : entity.getLocation();
    }
    
    public static Material getFallbackMaterial(final String first, final String second) {
        try {
            return Material.valueOf(first);
        }
        catch (final IllegalArgumentException e) {
            return Material.valueOf(second);
        }
    }
    
    public static Random getFastRandom() {
        return new XORShiftRNG();
    }
    
    public static String getMinecraftRevision() {
        if (Util.MINECRAFT_REVISION == null) {
            Util.MINECRAFT_REVISION = Bukkit.getServer().getClass().getPackage().getName();
        }
        return Util.MINECRAFT_REVISION.substring(Util.MINECRAFT_REVISION.lastIndexOf(46) + 2);
    }
    
    public static String getTeamName(final UUID id) {
        return "CIT-" + id.toString().replace("-", "").substring(0, 12);
    }
    
    public static boolean inBlock(final Entity entity) {
        final Location loc = entity.getLocation(Util.AT_LOCATION);
        if (!isLoaded(loc)) {
            return false;
        }
        final Block in = loc.getBlock();
        final Block above = in.getRelative(BlockFace.UP);
        return in.getType().isSolid() && above.getType().isSolid() && NMS.isSolid(in) && NMS.isSolid(above);
    }
    
    public static boolean isAlwaysFlyable(final EntityType type) {
        if (type.name().toLowerCase().equals("vex") || type.name().toLowerCase().equals("parrot") || type.name().toLowerCase().equals("allay") || type.name().toLowerCase().equals("bee") || type.name().toLowerCase().equals("phantom")) {
            return true;
        }
        switch (type) {
            case BAT:
            case BLAZE:
            case ENDER_DRAGON:
            case GHAST:
            case WITHER: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    public static boolean isHorse(final EntityType type) {
        final String name = type.name();
        return type == EntityType.HORSE || name.contains("_HORSE") || name.equals("DONKEY") || name.equals("MULE") || name.equals("LLAMA") || name.equals("TRADER_LLAMA") || name.equals("CAMEL");
    }
    
    public static boolean isLoaded(final Location location) {
        if (location.getWorld() == null) {
            return false;
        }
        final int chunkX = location.getBlockX() >> 4;
        final int chunkZ = location.getBlockZ() >> 4;
        return location.getWorld().isChunkLoaded(chunkX, chunkZ);
    }
    
    public static boolean isOffHand(final PlayerInteractEntityEvent event) {
        try {
            return event.getHand() == EquipmentSlot.OFF_HAND;
        }
        catch (final NoSuchMethodError e) {
            return false;
        }
        catch (final NoSuchFieldError e2) {
            return false;
        }
    }
    
    public static boolean isOffHand(final PlayerInteractEvent event) {
        try {
            return event.getHand() == EquipmentSlot.OFF_HAND;
        }
        catch (final NoSuchMethodError e) {
            return false;
        }
        catch (final NoSuchFieldError e2) {
            return false;
        }
    }
    
    public static String listValuesPretty(final Enum<?>[] values) {
        return "<yellow>" + Joiner.on("<green>, <yellow>").join((Object[])values).toLowerCase();
    }
    
    public static boolean locationWithinRange(final Location current, final Location target, final double range) {
        return current != null && target != null && current.getWorld() == target.getWorld() && current.distance(target) <= range;
    }
    
    public static <T extends Enum<?>> T matchEnum(final T[] values, String toMatch) {
        toMatch = toMatch.toLowerCase().replace('-', '_').replace(' ', '_');
        for (final T check : values) {
            if (toMatch.equals(check.name().toLowerCase()) || (toMatch.equals("item") && check == EntityType.DROPPED_ITEM)) {
                return check;
            }
        }
        for (final T check : values) {
            final String name = check.name().toLowerCase();
            if (name.replace("_", "").equals(toMatch) || name.startsWith(toMatch)) {
                return check;
            }
        }
        return null;
    }
    
    public static boolean matchesItemInHand(final Player player, final String setting) {
        final String parts = setting;
        if (parts.contains("*") || parts.isEmpty()) {
            return true;
        }
        for (final String part : Splitter.on(',').split((CharSequence)parts)) {
            Material matchMaterial = SpigotUtil.isUsing1_13API() ? Material.matchMaterial(part, false) : Material.matchMaterial(part);
            if (matchMaterial == null) {
                if (part.equals("280")) {
                    matchMaterial = Material.STICK;
                }
                else if (part.equals("340")) {
                    matchMaterial = Material.BOOK;
                }
            }
            if (matchMaterial == player.getInventory().getItemInHand().getType()) {
                return true;
            }
        }
        return false;
    }
    
    public static Set<EntityType> optionalEntitySet(final String... types) {
        final Set<EntityType> list = EnumSet.noneOf(EntityType.class);
        for (final String type : types) {
            try {
                list.add(EntityType.valueOf(type));
            }
            catch (final IllegalArgumentException ex) {}
        }
        return list;
    }
    
    public static int parseTicks(final String raw) {
        final Duration duration = SpigotUtil.parseDuration(raw);
        return (duration == null) ? -1 : toTicks(duration);
    }
    
    public static String prettyEnum(final Enum<?> e) {
        return e.name().toLowerCase().replace('_', ' ');
    }
    
    public static String prettyPrintLocation(final Location to) {
        return String.format("%s at %s, %s, %s (%s, %s)", to.getWorld().getName(), Util.TWO_DIGIT_DECIMAL.format(to.getX()), Util.TWO_DIGIT_DECIMAL.format(to.getY()), Util.TWO_DIGIT_DECIMAL.format(to.getZ()), Util.TWO_DIGIT_DECIMAL.format(to.getYaw()), Util.TWO_DIGIT_DECIMAL.format(to.getPitch()));
    }
    
    public static String rawtype(final Enum<?>[] values) {
        return "<yellow>" + Joiner.on("<green>, <yellow>").join((Object[])values).toLowerCase();
    }
    
    public static void runCommand(final NPC npc, final Player clicker, final String command, final boolean op, final boolean player) {
        final List<String> split = Splitter.on(' ').omitEmptyStrings().trimResults().limit(2).splitToList((CharSequence)command);
        final String bungeeServer = (split.size() == 2 && split.get(0).equalsIgnoreCase("server")) ? split.get(1) : null;
        String cmd = command;
        if (command.startsWith("say")) {
            cmd = "npc speak " + command.replaceFirst("say", "").trim() + " --target <p>";
        }
        if ((cmd.startsWith("npc ") || cmd.startsWith("waypoints ") || cmd.startsWith("wp ")) && !cmd.contains("--id ")) {
            cmd += " --id <id>";
        }
        final String interpolatedCommand = Placeholders.replace(cmd, (CommandSender)clicker, npc);
        Messaging.idebug(() -> "Running command " + interpolatedCommand + " on NPC " + ((npc == null) ? -1 : npc.getId()) + " clicker " + clicker);
        if (!player) {
            Bukkit.getServer().dispatchCommand((CommandSender)Bukkit.getConsoleSender(), interpolatedCommand);
            return;
        }
        final boolean wasOp = clicker.isOp();
        if (op) {
            clicker.setOp(true);
        }
        try {
            if (bungeeServer != null) {
                final ByteArrayDataOutput out = ByteStreams.newDataOutput();
                out.writeUTF("Connect");
                out.writeUTF(bungeeServer);
                clicker.sendPluginMessage(CitizensAPI.getPlugin(), "BungeeCord", out.toByteArray());
            }
            else {
                clicker.chat("/" + interpolatedCommand);
            }
        }
        catch (final Throwable t) {
            t.printStackTrace();
        }
        if (op) {
            clicker.setOp(wasOp);
        }
    }
    
    public static void sendBlockChanges(final List<Block> blocks, final Material type) {
        if (blocks.isEmpty()) {
            return;
        }
        final Location loc = new Location((World)null, 0.0, 0.0, 0.0);
        for (final Player player : blocks.get(0).getWorld().getPlayers()) {
            for (final Block block : blocks) {
                if (type != null) {
                    player.sendBlockChange(loc, type, (byte)0);
                }
                else if (SpigotUtil.isUsing1_13API()) {
                    player.sendBlockChange(block.getLocation(loc), block.getBlockData());
                }
                else {
                    player.sendBlockChange(block.getLocation(loc), block.getType(), block.getData());
                }
            }
        }
    }
    
    public static void setRotation(final Entity entity, final float yaw, final float pitch) {
        NMS.look(entity, yaw, pitch);
    }
    
    public static void talk(final SpeechContext context) {
        if (context.getTalker() == null) {
            return;
        }
        final NPC npc = CitizensAPI.getNPCRegistry().getNPC(context.getTalker().getEntity());
        if (npc == null) {
            return;
        }
        if (!context.hasRecipients()) {
            final String text = Settings.Setting.CHAT_FORMAT.asString().replace("<text>", context.getMessage());
            talkToBystanders(npc, text, context);
            return;
        }
        if (context.size() <= 1) {
            final String text = Settings.Setting.CHAT_FORMAT_TO_TARGET.asString().replace("<text>", context.getMessage());
            String targetName = "";
            for (final Talkable talkable : context) {
                talkable.talkTo(context, text);
                targetName = talkable.getName();
            }
            if (!Settings.Setting.CHAT_BYSTANDERS_HEAR_TARGETED_CHAT.asBoolean()) {
                return;
            }
            final String bystanderText = Settings.Setting.CHAT_FORMAT_TO_BYSTANDERS.asString().replace("<target>", targetName).replace("<text>", context.getMessage());
            talkToBystanders(npc, bystanderText, context);
        }
        else {
            final String text = Settings.Setting.CHAT_FORMAT_TO_TARGET.asString().replace("<text>", context.getMessage());
            final List<String> targetNames = new ArrayList<String>();
            for (final Talkable talkable : context) {
                talkable.talkTo(context, text);
                targetNames.add(talkable.getName());
            }
            if (!Settings.Setting.CHAT_BYSTANDERS_HEAR_TARGETED_CHAT.asBoolean()) {
                return;
            }
            String targets = "";
            final int max = Settings.Setting.CHAT_MAX_NUMBER_OF_TARGETS.asInt();
            final String[] format = Settings.Setting.CHAT_MULTIPLE_TARGETS_FORMAT.asString().split("\\|");
            if (format.length != 4) {
                Messaging.severe("npc.chat.options.multiple-targets-format invalid!");
            }
            if (max == 1) {
                targets = format[0].replace("<target>", targetNames.get(0)) + format[3];
            }
            else if (max == 2 || targetNames.size() == 2) {
                if (targetNames.size() == 2) {
                    targets = format[0].replace("<target>", targetNames.get(0)) + format[2].replace("<target>", targetNames.get(1));
                }
                else {
                    targets = format[0].replace("<target>", targetNames.get(0)) + format[1].replace("<target>", targetNames.get(1)) + format[3];
                }
            }
            else if (max >= 3) {
                targets = format[0].replace("<target>", targetNames.get(0));
                int x;
                for (x = 1, x = 1; x < max - 1 && targetNames.size() - 1 != x; ++x) {
                    targets += format[1].replace("<npc>", targetNames.get(x));
                }
                if (targetNames.size() == max) {
                    targets += format[2].replace("<npc>", targetNames.get(x));
                }
                else {
                    targets += format[3];
                }
            }
            final String bystanderText2 = Settings.Setting.CHAT_FORMAT_WITH_TARGETS_TO_BYSTANDERS.asString().replace("<targets>", targets).replace("<text>", context.getMessage());
            talkToBystanders(npc, bystanderText2, context);
        }
    }
    
    private static void talkToBystanders(final NPC npc, final String text, final SpeechContext context) {
        final List<Entity> bystanderEntities = npc.getEntity().getNearbyEntities(Settings.Setting.CHAT_RANGE.asDouble(), Settings.Setting.CHAT_RANGE.asDouble(), Settings.Setting.CHAT_RANGE.asDouble());
        for (final Entity bystander : bystanderEntities) {
            boolean shouldTalk = true;
            if (!Settings.Setting.TALK_CLOSE_TO_NPCS.asBoolean() && CitizensAPI.getNPCRegistry().isNPC(bystander)) {
                shouldTalk = false;
            }
            if (context.hasRecipients()) {
                for (final Talkable target : context) {
                    if (target.getEntity().equals(bystander)) {
                        shouldTalk = false;
                        break;
                    }
                }
            }
            if (shouldTalk) {
                new TalkableEntity(bystander).talkNear(context, text);
            }
        }
    }
    
    public static int toTicks(final Duration delay) {
        return (int)(TimeUnit.MILLISECONDS.convert(delay.getSeconds(), TimeUnit.SECONDS) + TimeUnit.MILLISECONDS.convert(delay.getNano(), TimeUnit.NANOSECONDS)) / 50;
    }
    
    static {
        AT_LOCATION = new Location((World)null, 0.0, 0.0, 0.0);
        DUMMY_SCOREBOARD = Bukkit.getScoreboardManager().getNewScoreboard();
        (TWO_DIGIT_DECIMAL = new DecimalFormat()).setMaximumFractionDigits(2);
    }
}
