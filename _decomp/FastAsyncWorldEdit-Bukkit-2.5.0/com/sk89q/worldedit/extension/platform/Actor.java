// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.platform;

import com.sk89q.worldedit.EditSession;
import java.util.Iterator;
import com.sk89q.worldedit.session.request.Request;
import com.fastasyncworldedit.core.configuration.Settings;
import com.fastasyncworldedit.core.limit.FaweLimit;
import com.fastasyncworldedit.core.Fawe;
import com.fastasyncworldedit.core.util.task.InterruptableCondition;
import java.util.Locale;
import com.sk89q.worldedit.internal.cui.CUIEvent;
import java.io.File;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.entity.MapMetadatable;
import com.sk89q.worldedit.util.auth.Subject;
import com.sk89q.worldedit.session.SessionOwner;
import com.sk89q.worldedit.util.Identifiable;

public interface Actor extends Identifiable, SessionOwner, Subject, MapMetadatable
{
    String getName();
    
    default String getDisplayName() {
        return this.getName();
    }
    
    @Deprecated
    void printRaw(final String msg);
    
    @Deprecated
    void printDebug(final String msg);
    
    @Deprecated
    void print(final String msg);
    
    @Deprecated
    void printError(final String msg);
    
    default void printError(final Component component) {
        this.print(component.color(TextColor.RED));
    }
    
    default void printInfo(final Component component) {
        this.print(component.color(TextColor.LIGHT_PURPLE));
    }
    
    default void printDebug(final Component component) {
        this.print(component.color(TextColor.GRAY));
    }
    
    void print(final Component component);
    
    boolean canDestroyBedrock();
    
    boolean isPlayer();
    
    File openFileOpenDialog(final String[] extensions);
    
    File openFileSaveDialog(final String[] extensions);
    
    void dispatchCUIEvent(final CUIEvent event);
    
    Locale getLocale();
    
    default void sendAnnouncements() {
    }
    
    boolean runAction(final Runnable ifFree, final boolean checkFree, final boolean async);
    
    default boolean decline() {
        final InterruptableCondition confirm = this.deleteMeta("cmdConfirm");
        if (confirm != null) {
            confirm.interrupt();
            return true;
        }
        return false;
    }
    
    default boolean confirm() {
        final InterruptableCondition confirm = this.deleteMeta("cmdConfirm");
        if (confirm == null) {
            return false;
        }
        confirm.signal();
        return true;
    }
    
    default void queueAction(final Runnable run) {
        this.runAction(run, false, true);
    }
    
    default boolean checkAction() {
        final long time = this.getMeta("faweActionTick", Long.MIN_VALUE);
        final long tick = Fawe.instance().getTimer().getTick();
        this.setMeta("faweActionTick", tick);
        return tick > time;
    }
    
    default FaweLimit getLimit() {
        return Settings.settings().getLimit(this);
    }
    
    default boolean runAsyncIfFree(final Runnable r) {
        return this.runAction(r, true, true);
    }
    
    default boolean runIfFree(final Runnable r) {
        return this.runAction(r, true, false);
    }
    
    default int cancel(final boolean close) {
        int cancelled = this.decline() ? 1 : 0;
        for (final Request request : Request.getAll()) {
            final EditSession editSession = request.getEditSession();
            if (editSession != null) {
                final Actor actor = editSession.getActor();
                if (!this.equals(actor)) {
                    continue;
                }
                editSession.cancel();
                ++cancelled;
            }
        }
        return cancelled;
    }
}
