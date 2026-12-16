// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.signmenu;

import org.bukkit.ChatColor;
import com.comphenix.protocol.events.PacketContainer;
import java.lang.reflect.InvocationTargetException;
import com.comphenix.protocol.wrappers.BlockPosition;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import org.bukkit.Material;
import java.util.Objects;
import org.bukkit.Location;
import java.util.function.BiPredicate;
import com.comphenix.protocol.events.PacketListener;
import org.bukkit.Bukkit;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolLibrary;
import java.util.List;
import java.util.HashMap;
import org.bukkit.entity.Player;
import java.util.Map;
import org.bukkit.plugin.Plugin;

public final class SignMenuFactory
{
    private final Plugin plugin;
    private final Map<Player, Menu> inputs;
    
    public SignMenuFactory(final Plugin plugin) {
        this.plugin = plugin;
        this.inputs = new HashMap<Player, Menu>();
        this.listen();
    }
    
    public Menu newMenu(final List<String> text) {
        return new Menu(text);
    }
    
    private void listen() {
        ProtocolLibrary.getProtocolManager().addPacketListener((PacketListener)new PacketAdapter(this.plugin, new PacketType[] { PacketType.Play.Client.UPDATE_SIGN }) {
            public void onPacketReceiving(final PacketEvent event) {
                final Player player = event.getPlayer();
                final Menu menu = SignMenuFactory.this.inputs.remove(player);
                if (menu == null) {
                    return;
                }
                event.setCancelled(true);
                final boolean success = menu.response.test(player, event.getPacket().getStringArrays().read(0));
                if (!success && menu.reopenIfFail && !menu.forceClose) {
                    Bukkit.getScheduler().runTaskLater(this.plugin, () -> menu2.open(player2), 2L);
                }
                Bukkit.getScheduler().runTaskLater(this.plugin, () -> {
                    if (player3.isOnline()) {
                        player3.sendBlockChange(menu3.location, menu3.location.getBlock().getBlockData());
                    }
                }, 2L);
            }
        });
    }
    
    public final class Menu
    {
        private final List<String> text;
        private BiPredicate<Player, String[]> response;
        private boolean reopenIfFail;
        private Location location;
        private boolean forceClose;
        
        Menu(final List<String> text) {
            this.text = text;
        }
        
        public Menu reopenIfFail(final boolean value) {
            this.reopenIfFail = value;
            return this;
        }
        
        public Menu response(final BiPredicate<Player, String[]> response) {
            this.response = response;
            return this;
        }
        
        public void open(final Player player) {
            Objects.requireNonNull(player, "player");
            if (!player.isOnline()) {
                return;
            }
            (this.location = player.getLocation()).setY((double)(this.location.getBlockY() - 4));
            player.sendBlockChange(this.location, Material.OAK_SIGN.createBlockData());
            player.sendSignChange(this.location, (String[])this.text.stream().map((Function<? super Object, ?>)this::color).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()).toArray(new String[4]));
            final PacketContainer openSign = ProtocolLibrary.getProtocolManager().createPacket(PacketType.Play.Server.OPEN_SIGN_EDITOR);
            final BlockPosition position = new BlockPosition(this.location.getBlockX(), this.location.getBlockY(), this.location.getBlockZ());
            openSign.getBlockPositionModifier().write(0, (Object)position);
            try {
                ProtocolLibrary.getProtocolManager().sendServerPacket(player, openSign);
            }
            catch (final InvocationTargetException exception) {
                exception.printStackTrace();
            }
            SignMenuFactory.this.inputs.put(player, this);
        }
        
        public void close(final Player player, final boolean force) {
            this.forceClose = force;
            if (player.isOnline()) {
                player.closeInventory();
            }
        }
        
        public void close(final Player player) {
            this.close(player, false);
        }
        
        private String color(final String input) {
            return ChatColor.translateAlternateColorCodes('&', input);
        }
    }
}
