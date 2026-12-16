// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.utilities;

import java.awt.Image;
import javax.imageio.ImageIO;
import org.bukkit.map.MapCanvas;
import java.awt.image.BufferedImage;
import org.bukkit.map.MapView;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.MapMeta;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import java.io.IOException;
import java.io.File;
import org.bukkit.command.CommandSender;
import org.bukkit.map.MapRenderer;
import org.bukkit.Bukkit;
import it.emmerrei.mycommand.Main;
import java.util.HashMap;
import java.util.logging.Logger;

public class ImageOnMaps
{
    static Logger log;
    static HashMap<Integer, String> MapId_and_Image_Name;
    
    static {
        ImageOnMaps.log = Logger.getLogger("Minecraft");
        ImageOnMaps.MapId_and_Image_Name = new HashMap<Integer, String>();
    }
    
    public static void onServerStart() {
        if (Main.instance.othersdb.isSet("maps")) {
            final String[] Maps = Main.instance.othersdb.getConfigurationSection("maps").getKeys(false).toArray(new String[0]);
            int count = 0;
            String[] array;
            for (int length = (array = Maps).length, i = 0; i < length; ++i) {
                final String map_id = array[i];
                int id = 0;
                try {
                    id = Integer.valueOf(map_id);
                    ImageOnMaps.MapId_and_Image_Name.put(id, Main.instance.othersdb.getString("maps." + map_id));
                    Bukkit.getMap(id).addRenderer((MapRenderer)new ImageRenderer());
                    ++count;
                }
                catch (final NumberFormatException e) {
                    ImageOnMaps.log.info("| MapId" + map_id + " is not a number!");
                }
            }
            if (count > 0) {
                ImageOnMaps.log.info("| Added a custom rendered image to " + count + " maps.");
            }
        }
    }
    
    public static void SetorUpdateMap(final CommandSender sender, final int ID, final String FileName, final boolean save) {
        final File temp = new File(Main.instance.getDataFolder() + "/images/", String.valueOf(FileName) + ".png");
        if (!temp.exists()) {
            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cCan't find any image file with this name " + FileName + ".png");
            return;
        }
        if (ImageOnMaps.MapId_and_Image_Name.containsKey(ID)) {
            ImageOnMaps.MapId_and_Image_Name.put(ID, FileName);
            Bukkit.getMap(ID).addRenderer((MapRenderer)new ImageRenderer());
            if (save) {
                Main.instance.othersdb.set("maps." + ID, (Object)FileName);
                try {
                    Main.instance.othersdb.save(Main.instance.othersFile);
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§3Changed the image of the map id §b" + ID + " §3to §b" + FileName);
                }
                catch (final IOException e) {
                    e.printStackTrace();
                }
            }
        }
        else {
            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cCan't find any map with " + ID + " as id.");
        }
    }
    
    public static void GetMap(final Player player, final int ID) {
        final int emptySlot = player.getInventory().firstEmpty();
        if (emptySlot == -1) {
            player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cYou need one empty slot in the inventory");
            return;
        }
        final MapView view = Bukkit.getMap(ID);
        final ItemStack map = new ItemStack(Material.FILLED_MAP, 1);
        final MapMeta meta = (MapMeta)map.getItemMeta();
        meta.setMapView(view);
        map.setItemMeta((ItemMeta)meta);
        player.getInventory().setItem(emptySlot, map);
        player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§3Check the inventory for your map.");
    }
    
    public static void CreateNewMap(final Player player, final String ImageName) {
        final int emptySlot = player.getInventory().firstEmpty();
        if (emptySlot == -1) {
            player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cYou need one empty slot in the inventory");
            return;
        }
        final File temp = new File(Main.instance.getDataFolder() + "/images/", String.valueOf(ImageName) + ".png");
        if (!temp.exists()) {
            player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cCan't find any image file with this name " + ImageName + ".png");
            return;
        }
        final MapView view = Main.instance.getServer().createMap(player.getWorld());
        ImageOnMaps.MapId_and_Image_Name.put(view.getId(), ImageName);
        view.setCenterX(0);
        view.setCenterZ(0);
        view.setScale(MapView.Scale.CLOSEST);
        view.addRenderer((MapRenderer)new ImageRenderer());
        final ItemStack map = new ItemStack(Material.FILLED_MAP, 1);
        final MapMeta meta = (MapMeta)map.getItemMeta();
        meta.setMapView(view);
        map.setItemMeta((ItemMeta)meta);
        player.getInventory().setItem(emptySlot, map);
        Main.instance.othersdb.set("maps." + view.getId(), (Object)ImageName);
        try {
            Main.instance.othersdb.save(Main.instance.othersFile);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§3Image ID §b" + view.getId() + " §3saved in the config.");
        player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§3Check the inventory for your map.");
    }
    
    public static class ImageRenderer extends MapRenderer
    {
        BufferedImage image;
        
        public void render(final MapView view, final MapCanvas canvas, final Player player) {
            try {
                if (this.image != null) {
                    return;
                }
                canvas.drawImage(0, 0, (Image)(this.image = ImageIO.read(new File(Main.instance.getDataFolder() + "/images/", String.valueOf(ImageOnMaps.MapId_and_Image_Name.get(view.getId())) + ".png"))));
            }
            catch (final Exception e) {
                player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cCan't find a valid image file with this name " + ImageOnMaps.MapId_and_Image_Name.get(view.getId()));
                e.printStackTrace();
            }
        }
    }
}
