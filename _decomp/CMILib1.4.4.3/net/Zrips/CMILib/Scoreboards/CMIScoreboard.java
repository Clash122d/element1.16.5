// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Scoreboards;

import java.util.concurrent.ConcurrentHashMap;
import net.Zrips.CMILib.CMILib;
import java.lang.reflect.Field;
import net.minecraft.server.ScoreboardServer;
import net.minecraft.network.protocol.game.PacketPlayOutScoreboardScore;
import net.minecraft.network.protocol.game.PacketPlayOutScoreboardDisplayObjective;
import java.util.List;
import java.lang.reflect.Constructor;
import net.Zrips.CMILib.Colors.CMIChatColor;
import net.minecraft.network.protocol.game.PacketPlayOutScoreboardObjective;
import net.minecraft.network.chat.numbers.NumberFormat;
import net.minecraft.world.scores.criteria.IScoreboardCriteria;
import net.minecraft.world.scores.Scoreboard;
import net.minecraft.world.scores.ScoreboardObjective;
import net.minecraft.network.chat.IChatBaseComponent;
import net.Zrips.CMILib.Version.Version;
import org.bukkit.scoreboard.Objective;
import org.bukkit.entity.Player;
import java.util.Iterator;
import net.Zrips.CMILib.Version.Schedulers.CMIScheduler;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.Bukkit;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentMap;

public class CMIScoreboard
{
    private static ConcurrentMap<UUID, ScoreboardInfo> timerMap;
    private static final String objName = "CMIScoreboard";
    private static Class<?> nmsChatSerializer;
    private static Class<?> nmsIChatBaseComponent;
    
    private static void runScheduler() {
        for (final Map.Entry<UUID, ScoreboardInfo> map : CMIScoreboard.timerMap.entrySet()) {
            if (System.currentTimeMillis() > map.getValue().getTime() + map.getValue().getKeepSeconds() * 1000L) {
                final Player player = Bukkit.getPlayer((UUID)map.getKey());
                if (player != null) {
                    removeScoreBoard(player);
                    player.getScoreboard().clearSlot(DisplaySlot.SIDEBAR);
                    if (map.getValue().getObj() != null) {
                        try {
                            final Objective obj = player.getScoreboard().getObjective(map.getValue().getObj().getName());
                            if (obj != null) {
                                obj.setDisplaySlot(DisplaySlot.SIDEBAR);
                            }
                        }
                        catch (final IllegalStateException ex) {}
                    }
                }
                CMIScoreboard.timerMap.remove(map.getKey());
            }
        }
        if (CMIScoreboard.timerMap.size() > 0) {
            CMIScheduler.get().runTaskLater(() -> runScheduler(), 20L);
        }
    }
    
    private static void addNew(final Player player, final int keepSeconds) {
        CMIScoreboard.timerMap.put(player.getUniqueId(), new ScoreboardInfo(player.getScoreboard(), DisplaySlot.SIDEBAR, keepSeconds));
        runScheduler();
    }
    
