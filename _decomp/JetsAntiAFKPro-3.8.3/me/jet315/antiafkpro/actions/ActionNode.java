// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.actions;

import me.jet315.antiafkpro.manager.AFKPlayer;
import java.util.Iterator;
import java.util.ArrayList;

public class ActionNode
{
    private int secondsToExecute;
    private boolean repeatAble;
    private ArrayList<Action> actionsToExecute;
    private ArrayList<Action> checksToExecute;
    
    public ActionNode(final int secondsToExecute, final ArrayList<Action> list, final boolean repeatAble) {
        this.repeatAble = false;
        this.actionsToExecute = new ArrayList<Action>();
        this.checksToExecute = new ArrayList<Action>();
        this.secondsToExecute = secondsToExecute;
        for (final Action action : list) {
            if (action.getActionType() == ActionType.PERMISSION || action.getActionType() == ActionType.BYPASSPERMISSION || action.getActionType() == ActionType.SLOTCOUNTGREATERTHAN || action.getActionType() == ActionType.INWORLD || action.getActionType() == ActionType.SLOTCOUNTERLESSTHAN || action.getActionType() == ActionType.PLAYTIMEGREATERTHAN || action.getActionType() == ActionType.PLAYTIMELESSTHAN || action.getActionType() == ActionType.REGION) {
                this.checksToExecute.add(action);
            }
            this.actionsToExecute.add(action);
        }
        this.repeatAble = repeatAble;
    }
    
    public int getSecondsToExecute() {
        return this.secondsToExecute;
    }
    
    public boolean execute(final AFKPlayer afkPlayer) {
        if (afkPlayer != null && this.playerPassChecks(afkPlayer)) {
            final Iterator<Action> iterator = this.actionsToExecute.iterator();
            while (iterator.hasNext()) {
                iterator.next().execute(afkPlayer);
            }
            return true;
        }
        return false;
    }
    
    private boolean playerPassChecks(final AFKPlayer afkPlayer) {
        final Iterator<Action> iterator = this.checksToExecute.iterator();
        while (iterator.hasNext()) {
            if (!iterator.next().execute(afkPlayer)) {
                return false;
            }
        }
        return true;
    }
    
    public ArrayList<Action> getActionsToExecute() {
        return this.actionsToExecute;
    }
    
    public ArrayList<Action> getChecksToExecute() {
        return this.checksToExecute;
    }
    
    public boolean isRepeatAble() {
        return this.repeatAble;
    }
}
