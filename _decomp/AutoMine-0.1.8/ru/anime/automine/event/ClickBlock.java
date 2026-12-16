// 
// Decompiled by Procyon v0.6.0
// 

package ru.anime.automine.event;

import java.util.Iterator;
import ru.anime.automine.util.Pair;
import org.bukkit.World;
import ru.anime.automine.automine.CreateAutoMine;
import org.bukkit.Sound;
import ru.anime.automine.Main;
import ru.anime.automine.automine.AutoMine;
import ru.anime.automine.automine.TypeMine;
import org.bukkit.Material;
import java.util.ArrayList;
import java.util.TreeMap;
import java.util.List;
import ru.anime.automine.command.AutoMineCommand;
import org.bukkit.event.EventHandler;
import ru.anime.automine.util.Hex;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.Location;
import java.util.Map;
import java.util.UUID;
import java.util.HashMap;
import org.bukkit.event.Listener;

public class ClickBlock implements Listener
{
    private final HashMap<UUID, Long> antiDoubleClick;
    public static Map<UUID, Map<String, Location>> playerCreate;
    
    public ClickBlock() {
        this.antiDoubleClick = new HashMap<UUID, Long>();
    }
    
    @EventHandler
    public void onPlayerInteract(final PlayerInteractEvent event) {
        final UUID playerId = event.getPlayer().getUniqueId();
        if (!ClickBlock.playerCreate.containsKey(playerId)) {
            return;
        }
        if (event.getAction() == Action.LEFT_CLICK_BLOCK) {
            final Location firstLocation = event.getClickedBlock().getLocation();
            ClickBlock.playerCreate.get(playerId).put("firstLocation", firstLocation);
            event.getPlayer().sendMessage(Hex.color("&a\u041f\u0435\u0440\u0432\u0430\u044f \u0442\u043e\u0447\u043a\u0430: " + firstLocation.getBlockX() + " " + firstLocation.getBlockY() + " " + firstLocation.getBlockZ()));
            this.createAutoMine(ClickBlock.playerCreate.get(playerId), event);
            event.setCancelled(true);
        }
        else if (event.getAction() == Action.RIGHT_CLICK_BLOCK) {
            if (this.antiDoubleClick.getOrDefault(event.getPlayer().getUniqueId(), 0L) > System.currentTimeMillis()) {
                return;
            }
            this.antiDoubleClick.put(event.getPlayer().getUniqueId(), System.currentTimeMillis() + 20L);
            final Location secondLocation = event.getClickedBlock().getLocation();
            ClickBlock.playerCreate.get(playerId).put("secondLocation", secondLocation);
            event.getPlayer().sendMessage(Hex.color("&a\u0412\u0442\u043e\u0440\u0430\u044f \u0442\u043e\u0447\u043a\u0430: " + secondLocation.getBlockX() + " " + secondLocation.getBlockY() + " " + secondLocation.getBlockZ()));
            this.createAutoMine(ClickBlock.playerCreate.get(playerId), event);
            event.setCancelled(true);
        }
    }
    