    public static void removeScoreBoard(final Player player) {
        try {
            if (Version.isCurrentEqualOrHigher(Version.v1_20_R3)) {
                Object serialized = null;
                try {
                    serialized = CMIScoreboard.nmsChatSerializer.getMethod("a", String.class).invoke(null, "[\"\"]");
                }
                catch (final Exception ex) {
                    ex.printStackTrace();
                }
                final ScoreboardObjective sobj = new ScoreboardObjective((Scoreboard)null, "", (IScoreboardCriteria)null, (IChatBaseComponent)serialized, (IScoreboardCriteria.EnumScoreboardHealthDisplay)null, false, (NumberFormat)null);
                final Object pp1 = PacketPlayOutScoreboardObjective.class.getConstructor(sobj.getClass(), Integer.TYPE).newInstance(sobj, 1);
                setField(pp1, "d", player.getName());
                setField(pp1, "f", IScoreboardCriteria.EnumScoreboardHealthDisplay.b);
                sendPacket(player, pp1);
            }
            else if (Version.isCurrentEqualOrHigher(Version.v1_19_R1)) {
                Object serialized = null;
                try {
                    serialized = CMIScoreboard.nmsChatSerializer.getMethod("a", String.class).invoke(null, "[\"\"]");
                }
                catch (final Exception ex) {
                    ex.printStackTrace();
                }
                final Constructor<ScoreboardObjective> cons = ScoreboardObjective.class.getConstructor(Scoreboard.class, String.class, IScoreboardCriteria.class, IChatBaseComponent.class, IScoreboardCriteria.EnumScoreboardHealthDisplay.class);
                final ScoreboardObjective sobj2 = cons.newInstance(null, "", null, serialized, null);
                final Object pp2 = PacketPlayOutScoreboardObjective.class.getConstructor(sobj2.getClass(), Integer.TYPE).newInstance(sobj2, 1);
                setField(pp2, "d", player.getName());
                setField(pp2, "f", IScoreboardCriteria.EnumScoreboardHealthDisplay.b);
                sendPacket(player, pp2);
            }
            else if (Version.isCurrentEqualOrHigher(Version.v1_17_R1)) {
                final Constructor<ScoreboardObjective> cons2 = ScoreboardObjective.class.getConstructor(Scoreboard.class, String.class, IScoreboardCriteria.class, IChatBaseComponent.class, IScoreboardCriteria.EnumScoreboardHealthDisplay.class);
                final ScoreboardObjective sobj = cons2.newInstance(null, "", null, (IChatBaseComponent)Class.forName("net.minecraft.network.chat.ChatComponentText").getConstructor(String.class).newInstance(CMIChatColor.translate("")), null);
                final Object pp1 = PacketPlayOutScoreboardObjective.class.getConstructor(sobj.getClass(), Integer.TYPE).newInstance(sobj, 1);
                setField(pp1, "d", player.getName());
                setField(pp1, "f", IScoreboardCriteria.EnumScoreboardHealthDisplay.b);
                sendPacket(player, pp1);
            }
            else if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
                final Object pp3 = getNMSClass("PacketPlayOutScoreboardObjective").getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
                setField(pp3, "a", player.getName());
                setField(pp3, "d", 1);
                sendPacket(player, pp3);
            }
            else {
                final Object boards = getNMSClass("Scoreboard").getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
                final Object obj = boards.getClass().getMethod("registerObjective", String.class, getNMSClass("IScoreboardCriteria")).invoke(boards, "CMIScoreboard", getNMSClass("ScoreboardBaseCriteria").getConstructor(String.class).newInstance("JobsDummy"));
                sendPacket(player, getNMSClass("PacketPlayOutScoreboardObjective").getConstructor(obj.getClass(), Integer.TYPE).newInstance(obj, 1));
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void show(final Player player, final String displayName, final List<String> lines, final int keepSeconds) {
        CMIScheduler.get().runTaskAsynchronously(() -> {
            setScoreBoard(player, displayName, lines);
            addNew(player, keepSeconds);
        });
    }
    
    private static void setScoreBoard(final Player player, final String displayName, final List<String> lines) {
        removeScoreBoard(player);
        try {
            if (Version.isCurrentEqualOrHigher(Version.v1_20_R3)) {
                Object serialized = null;
                try {
                    serialized = CMIScoreboard.nmsChatSerializer.getMethod("a", String.class).invoke(null, "[\"" + CMIChatColor.translate(displayName) + "\"]");
                }
                catch (final Exception ex) {
                    ex.printStackTrace();
                }
                final ScoreboardObjective sobj = new ScoreboardObjective((Scoreboard)null, player.getName(), (IScoreboardCriteria)null, (IChatBaseComponent)serialized, (IScoreboardCriteria.EnumScoreboardHealthDisplay)null, false, (NumberFormat)null);
                final Object pp1 = PacketPlayOutScoreboardObjective.class.getConstructor(sobj.getClass(), Integer.TYPE).newInstance(sobj, 0);
                setField(pp1, "d", player.getName());
                setField(pp1, "f", IScoreboardCriteria.EnumScoreboardHealthDisplay.b);
                sendPacket(player, pp1);
                final PacketPlayOutScoreboardDisplayObjective obj = new PacketPlayOutScoreboardDisplayObjective(net.minecraft.world.scores.DisplaySlot.b, sobj);
                final Field field = obj.getClass().getDeclaredField("b");
                field.setAccessible(true);
                field.set(obj, player.getName());
                sendPacket(player, obj);
                for (int i = 0; i < 15 && i < lines.size(); ++i) {
                    final PacketPlayOutScoreboardScore PacketPlayOutScoreboardScore = new PacketPlayOutScoreboardScore(CMIChatColor.translate(lines.get(i)), player.getName(), 15 - i, (IChatBaseComponent)null, (NumberFormat)null);
                    sendPacket(player, PacketPlayOutScoreboardScore);
                }
            }
            else if (Version.isCurrentEqualOrHigher(Version.v1_20_R2)) {
                Object serialized = null;
                try {
                    serialized = CMIScoreboard.nmsChatSerializer.getMethod("a", String.class).invoke(null, "[\"" + CMIChatColor.translate(displayName) + "\"]");
                }
                catch (final Exception ex) {
                    ex.printStackTrace();
                }
                final Constructor<ScoreboardObjective> cons = ScoreboardObjective.class.getConstructor(Scoreboard.class, String.class, IScoreboardCriteria.class, IChatBaseComponent.class, IScoreboardCriteria.EnumScoreboardHealthDisplay.class);
                final ScoreboardObjective sobj2 = cons.newInstance(null, player.getName(), null, serialized, null);
                final Object pp2 = PacketPlayOutScoreboardObjective.class.getConstructor(sobj2.getClass(), Integer.TYPE).newInstance(sobj2, 0);
                setField(pp2, "d", player.getName());
                setField(pp2, "f", IScoreboardCriteria.EnumScoreboardHealthDisplay.b);
                sendPacket(player, pp2);
                final PacketPlayOutScoreboardDisplayObjective obj2 = new PacketPlayOutScoreboardDisplayObjective(net.minecraft.world.scores.DisplaySlot.b, sobj2);
                final Field field2 = obj2.getClass().getDeclaredField("b");
                field2.setAccessible(true);
                field2.set(obj2, player.getName());
                sendPacket(player, obj2);
                for (int j = 0; j < 15 && j < lines.size(); ++j) {
                    final PacketPlayOutScoreboardScore PacketPlayOutScoreboardScore2 = PacketPlayOutScoreboardScore.class.getConstructor(ScoreboardServer.Action.class, String.class, String.class, Integer.TYPE).newInstance(ScoreboardServer.Action.a, player.getName(), null, 0);
                    setField(PacketPlayOutScoreboardScore2, "a", CMIChatColor.translate(lines.get(j)));
                    setField(PacketPlayOutScoreboardScore2, "c", 15 - j);
                    sendPacket(player, PacketPlayOutScoreboardScore2);
                }
            }
            else if (Version.isCurrentEqualOrHigher(Version.v1_19_R1)) {
                Object serialized = null;
                try {
                    serialized = CMIScoreboard.nmsChatSerializer.getMethod("a", String.class).invoke(null, "[\"" + CMIChatColor.translate(displayName) + "\"]");
                }
                catch (final Exception ex) {
                    ex.printStackTrace();
                }
                final Constructor<ScoreboardObjective> cons = ScoreboardObjective.class.getConstructor(Scoreboard.class, String.class, IScoreboardCriteria.class, IChatBaseComponent.class, IScoreboardCriteria.EnumScoreboardHealthDisplay.class);
                final ScoreboardObjective sobj2 = cons.newInstance(null, player.getName(), null, serialized, null);
                final Object pp2 = PacketPlayOutScoreboardObjective.class.getConstructor(sobj2.getClass(), Integer.TYPE).newInstance(sobj2, 0);
                setField(pp2, "d", player.getName());
                setField(pp2, "f", IScoreboardCriteria.EnumScoreboardHealthDisplay.b);
                sendPacket(player, pp2);
                final Constructor<PacketPlayOutScoreboardDisplayObjective> constructor = PacketPlayOutScoreboardDisplayObjective.class.getConstructor(Integer.TYPE, ScoreboardObjective.class);
                final PacketPlayOutScoreboardDisplayObjective obj3 = constructor.newInstance(1, sobj2);
                final Field field3 = obj3.getClass().getDeclaredField("b");
                field3.setAccessible(true);
                field3.set(obj3, player.getName());
                sendPacket(player, obj3);
                for (int k = 0; k < 15 && k < lines.size(); ++k) {
                    final PacketPlayOutScoreboardScore PacketPlayOutScoreboardScore3 = PacketPlayOutScoreboardScore.class.getConstructor(ScoreboardServer.Action.class, String.class, String.class, Integer.TYPE).newInstance(ScoreboardServer.Action.a, player.getName(), null, 0);
                    setField(PacketPlayOutScoreboardScore3, "a", CMIChatColor.translate(lines.get(k)));
                    setField(PacketPlayOutScoreboardScore3, "c", 15 - k);
                    sendPacket(player, PacketPlayOutScoreboardScore3);
                }
            }
            else if (Version.isCurrentEqualOrHigher(Version.v1_17_R1)) {
                final Constructor<ScoreboardObjective> cons2 = ScoreboardObjective.class.getConstructor(Scoreboard.class, String.class, IScoreboardCriteria.class, IChatBaseComponent.class, IScoreboardCriteria.EnumScoreboardHealthDisplay.class);
                final ScoreboardObjective sobj = cons2.newInstance(null, player.getName(), null, Class.forName("net.minecraft.network.chat.ChatComponentText").getConstructor(String.class).newInstance(CMIChatColor.translate(displayName)), null);
                final Object pp1 = PacketPlayOutScoreboardObjective.class.getConstructor(sobj.getClass(), Integer.TYPE).newInstance(sobj, 0);
                setField(pp1, "d", player.getName());
                setField(pp1, "f", IScoreboardCriteria.EnumScoreboardHealthDisplay.b);
                sendPacket(player, pp1);
                final Constructor<PacketPlayOutScoreboardDisplayObjective> constructor2 = PacketPlayOutScoreboardDisplayObjective.class.getConstructor(Integer.TYPE, ScoreboardObjective.class);
                final PacketPlayOutScoreboardDisplayObjective obj2 = constructor2.newInstance(1, sobj);
                final Field field2 = obj2.getClass().getDeclaredField("b");
                field2.setAccessible(true);
                field2.set(obj2, player.getName());
                sendPacket(player, obj2);
                for (int j = 0; j < 15 && j < lines.size(); ++j) {
                    final PacketPlayOutScoreboardScore PacketPlayOutScoreboardScore2 = PacketPlayOutScoreboardScore.class.getConstructor(ScoreboardServer.Action.class, String.class, String.class, Integer.TYPE).newInstance(ScoreboardServer.Action.a, player.getName(), null, 0);
                    setField(PacketPlayOutScoreboardScore2, "a", CMIChatColor.translate(lines.get(j)));
                    setField(PacketPlayOutScoreboardScore2, "c", 15 - j);
                    sendPacket(player, PacketPlayOutScoreboardScore2);
                }
            }
            else if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
                final Object pp3 = getNMSClass("PacketPlayOutScoreboardObjective").getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
                setField(pp3, "a", player.getName());
                setField(pp3, "d", 0);
                setField(pp3, "b", getNMSClass("ChatComponentText").getConstructor(String.class).newInstance(CMIChatColor.translate(displayName)));
                setField(pp3, "c", getNMSClass("IScoreboardCriteria$EnumScoreboardHealthDisplay").getEnumConstants()[1]);
                sendPacket(player, pp3);
                final Object d0 = getNMSClass("PacketPlayOutScoreboardDisplayObjective").getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
                setField(d0, "a", 1);
                setField(d0, "b", player.getName());
                sendPacket(player, d0);
                for (int l = 0; l < 15 && l < lines.size(); ++l) {
                    final Object PacketPlayOutScoreboardScore4 = getNMSClass("PacketPlayOutScoreboardScore").getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
                    setField(PacketPlayOutScoreboardScore4, "a", CMIChatColor.translate(lines.get(l)));
                    setField(PacketPlayOutScoreboardScore4, "b", player.getName());
                    setField(PacketPlayOutScoreboardScore4, "c", 15 - l);
                    setField(PacketPlayOutScoreboardScore4, "d", getNMSClass("ScoreboardServer$Action").getEnumConstants()[0]);
                    sendPacket(player, PacketPlayOutScoreboardScore4);
                }
            }
            else {
                final Object boards = getNMSClass("Scoreboard").getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
                final Object obj4 = boards.getClass().getMethod("registerObjective", String.class, getNMSClass("IScoreboardCriteria")).invoke(boards, "CMIScoreboard", getNMSClass("ScoreboardBaseCriteria").getConstructor(String.class).newInstance("JobsDummy"));
                obj4.getClass().getMethod("setDisplayName", String.class).invoke(obj4, CMIChatColor.translate(displayName));
                sendPacket(player, getNMSClass("PacketPlayOutScoreboardObjective").getConstructor(obj4.getClass(), Integer.TYPE).newInstance(obj4, 1));
                sendPacket(player, getNMSClass("PacketPlayOutScoreboardObjective").getConstructor(obj4.getClass(), Integer.TYPE).newInstance(obj4, 0));
                sendPacket(player, getNMSClass("PacketPlayOutScoreboardDisplayObjective").getConstructor(Integer.TYPE, getNMSClass("ScoreboardObjective")).newInstance(1, obj4));
                for (int l = 0; l < 15; ++l) {
                    if (l >= lines.size()) {
                        break;
                    }
                    final Object packet2 = getNMSClass("ScoreboardScore").getConstructor(getNMSClass("Scoreboard"), getNMSClass("ScoreboardObjective"), String.class).newInstance(boards, obj4, CMIChatColor.translate(lines.get(l)));
                    packet2.getClass().getMethod("setScore", Integer.TYPE).invoke(packet2, 15 - l);
                    sendPacket(player, getNMSClass("PacketPlayOutScoreboardScore").getConstructor(getNMSClass("ScoreboardScore")).newInstance(packet2));
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    private static void setField(final Object edit, final String fieldName, final Object value) {
        try {
            final Field field = edit.getClass().getDeclaredField(fieldName);
            field.setAccessible(true);
            field.set(edit, value);
        }
        catch (final NoSuchFieldException | IllegalAccessException e) {
            e.printStackTrace();
        }
    }
    
    private static void sendPacket(final Player player, final Object packet) {
        try {
            CMILib.getInstance().getReflectionManager().sendPlayerPacket(player, packet);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    private static Class<?> getNMSClass(final String nmsClassString) throws ClassNotFoundException {
        return CMILib.getInstance().getReflectionManager().getMinecraftClass(nmsClassString);
    }
    
    static {
        CMIScoreboard.timerMap = new ConcurrentHashMap<UUID, ScoreboardInfo>();
        if (Version.isCurrentEqualOrHigher(Version.v1_19_R1)) {
            try {
                CMIScoreboard.nmsIChatBaseComponent = Class.forName("net.minecraft.network.chat.IChatBaseComponent");
                CMIScoreboard.nmsChatSerializer = Class.forName("net.minecraft.network.chat.IChatBaseComponent$ChatSerializer");
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
    }
}
