// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.util;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import me.jasperjh.animatedscoreboard.objects.ScoreboardPlayer;
import org.bukkit.entity.Player;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Array;
import java.util.Objects;
import java.util.Optional;
import me.jasperjh.animatedscoreboard.enums.MinecraftVersion;
import me.jasperjh.animatedscoreboard.objects.ServerVersion;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class ScoreboardReflection
{
    private final Object unsafe;
    private final Method allocateInstance;
    private final Field playerConnection;
    private final Method getHandle;
    private final Method sendPacket;
    private final EmptyConstructor packetPlayOutScoreboardObjectiveConstructor;
    private final Field packetPlayOutScoreboardObjectiveName;
    private final Field packetPlayOutScoreboardObjectiveDisplayName;
    private final Field packetPlayOutScoreboardObjectiveHealthDisplay;
    private final Field packetPlayOutScoreboardObjectiveNumberFormat;
    private final Field packetPlayOutScoreboardObjectiveMode;
    private final EmptyConstructor packetPlayOutScoreboardDisplayObjectiveConstructor;
    private final Field packetPlayOutScoreboardDisplayObjectivePosition;
    private final Field packetPlayOutScoreboardDisplayObjectiveName;
    private final EmptyConstructor packetPlayOutScoreboardScoreConstructor;
    private final Field packetPlayOutScoreboardScoreName;
    private final Field packetPlayOutScoreboardScoreObjectiveName;
    private final Field packetPlayOutScoreboardScoreValue;
    private final Field packetPlayOutScoreboardScoreAction;
    private final Invoker packetPlayOutScoreboardScoreRecordConstructor;
    private final Invoker clientBoundResetScorePacketConstructor;
    private final EmptyConstructor packetPlayOutScoreboardTeamConstructor;
    private final Field packetPlayOutScoreboardTeamName;
    private final Field packetPlayOutScoreboardTeamDisplayName;
    private final Field packetPlayOutScoreboardTeamPrefix;
    private final Field packetPlayOutScoreboardTeamSuffix;
    private final Field packetPlayOutScoreboardTeamColor;
    private final Field packetPlayOutScoreboardTeamNames;
    private final Field packetPlayOutScoreboardTeamMode;
    private final Field packetPlayOutScoreboardTeamData;
    private final EmptyConstructor scoreboardTeamDataConstructor;
    private final Field scoreboardTeamDataDisplayName;
    private final Field scoreboardTeamDataPrefix;
    private final Field scoreboardTeamDataSuffix;
    private final Field scoreboardTeamDataNametagVisibility;
    private final Field scoreboardTeamDataCollisionRule;
    private final Field scoreboardTeamDataColor;
    private final Object integerHealthDisplay;
    private final Object scoreboardActionChange;
    private final Object scoreboardActionRemove;
    private final Object chatColorWhite;
    private final Object displaySlotSidebar;
    private final Method fromString;
    private final boolean versionSpecificNMS;
    private final String basePath;
    private final boolean isNewerThan1_20_3;
    private final boolean isNewerThan1_20_5;
    private final Object blankNumberFormat;
    private final Constructor<?> styledNumberFormat;
    private final EmptyConstructor chatModifierEmptyConstructor;
    private final Field chatModifierColor;
    private final Field chatModifierBold;
    private final Field chatModifierItalic;
    private final Field chatModifierUnderlined;
    private final Field chatModifierStrikethrough;
    private final Field chatModifierObfuscated;
    private final Field chatModifierFont;
    private final Class<?> chatHexColor;
    private final Invoker chatHexColorLegacyMethod;
    private final Invoker chatHexColorHexMethod;
    private final Constructor<?> fixedNumberFormat;
    
    public ScoreboardReflection() throws ClassNotFoundException, NoSuchFieldException, SecurityException, NoSuchMethodException, IllegalArgumentException, IllegalAccessException {
        final ServerVersion current = ServerVersion.current();
        final Class<?> unsafeClass = Class.forName("sun.misc.Unsafe");
        final Field unsafeField = unsafeClass.getDeclaredField("theUnsafe");
        unsafeField.setAccessible(true);
        this.unsafe = unsafeField.get(null);
        this.allocateInstance = this.unsafe.getClass().getMethod("allocateInstance", Class.class);
        this.versionSpecificNMS = !current.isNewerThanOrEqualTo(MinecraftVersion.v1_17);
        if (this.versionSpecificNMS) {
            this.basePath = "net.minecraft.server." + current.getExactVersion() + ".";
            this.isNewerThan1_20_3 = false;
            this.isNewerThan1_20_5 = false;
        }
        else {
            this.basePath = "net.minecraft.";
            this.isNewerThan1_20_3 = current.isNewerThanOrEqualTo(MinecraftVersion.v1_20, 3);
            this.isNewerThan1_20_5 = current.isNewerThanOrEqualTo(MinecraftVersion.v1_20, 5);
        }
        final Class<?> craftPlayer = this.getCraftBukkitClass("entity.CraftPlayer");
        this.getHandle = craftPlayer.getMethod("getHandle", (Class<?>[])new Class[0]);
        final Class<?> packetPlayOutScoreboardObjective = this.getNMSClass("network.protocol.game", "PacketPlayOutScoreboardObjective");
        this.packetPlayOutScoreboardObjectiveConstructor = this.getEmptyConstructor(packetPlayOutScoreboardObjective);
        this.packetPlayOutScoreboardObjectiveName = this.getField(packetPlayOutScoreboardObjective, current.getScoreboardObjectiveNameField(this.isNewerThan1_20_5));
        this.packetPlayOutScoreboardObjectiveDisplayName = this.getField(packetPlayOutScoreboardObjective, current.getScoreboardObjectiveDisplayNameField(this.isNewerThan1_20_5));
        this.packetPlayOutScoreboardObjectiveHealthDisplay = this.getField(packetPlayOutScoreboardObjective, current.getScoreboardObjectiveHealthDisplayField(this.isNewerThan1_20_5));
        this.packetPlayOutScoreboardObjectiveNumberFormat = (this.isNewerThan1_20_3 ? this.getField(packetPlayOutScoreboardObjective, this.isNewerThan1_20_5 ? "h" : "g") : null);
        this.packetPlayOutScoreboardObjectiveMode = this.getField(packetPlayOutScoreboardObjective, current.getScoreboardObjectiveModeField(this.isNewerThan1_20_3, this.isNewerThan1_20_5));
        final Class<?> packetPlayOutScoreboardDisplayObjective = this.getNMSClass("network.protocol.game", "PacketPlayOutScoreboardDisplayObjective");
        this.packetPlayOutScoreboardDisplayObjectiveConstructor = this.getEmptyConstructor(packetPlayOutScoreboardDisplayObjective);
        this.packetPlayOutScoreboardDisplayObjectivePosition = this.getField(packetPlayOutScoreboardDisplayObjective, this.isNewerThan1_20_5 ? "b" : "a");
        this.packetPlayOutScoreboardDisplayObjectiveName = this.getField(packetPlayOutScoreboardDisplayObjective, this.isNewerThan1_20_5 ? "c" : "b");
        this.displaySlotSidebar = this.loadDisplaySlotSidebar();
        final Class<?> packetPlayOutScoreboardScore = this.getNMSClass("network.protocol.game", "PacketPlayOutScoreboardScore");
        Class<?> classIChatBaseComponent = null;
        Class<?> classNumberFormat = null;
        if (this.isNewerThan1_20_3) {
            this.packetPlayOutScoreboardScoreConstructor = null;
            this.packetPlayOutScoreboardScoreName = null;
            this.packetPlayOutScoreboardScoreObjectiveName = null;
            this.packetPlayOutScoreboardScoreValue = null;
            this.packetPlayOutScoreboardScoreAction = null;
            classIChatBaseComponent = this.getNMSClass("network.chat", "IChatBaseComponent");
            classNumberFormat = this.getNMSClass("network.chat.numbers", "NumberFormat");
            Constructor<?> packetPlayOutScoreboardScoreConstructor;
            if (!this.isNewerThan1_20_5) {
                packetPlayOutScoreboardScoreConstructor = packetPlayOutScoreboardScore.getConstructor(String.class, String.class, Integer.TYPE, classIChatBaseComponent, classNumberFormat);
            }
            else {
                packetPlayOutScoreboardScoreConstructor = packetPlayOutScoreboardScore.getConstructor(String.class, String.class, Integer.TYPE, Optional.class, Optional.class);
            }
            final Constructor<?> obj = packetPlayOutScoreboardScoreConstructor;
            Objects.requireNonNull(obj);
            this.packetPlayOutScoreboardScoreRecordConstructor = obj::newInstance;
        }
        else {
            this.packetPlayOutScoreboardScoreConstructor = this.getEmptyConstructor(packetPlayOutScoreboardScore);
            this.packetPlayOutScoreboardScoreName = this.getField(packetPlayOutScoreboardScore, "a");
            this.packetPlayOutScoreboardScoreObjectiveName = this.getField(packetPlayOutScoreboardScore, "b");
            this.packetPlayOutScoreboardScoreValue = this.getField(packetPlayOutScoreboardScore, "c");
            this.packetPlayOutScoreboardScoreAction = this.getField(packetPlayOutScoreboardScore, "d");
            this.packetPlayOutScoreboardScoreRecordConstructor = null;
        }
        final Class<?> packetPlayOutScoreboardTeam = this.getNMSClass("network.protocol.game", "PacketPlayOutScoreboardTeam");
        this.packetPlayOutScoreboardTeamConstructor = this.getEmptyConstructor(packetPlayOutScoreboardTeam);
        this.packetPlayOutScoreboardTeamName = this.getField(packetPlayOutScoreboardTeam, current.getScoreboardTeamNameField(this.isNewerThan1_20_5));
        this.packetPlayOutScoreboardTeamDisplayName = this.getField(packetPlayOutScoreboardTeam, current.getScoreboardTeamDisplayNameField());
        this.packetPlayOutScoreboardTeamPrefix = this.getField(packetPlayOutScoreboardTeam, current.getScoreboardTeamPrefixField());
        this.packetPlayOutScoreboardTeamSuffix = this.getField(packetPlayOutScoreboardTeam, current.getScoreboardTeamSuffixField());
        this.packetPlayOutScoreboardTeamColor = this.getField(packetPlayOutScoreboardTeam, current.getScoreboardColorField());
        this.packetPlayOutScoreboardTeamNames = this.getField(packetPlayOutScoreboardTeam, current.getScoreboardNamesField(this.isNewerThan1_20_5));
        this.packetPlayOutScoreboardTeamMode = this.getField(packetPlayOutScoreboardTeam, current.getScoreboardModeField(this.isNewerThan1_20_5));
        this.packetPlayOutScoreboardTeamData = this.getField(packetPlayOutScoreboardTeam, current.getScoreboardTeamDataField(this.isNewerThan1_20_5));
        if (!this.versionSpecificNMS) {
            final Class<?> teamData = this.getNMSClass("network.protocol.game", "PacketPlayOutScoreboardTeam$b");
            this.scoreboardTeamDataConstructor = this.getEmptyConstructor(teamData);
            this.scoreboardTeamDataDisplayName = this.getField(teamData, "a");
            this.scoreboardTeamDataPrefix = this.getField(teamData, "b");
            this.scoreboardTeamDataSuffix = this.getField(teamData, "c");
            this.scoreboardTeamDataNametagVisibility = this.getField(teamData, "d");
            this.scoreboardTeamDataCollisionRule = this.getField(teamData, "e");
            this.scoreboardTeamDataColor = this.getField(teamData, "f");
        }
        else {
            this.scoreboardTeamDataConstructor = null;
            this.scoreboardTeamDataDisplayName = null;
            this.scoreboardTeamDataPrefix = null;
            this.scoreboardTeamDataSuffix = null;
            this.scoreboardTeamDataNametagVisibility = null;
            this.scoreboardTeamDataCollisionRule = null;
            this.scoreboardTeamDataColor = null;
        }
        if (this.isNewerThan1_20_3) {
            final Class<?> blankFormat = this.getNMSClass("network.chat.numbers", "BlankFormat");
            this.blankNumberFormat = this.getField(blankFormat, "a").get(null);
            final Class<?> styledFormat = this.getNMSClass("network.chat.numbers", "StyledFormat");
            final Class<?> chatModifier = this.getNMSClass("network.chat", "ChatModifier");
            this.styledNumberFormat = styledFormat.getConstructor(chatModifier);
            this.chatModifierEmptyConstructor = this.getEmptyConstructor(chatModifier);
            this.chatModifierColor = this.getField(chatModifier, "c");
            this.chatModifierBold = this.getField(chatModifier, "d");
            this.chatModifierItalic = this.getField(chatModifier, "e");
            this.chatModifierUnderlined = this.getField(chatModifier, "f");
            this.chatModifierStrikethrough = this.getField(chatModifier, "g");
            this.chatModifierObfuscated = this.getField(chatModifier, "h");
            this.chatModifierFont = this.getField(chatModifier, "l");
            this.chatHexColor = this.getNMSClass("network.chat", "ChatHexColor");
            final Object map = this.getField(this.chatHexColor, "d").get(null);
            final Method getMethod = map.getClass().getDeclaredMethod("get", Object.class);
            this.chatHexColorLegacyMethod = (objects -> getMethod.invoke(map, objects));
            final Method getHexMethod = this.findMethod(this.chatHexColor, Integer.TYPE);
            this.chatHexColorHexMethod = (objects -> getHexMethod.invoke(null, objects));
            final Class<?> fixedClass = this.getNMSClass("network.chat.numbers", "FixedFormat");
            this.fixedNumberFormat = fixedClass.getConstructor(classIChatBaseComponent);
            final Class<?> clientBoundResetScorePacket = this.getNMSClass("network.protocol.game", "ClientboundResetScorePacket");
            final Constructor<?> clientBoundResetScorePacketConstructor = clientBoundResetScorePacket.getConstructor(String.class, String.class);
            this.clientBoundResetScorePacketConstructor = (objects -> clientBoundResetScorePacketConstructor.newInstance(objects));
            this.scoreboardActionChange = null;
            this.scoreboardActionRemove = null;
        }
        else {
            this.blankNumberFormat = null;
            this.styledNumberFormat = null;
            this.chatModifierEmptyConstructor = null;
            this.chatModifierColor = null;
            this.chatModifierBold = null;
            this.chatModifierItalic = null;
            this.chatModifierUnderlined = null;
            this.chatModifierStrikethrough = null;
            this.chatModifierObfuscated = null;
            this.chatModifierFont = null;
            this.chatHexColor = null;
            this.chatHexColorLegacyMethod = null;
            this.chatHexColorHexMethod = null;
            this.fixedNumberFormat = null;
            this.clientBoundResetScorePacketConstructor = null;
            final Class<?> scoreboardActionClass = this.getNMSClass("server", current.getScoreboardActionClass());
            this.scoreboardActionChange = this.getEnumValue(scoreboardActionClass, "CHANGE");
            this.scoreboardActionRemove = this.getEnumValue(scoreboardActionClass, "REMOVE");
        }
        this.integerHealthDisplay = this.getEnumValue(this.getNMSClass("world.scores.criteria", "IScoreboardCriteria$EnumScoreboardHealthDisplay"), "INTEGER");
        final Class<?> craftChatMessage = this.getCraftBukkitClass("util.CraftChatMessage");
        this.fromString = craftChatMessage.getMethod("fromString", String.class);
        final Class<?> enumChatFormat = this.getNMSClass("", "EnumChatFormat");
        this.chatColorWhite = this.getEnumValue(enumChatFormat, "WHITE");
        final Class<?> entityPlayer = this.getNMSClass("server.level", "EntityPlayer");
        final Class<?> playerConnectionClass = this.getNMSClass("server.network", "PlayerConnection");
        final Class<?> packetClass = this.getNMSClass("network.protocol", "Packet");
        this.playerConnection = this.getFieldOfType(entityPlayer, playerConnectionClass);
        this.sendPacket = (this.displaySlotSidebar.equals(1) ? this.findMethod(playerConnectionClass, packetClass) : this.findMethod(playerConnectionClass.getSuperclass(), packetClass));
    }
    
    private Object loadDisplaySlotSidebar() {
        try {
            final Class<?> clazz = this.getNMSClass("world.scores", "DisplaySlot");
            return this.getEnumValue(clazz, "SIDEBAR");
        }
        catch (final ClassNotFoundException e) {
            return 1;
        }
    }
    
    public Object fromString(final String text) {
        try {
            if (ServerVersion.current().isLegacy()) {
                return text;
            }
            return Array.get(this.fromString.invoke(null, text), 0);
        }
        catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public void sendPacket(final Player player, final Object packet) {
        try {
            final Object entityPlayer = this.getHandle.invoke(player, new Object[0]);
            final Object entityConnection = this.playerConnection.get(entityPlayer);
            this.sendPacket.invoke(entityConnection, packet);
        }
        catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            e.printStackTrace();
        }
    }
    
    public void sendPacket(final ScoreboardPlayer player, final Object packet) {
        if (player != null && player.getPlayer() != null) {
            this.sendPacket(player.getPlayer(), packet);
        }
    }
    
    private EmptyConstructor getEmptyConstructor(final Class<?> clazz) {
        try {
            final Constructor<?> constructor = clazz.getConstructor((Class<?>[])new Class[0]);
            Objects.requireNonNull(constructor);
            return () -> rec$.newInstance(new Object[0]);
        }
        catch (final NoSuchMethodException e) {
            return () -> this.allocateInstance.invoke(this.unsafe, clazz);
        }
    }
    
    private Field getField(final Class<?> clazz, final String name) throws NoSuchFieldException, SecurityException {
        if (name == null) {
            return null;
        }
        final Field field = clazz.getDeclaredField(name);
        field.setAccessible(true);
        return field;
    }
    
    private Field getFieldOfType(final Class<?> clazz, final Class<?> type) throws NoSuchFieldException {
        for (final Field field : clazz.getDeclaredFields()) {
            if (field.getType() == type) {
                return field;
            }
        }
        throw new NoSuchFieldException("Class " + clazz.getName() + " does not have a field of type " + type.getName());
    }
    
    public <T extends Enum<T>> T getEnumValue(final Class<?> enumClass, final String value) {
        return Enum.valueOf(enumClass.asSubclass(Enum.class), value);
    }
    
    public Class<?> getNMSClass(final String specificPath, final String name) throws ClassNotFoundException {
        if (this.versionSpecificNMS) {
            return Class.forName(this.basePath + name);
        }
        if (specificPath.isEmpty()) {
            return Class.forName(this.basePath + name);
        }
        return Class.forName(this.basePath + specificPath + "." + name);
    }
    
    public Class<?> getCraftBukkitClass(final String name) throws ClassNotFoundException {
        final ServerVersion current = ServerVersion.current();
        if (current.isRelocated()) {
            return Class.forName("org.bukkit.craftbukkit." + current.getExactVersion() + "." + name);
        }
        return Class.forName("org.bukkit.craftbukkit." + name);
    }
    
    private Method findMethod(final Class<?> clazz, final Class<?>... parameters) throws NoSuchMethodException {
        for (final Method method : clazz.getMethods()) {
            if (Arrays.equals(method.getParameterTypes(), parameters)) {
                return method;
            }
        }
        throw new NoSuchMethodException("Class " + clazz + " does not have a method with parameters " + Arrays.stream(parameters).map((Function<? super Class<?>, ?>)Class::getName).collect((Collector<? super Object, ?, String>)Collectors.joining(", ")));
    }
    
    public Object getUnsafe() {
        return this.unsafe;
    }
    
    public Method getAllocateInstance() {
        return this.allocateInstance;
    }
    
    public Field getPlayerConnection() {
        return this.playerConnection;
    }
    
    public Method getGetHandle() {
        return this.getHandle;
    }
    
    public Method getSendPacket() {
        return this.sendPacket;
    }
    
    public EmptyConstructor getPacketPlayOutScoreboardObjectiveConstructor() {
        return this.packetPlayOutScoreboardObjectiveConstructor;
    }
    
    public Field getPacketPlayOutScoreboardObjectiveName() {
        return this.packetPlayOutScoreboardObjectiveName;
    }
    
    public Field getPacketPlayOutScoreboardObjectiveDisplayName() {
        return this.packetPlayOutScoreboardObjectiveDisplayName;
    }
    
    public Field getPacketPlayOutScoreboardObjectiveHealthDisplay() {
        return this.packetPlayOutScoreboardObjectiveHealthDisplay;
    }
    
    public Field getPacketPlayOutScoreboardObjectiveNumberFormat() {
        return this.packetPlayOutScoreboardObjectiveNumberFormat;
    }
    
    public Field getPacketPlayOutScoreboardObjectiveMode() {
        return this.packetPlayOutScoreboardObjectiveMode;
    }
    
    public EmptyConstructor getPacketPlayOutScoreboardDisplayObjectiveConstructor() {
        return this.packetPlayOutScoreboardDisplayObjectiveConstructor;
    }
    
    public Field getPacketPlayOutScoreboardDisplayObjectivePosition() {
        return this.packetPlayOutScoreboardDisplayObjectivePosition;
    }
    
    public Field getPacketPlayOutScoreboardDisplayObjectiveName() {
        return this.packetPlayOutScoreboardDisplayObjectiveName;
    }
    
    public EmptyConstructor getPacketPlayOutScoreboardScoreConstructor() {
        return this.packetPlayOutScoreboardScoreConstructor;
    }
    
    public Field getPacketPlayOutScoreboardScoreName() {
        return this.packetPlayOutScoreboardScoreName;
    }
    
    public Field getPacketPlayOutScoreboardScoreObjectiveName() {
        return this.packetPlayOutScoreboardScoreObjectiveName;
    }
    
    public Field getPacketPlayOutScoreboardScoreValue() {
        return this.packetPlayOutScoreboardScoreValue;
    }
    
    public Field getPacketPlayOutScoreboardScoreAction() {
        return this.packetPlayOutScoreboardScoreAction;
    }
    
    public Invoker getPacketPlayOutScoreboardScoreRecordConstructor() {
        return this.packetPlayOutScoreboardScoreRecordConstructor;
    }
    
    public Invoker getClientBoundResetScorePacketConstructor() {
        return this.clientBoundResetScorePacketConstructor;
    }
    
    public EmptyConstructor getPacketPlayOutScoreboardTeamConstructor() {
        return this.packetPlayOutScoreboardTeamConstructor;
    }
    
    public Field getPacketPlayOutScoreboardTeamName() {
        return this.packetPlayOutScoreboardTeamName;
    }
    
    public Field getPacketPlayOutScoreboardTeamDisplayName() {
        return this.packetPlayOutScoreboardTeamDisplayName;
    }
    
    public Field getPacketPlayOutScoreboardTeamPrefix() {
        return this.packetPlayOutScoreboardTeamPrefix;
    }
    
    public Field getPacketPlayOutScoreboardTeamSuffix() {
        return this.packetPlayOutScoreboardTeamSuffix;
    }
    
    public Field getPacketPlayOutScoreboardTeamColor() {
        return this.packetPlayOutScoreboardTeamColor;
    }
    
    public Field getPacketPlayOutScoreboardTeamNames() {
        return this.packetPlayOutScoreboardTeamNames;
    }
    
    public Field getPacketPlayOutScoreboardTeamMode() {
        return this.packetPlayOutScoreboardTeamMode;
    }
    
    public Field getPacketPlayOutScoreboardTeamData() {
        return this.packetPlayOutScoreboardTeamData;
    }
    
    public EmptyConstructor getScoreboardTeamDataConstructor() {
        return this.scoreboardTeamDataConstructor;
    }
    
    public Field getScoreboardTeamDataDisplayName() {
        return this.scoreboardTeamDataDisplayName;
    }
    
    public Field getScoreboardTeamDataPrefix() {
        return this.scoreboardTeamDataPrefix;
    }
    
    public Field getScoreboardTeamDataSuffix() {
        return this.scoreboardTeamDataSuffix;
    }
    
    public Field getScoreboardTeamDataNametagVisibility() {
        return this.scoreboardTeamDataNametagVisibility;
    }
    
    public Field getScoreboardTeamDataCollisionRule() {
        return this.scoreboardTeamDataCollisionRule;
    }
    
    public Field getScoreboardTeamDataColor() {
        return this.scoreboardTeamDataColor;
    }
    
    public Object getIntegerHealthDisplay() {
        return this.integerHealthDisplay;
    }
    
    public Object getScoreboardActionChange() {
        return this.scoreboardActionChange;
    }
    
    public Object getScoreboardActionRemove() {
        return this.scoreboardActionRemove;
    }
    
    public Object getChatColorWhite() {
        return this.chatColorWhite;
    }
    
    public Object getDisplaySlotSidebar() {
        return this.displaySlotSidebar;
    }
    
    public Method getFromString() {
        return this.fromString;
    }
    
    public boolean isVersionSpecificNMS() {
        return this.versionSpecificNMS;
    }
    
    public String getBasePath() {
        return this.basePath;
    }
    
    public boolean isNewerThan1_20_3() {
        return this.isNewerThan1_20_3;
    }
    
    public boolean isNewerThan1_20_5() {
        return this.isNewerThan1_20_5;
    }
    
    public Object getBlankNumberFormat() {
        return this.blankNumberFormat;
    }
    
    public Constructor<?> getStyledNumberFormat() {
        return this.styledNumberFormat;
    }
    
    public EmptyConstructor getChatModifierEmptyConstructor() {
        return this.chatModifierEmptyConstructor;
    }
    
    public Field getChatModifierColor() {
        return this.chatModifierColor;
    }
    
    public Field getChatModifierBold() {
        return this.chatModifierBold;
    }
    
    public Field getChatModifierItalic() {
        return this.chatModifierItalic;
    }
    
    public Field getChatModifierUnderlined() {
        return this.chatModifierUnderlined;
    }
    
    public Field getChatModifierStrikethrough() {
        return this.chatModifierStrikethrough;
    }
    
    public Field getChatModifierObfuscated() {
        return this.chatModifierObfuscated;
    }
    
    public Field getChatModifierFont() {
        return this.chatModifierFont;
    }
    
    public Class<?> getChatHexColor() {
        return this.chatHexColor;
    }
    
    public Invoker getChatHexColorLegacyMethod() {
        return this.chatHexColorLegacyMethod;
    }
    
    public Invoker getChatHexColorHexMethod() {
        return this.chatHexColorHexMethod;
    }
    
    public Constructor<?> getFixedNumberFormat() {
        return this.fixedNumberFormat;
    }
    
    public interface EmptyConstructor
    {
        Object newInstance() throws InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException;
    }
    
    public interface Invoker
    {
        Object invoke(final Object... p0) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException, InstantiationException;
    }
}
