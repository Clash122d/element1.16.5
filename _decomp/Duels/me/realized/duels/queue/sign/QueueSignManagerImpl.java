// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.queue.sign;

import org.bukkit.event.EventPriority;
import org.bukkit.command.CommandSender;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.block.Block;
import org.bukkit.event.player.PlayerInteractEvent;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import java.util.Collection;
import me.realized.duels.api.event.queue.sign.QueueSignRemoveEvent;
import org.bukkit.event.Event;
import me.realized.duels.api.queue.sign.QueueSign;
import me.realized.duels.api.event.queue.sign.QueueSignCreateEvent;
import me.realized.duels.queue.Queue;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.bukkit.block.Sign;
import java.io.Writer;
import java.util.Iterator;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.io.IOException;
import java.io.Reader;
import me.realized.duels.util.Log;
import me.realized.duels.data.QueueSignData;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.type.TypeReference;
import me.realized.duels.util.json.JsonUtil;
import java.util.List;
import java.io.InputStream;
import java.io.InputStreamReader;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Charsets;
import java.io.FileInputStream;
import me.realized.duels.util.io.FileUtil;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import java.util.HashMap;
import org.bukkit.Location;
import java.util.Map;
import java.io.File;
import me.realized.duels.queue.QueueManager;
import me.realized.duels.config.Lang;
import me.realized.duels.DuelsPlugin;
import org.bukkit.event.Listener;
import me.realized.duels.api.queue.sign.QueueSignManager;
import me.realized.duels.util.Loadable;

public class QueueSignManagerImpl implements Loadable, QueueSignManager, Listener
{
    private static final String FILE_NAME = "signs.json";
    private static final String SIGNS_LOADED = "Loaded %s queue sign(s).";
    private final DuelsPlugin plugin;
    private final Lang lang;
    private final QueueManager queueManager;
    private final File file;
    private final Map<Location, QueueSignImpl> signs;
    private int updateTask;
    
    public QueueSignManagerImpl(final DuelsPlugin plugin) {
        this.signs = new HashMap<Location, QueueSignImpl>();
        this.plugin = plugin;
        this.lang = plugin.getLang();
        this.queueManager = plugin.getQueueManager();
        this.file = new File(plugin.getDataFolder(), "signs.json");
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)plugin);
    }
    
    @Override
    public void handleLoad() throws IOException {
        if (FileUtil.checkNonEmpty(this.file, true)) {
            try (final Reader reader = new InputStreamReader(new FileInputStream(this.file), Charsets.UTF_8)) {
                final List<QueueSignData> data = (List<QueueSignData>)JsonUtil.getObjectMapper().readValue(reader, (TypeReference)new TypeReference<List<QueueSignData>>() {});
                if (data != null) {
                    data.forEach(queueSignData -> {
                        final QueueSignImpl queueSign = queueSignData.toQueueSign(this.plugin);
                        if (queueSign != null) {
                            this.signs.put(queueSign.getLocation(), queueSign);
                        }
                        return;
                    });
                }
            }
        }
        Log.info(this, String.format("Loaded %s queue sign(s).", this.signs.size()));
        this.updateTask = this.plugin.doSyncRepeat(() -> this.signs.entrySet().removeIf(entry -> {
            entry.getValue().update();
            return entry.getValue().getQueue().isRemoved();
        }), 20L, 20L).getTaskId();
    }
    
    @Override
    public void handleUnload() {
        this.plugin.cancelTask(this.updateTask);
        this.signs.clear();
    }
    
    private void saveQueueSigns() {
        final List<QueueSignData> data = new ArrayList<QueueSignData>();
        for (final QueueSignImpl sign : this.signs.values()) {
            if (sign.getQueue().isRemoved()) {
                continue;
            }
            data.add(new QueueSignData(sign));
        }
        try (final Writer writer = new OutputStreamWriter(new FileOutputStream(this.file), Charsets.UTF_8)) {
            JsonUtil.getObjectWriter().writeValue(writer, (Object)data);
            writer.flush();
        }
        catch (final IOException ex) {
            Log.error(this, ex.getMessage(), ex);
        }
    }
    
    @Nullable
    @Override
    public QueueSignImpl get(@NotNull final Sign sign) {
        Objects.requireNonNull(sign, "sign");
        return this.get(sign.getLocation());
    }
    
    public QueueSignImpl get(final Location location) {
        return this.signs.get(location);
    }
    
    public boolean create(final Player creator, final Location location, final Queue queue) {
        if (this.get(location) != null) {
            return false;
        }
        final String kitName = (queue.getKit() != null) ? queue.getKit().getName() : this.lang.getMessage("GENERAL.none");
        final QueueSignImpl created;
        this.signs.put(location, created = new QueueSignImpl(location, this.lang.getMessage("SIGN.format", "kit", kitName, "bet_amount", queue.getBet()), queue));
        this.signs.values().stream().filter(sign -> sign.equals(created)).forEach(QueueSignImpl::update);
        this.saveQueueSigns();
        final QueueSignCreateEvent event = new QueueSignCreateEvent(creator, created);
        Bukkit.getPluginManager().callEvent((Event)event);
        return true;
    }
    
    public QueueSignImpl remove(final Player source, final Location location) {
        final QueueSignImpl queueSign = this.signs.remove(location);
        if (queueSign == null) {
            return null;
        }
        queueSign.setRemoved(true);
        this.saveQueueSigns();
        final QueueSignRemoveEvent event = new QueueSignRemoveEvent(source, queueSign);
        Bukkit.getPluginManager().callEvent((Event)event);
        return queueSign;
    }
    
    public Collection<QueueSignImpl> getSigns() {
        return this.signs.values();
    }
    
    @NotNull
    @Override
    public List<QueueSign> getQueueSigns() {
        return Lists.newArrayList((Iterable)this.getSigns());
    }
    
    @EventHandler
    public void on(final PlayerInteractEvent event) {
        final Block block;
        if (!event.hasBlock() || !((block = event.getClickedBlock()).getState() instanceof Sign)) {
            return;
        }
        final Player player = event.getPlayer();
        final QueueSignImpl sign = this.get(block.getLocation());
        if (sign == null || !this.queueManager.queue(player, sign.getQueue())) {
            return;
        }
        this.signs.values().stream().filter(queueSign -> queueSign.equals(sign)).forEach(QueueSignImpl::update);
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void on(final BlockBreakEvent event) {
        final Block block = event.getBlock();
        if (!(block.getState() instanceof Sign) || this.get(block.getLocation()) == null) {
            return;
        }
        final Player player = event.getPlayer();
        if (!player.hasPermission("duels.admin")) {
            this.lang.sendMessage((CommandSender)player, "ERROR.no-permission", "permission", "duels.admin");
            return;
        }
        this.lang.sendMessage((CommandSender)player, "ERROR.sign.cancel-break", new Object[0]);
        event.setCancelled(true);
    }
}
