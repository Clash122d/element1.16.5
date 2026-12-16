// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import java.util.Arrays;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import java.util.Iterator;
import org.bukkit.entity.Player;
import java.lang.reflect.InvocationTargetException;
import java.util.logging.Level;
import org.bukkit.event.server.ServerListPingEvent;
import net.ess3.nms.refl.ReflUtil;
import java.lang.reflect.Method;
import net.ess3.api.IEssentials;
import java.util.List;
import org.bukkit.event.Listener;

public class EssentialsServerListener implements Listener
{
    private static final List<String> ignoredSLPECallers;
    private final transient IEssentials ess;
    private final boolean isPaperSample;
    private boolean unsupportedLogged;
    private boolean npeWarned;
    private Method setSampleText;
    private Method getSampleText;
    
    public EssentialsServerListener(final IEssentials ess) {
        this.unsupportedLogged = false;
        this.npeWarned = false;
        this.ess = ess;
        if (ReflUtil.getClassCached("com.destroystokyo.paper.event.server.PaperServerListPingEvent") == null) {
            this.setSampleText = ReflUtil.getMethodCached(ServerListPingEvent.class, "setSampleText", List.class);
            this.getSampleText = ReflUtil.getMethodCached(ServerListPingEvent.class, "getSampleText");
            if (this.setSampleText != null && this.getSampleText != null) {
                ess.getLogger().info("ServerListPingEvent: Paper 1.12.2 setSampleText API");
                this.isPaperSample = true;
                return;
            }
        }
        ess.getLogger().info("ServerListPingEvent: Spigot iterator API");
        this.isPaperSample = false;
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void onServerListPing(final ServerListPingEvent event) throws Exception {
        if (this.isPaperSample) {
            try {
                final List<String> playerNames = (List<String>)this.getSampleText.invoke(event, (Object[])null);
                final Player player;
                playerNames.removeIf(player -> this.ess.getUser(player).isVanished());
                this.setSampleText.invoke(event, playerNames);
            }
            catch (final IllegalAccessException | InvocationTargetException | ClassCastException e) {
                if (!this.unsupportedLogged && this.shouldWarnSLPECaller(e)) {
                    this.ess.getLogger().log(Level.WARNING, "Unable to hide players from server list ping using Paper 1.12 method!", e);
                    this.unsupportedLogged = true;
                }
            }
            catch (final NullPointerException e2) {
                if (!this.npeWarned && this.shouldWarnSLPECaller(e2)) {
                    this.npeWarned = true;
                    final Exception ex = new Exception("A plugin has fired a ServerListPingEvent without implementing Paper's methods. Point the author to https://git.io/v7Xzl.");
                    ex.setStackTrace(e2.getStackTrace());
                    throw ex;
                }
            }
        }
        else {
            try {
                final Iterator<Player> iterator = event.iterator();
                while (iterator.hasNext()) {
                    final Player player = iterator.next();
                    if (this.ess.getUser(player).isVanished()) {
                        iterator.remove();
                    }
                }
            }
            catch (final UnsupportedOperationException e3) {
                if (!this.unsupportedLogged && this.shouldWarnSLPECaller(e3)) {
                    this.ess.getLogger().log(Level.WARNING, "Could not hide vanished players while handling " + event.getClass().getName(), e3);
                    this.unsupportedLogged = true;
                }
            }
        }
    }
    
    private boolean shouldWarnSLPECaller(final Throwable throwable) {
        final int maxStackDepth = 20;
        int depth = 0;
        for (final StackTraceElement element : throwable.getStackTrace()) {
            if (++depth > 20) {
                break;
            }
            for (final String ignoredString : EssentialsServerListener.ignoredSLPECallers) {
                if (element.toString().contains(ignoredString)) {
                    return false;
                }
            }
        }
        return true;
    }
    
    static {
        ignoredSLPECallers = Arrays.asList(".LegacyPingHandler.channelRead(", "de.dytanic.cloudnet.bridge.BukkitBootstrap", "de.dytanic.cloudnet.ext.bridge.bukkit.BukkitCloudNetBridgePlugin");
    }
}
