// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.messageannouncer;

import java.util.Set;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Map;
import java.util.List;

public class Announcements
{
    private static List<String> intervalAnnouncements;
    private static Map<String, List<String>> loaded;
    
    static {
        Announcements.intervalAnnouncements = new ArrayList<String>();
        Announcements.loaded = new HashMap<String, List<String>>();
    }
    
    protected static List<String> getIntervalAnnouncements() {
        return Announcements.intervalAnnouncements;
    }
    
    protected static void setIntervalAnnouncements(final List<String> intervalAnnouncements) {
        Announcements.intervalAnnouncements = intervalAnnouncements;
    }
    
    protected static void unload() {
        Announcements.loaded = null;
        Announcements.intervalAnnouncements = null;
    }
    
    protected static boolean addAnnouncement(final String id, final List<String> message) {
        if (Announcements.loaded == null) {
            Announcements.loaded = new HashMap<String, List<String>>();
        }
        if (id == null || message == null) {
            return false;
        }
        Announcements.loaded.put(id, message);
        return true;
    }
    
    protected static boolean removeAnnouncement(final String id) {
        return id != null && Announcements.loaded != null && Announcements.loaded.remove(id) != null;
    }
    
    public static Set<String> getAllAnnouncementIds() {
        return (Announcements.loaded != null) ? Announcements.loaded.keySet() : null;
    }
    
    protected static List<String> getAnnouncement(final String id) {
        if (Announcements.loaded == null || Announcements.loaded.isEmpty()) {
            return null;
        }
        if (!Announcements.loaded.containsKey(id)) {
            return null;
        }
        return Announcements.loaded.get(id);
    }
    
    public static int getSize() {
        return (Announcements.loaded != null) ? Announcements.loaded.size() : 0;
    }
}