    public void createAutoMine(final Map<String, Location> locations, final PlayerInteractEvent event) {
        final Location firstLocation = locations.get("firstLocation");
        final Location secondLocation = locations.get("secondLocation");
        if (firstLocation != null && secondLocation != null) {
            final String key = AutoMineCommand.nameAutoMine.get(event.getPlayer().getUniqueId());
            final List<String> lines = List.of("\u0422\u0435\u043a\u0443\u0449\u0430\u044f \u0448\u0430\u0445\u0442\u0430: %am_current_" + key, "\u0421\u043b\u0435\u0434\u0443\u044e\u0449\u0430\u044f \u0448\u0430\u0445\u0442\u0430: %am_next_" + key, "\u0414\u043e \u043e\u0431\u043d\u043e\u0432\u043b\u0435\u043d\u0438\u044f: %am_time_" + key);
            final Map<Float, String> blockListDefault = new TreeMap<Float, String>();
            blockListDefault.put(50.0f, "IRON_ORE");
            blockListDefault.put(100.0f, "STONE");
            final Map<Float, String> blockListSuper = new TreeMap<Float, String>();
            blockListSuper.put(50.0f, "GOLD_ORE");
            blockListSuper.put(100.0f, "STONE");
            final List<String> messageDefault = new ArrayList<String>();
            messageDefault.add(" ");
            messageDefault.add("\u0428\u0430\u0445\u0442\u0430 \u043e\u0431\u043d\u043e\u0432\u0438\u043b\u0430\u0441\u044c");
            messageDefault.add(" ");
            final List<String> messageSuper = new ArrayList<String>();
            final Map<Material, String> custom = new HashMap<Material, String>();
            custom.put(Material.DIRT, "<GIVE><DIAMOND>");
            final TypeMine typeMine = new TypeMine("default", "\u041e\u0431\u044b\u0447\u043d\u0430\u044f", 100, mapToList(blockListDefault), messageDefault, custom);
            final TypeMine typeMine2 = new TypeMine("super", "\u0420\u0435\u0434\u043a\u0430\u044f", 50, mapToList(blockListSuper), messageSuper, custom);
            final List<TypeMine> typeList = List.of(typeMine, typeMine2);
            final AutoMine autoMine = new AutoMine(AutoMineCommand.nameAutoMine.get(event.getPlayer().getUniqueId()), firstLocation.toVector(), secondLocation.toVector(), "true", this.average(firstLocation, secondLocation, event.getPlayer().getWorld()), lines, event.getPlayer().getWorld(), typeList, 300);
            if (Main.autoMines.containsKey(AutoMineCommand.nameAutoMine.get(event.getPlayer().getUniqueId()))) {
                event.getPlayer().sendMessage(Hex.color("&a\u0422\u0430\u043a\u0430\u044f \u0448\u0430\u0445\u0442\u0430 \u0443\u0436\u0435 \u0441\u0443\u0449\u0435\u0441\u0442\u0432\u0443\u0435\u0442!"));
                event.getPlayer().playSound(event.getPlayer().getLocation(), Sound.ENTITY_WANDERING_TRADER_NO, 1.0f, 1.0f);
            }
            else {
                Main.autoMines.put(AutoMineCommand.nameAutoMine.get(event.getPlayer().getUniqueId()), autoMine);
                event.getPlayer().sendMessage(Hex.color("&a\u0410\u0432\u0442\u043e-\u0448\u0430\u0445\u0442\u0430 \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u0441\u043e\u0437\u0434\u0430\u043d\u0430!"));
                event.getPlayer().playSound(event.getPlayer().getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 2.0f, 1.0f);
                CreateAutoMine.addAutoMine(AutoMineCommand.nameAutoMine.get(event.getPlayer().getUniqueId()), autoMine, Main.getAutoMines());
            }
            ClickBlock.playerCreate.remove(event.getPlayer().getUniqueId());
            AutoMineCommand.nameAutoMine.remove(event.getPlayer().getUniqueId());
        }
    }
    
    public Location average(final Location v1, final Location v2, final World world) {
        final double centerY = Math.max(v1.getY(), v2.getY()) + 3.0;
        return new Location(world, v1.getX(), centerY, v1.getZ());
    }
    
    private static List<Pair<Float, String>> mapToList(final Map<Float, String> map) {
        final List<Pair<Float, String>> list = new ArrayList<Pair<Float, String>>();
        for (final Map.Entry<Float, String> entry : map.entrySet()) {
            final Float key = entry.getKey();
            final String value = entry.getValue();
            list.add(Pair.of(key, value));
        }
        return list;
    }
    
    static {
        ClickBlock.playerCreate = new HashMap<UUID, Map<String, Location>>();
    }
}
