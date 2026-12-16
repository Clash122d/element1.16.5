// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.manager;

import java.util.Iterator;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import me.jet315.antiafkpro.JetsAntiAFKPro;
import me.jet315.antiafkpro.actions.ActionNode;
import java.util.ArrayList;

public class ActionController
{
    private ArrayList<ActionNode> actionAFKNodes;
    private ArrayList<ActionNode> actionPlayTimeNodes;
    private ArrayList<ActionNode> returnFromAFKNodes;
    
    public ActionController() {
        this.actionAFKNodes = new ArrayList<ActionNode>();
        this.actionPlayTimeNodes = new ArrayList<ActionNode>();
        this.returnFromAFKNodes = new ArrayList<ActionNode>();
    }
    
    public void addActionAFKNode(final ActionNode e) {
        this.actionAFKNodes.add(e);
    }
    
    public void addActionPlaytimeNode(final ActionNode e) {
        this.actionPlayTimeNodes.add(e);
    }
    
    public void addActionReturnFromAFK(final ActionNode e) {
        this.returnFromAFKNodes.add(e);
    }
    
    public ArrayList<ActionNode> getActionAFKNodes() {
        return this.actionAFKNodes;
    }
    
    public void enable() {
    }
    
    public void disable() {
        this.actionAFKNodes.clear();
        this.actionPlayTimeNodes.clear();
        this.returnFromAFKNodes.clear();
    }
    
    public void checkPlayerAgainstAFKNodes(final AFKPlayer afkPlayer) {
        for (final ActionNode actionNode : this.actionAFKNodes) {
            if (afkPlayer.getSecondsAFK() == actionNode.getSecondsToExecute() || actionNode.isRepeatAble()) {
                if (actionNode.isRepeatAble() && afkPlayer.getSecondsAFK() % actionNode.getSecondsToExecute() != 0) {
                    continue;
                }
                if (JetsAntiAFKPro.getInstance().getProperties().getAfkExemptWorlds().contains(afkPlayer.getPlayer().getWorld().getName())) {
                    continue;
                }
                Bukkit.getScheduler().runTask((Plugin)JetsAntiAFKPro.getInstance(), (Runnable)new Runnable() {
                    @Override
                    public void run() {
                        actionNode.execute(afkPlayer);
                    }
                });
            }
        }
    }
    
    public void checkPlayerAgainstTimeNodes(final AFKPlayer afkPlayer) {
        for (final ActionNode actionNode : this.actionPlayTimeNodes) {
            if (afkPlayer.getSecondsPlayed() == actionNode.getSecondsToExecute() || actionNode.isRepeatAble()) {
                if (actionNode.isRepeatAble() && afkPlayer.getSecondsPlayed() % actionNode.getSecondsToExecute() != 0) {
                    continue;
                }
                Bukkit.getScheduler().runTask((Plugin)JetsAntiAFKPro.getInstance(), (Runnable)new Runnable() {
                    @Override
                    public void run() {
                        actionNode.execute(afkPlayer);
                    }
                });
            }
        }
    }
    
    public void checkPlayerAgainstReturnAFKActionNodes(final AFKPlayer afkPlayer) {
        for (final ActionNode e : this.returnFromAFKNodes) {
            if (afkPlayer.getSecondsAFK() == e.getSecondsToExecute()) {
                afkPlayer.getActionNodesToExecuteWhenReturnFromAFK().add(e);
            }
        }
    }
    
    public ArrayList<ActionNode> getReturnFromAFKNodes() {
        return this.returnFromAFKNodes;
    }
}
