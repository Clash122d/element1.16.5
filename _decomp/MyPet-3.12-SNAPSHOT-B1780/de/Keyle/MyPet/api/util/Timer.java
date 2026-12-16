// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util;

import java.util.ArrayList;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.entity.MyPet;
import org.bukkit.plugin.Plugin;
import de.Keyle.MyPet.MyPetApi;
import java.util.Iterator;
import org.bukkit.Bukkit;
import java.util.List;

public class Timer
{
    private static List<Integer> timerIDs;
    private static final List<Scheduler> tasksToSchedule;
    
    private Timer() {
    }
    
    public static void stopTimer() {
        if (Timer.timerIDs.size() > 0) {
            for (final int timerID : Timer.timerIDs) {
                Bukkit.getScheduler().cancelTask(timerID);
            }
            Timer.timerIDs.clear();
        }
    }
    
    public static void startTimer() {
        stopTimer();
        Timer.timerIDs.add(Bukkit.getScheduler().scheduleSyncRepeatingTask((Plugin)MyPetApi.getPlugin(), () -> {
            MyPetApi.getMyPetManager().getAllActiveMyPets();
            final MyPet[] array;
            int i = 0;
            for (int length = array.length; i < length; ++i) {
                final MyPet myPet = array[i];
                myPet.schedule();
            }
            return;
        }, 0L, 20L));
        Timer.timerIDs.add(Bukkit.getScheduler().scheduleSyncRepeatingTask((Plugin)MyPetApi.getPlugin(), () -> {
            Timer.tasksToSchedule.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Scheduler task = iterator.next();
                task.schedule();
            }
            return;
        }, 5L, 20L));
        Timer.timerIDs.add(Bukkit.getScheduler().scheduleSyncRepeatingTask((Plugin)MyPetApi.getPlugin(), () -> {
            MyPetApi.getPlayerManager().getMyPetPlayers();
            final MyPetPlayer[] array2;
            int j = 0;
            for (int length2 = array2.length; j < length2; ++j) {
                final MyPetPlayer player = array2[j];
                player.schedule();
            }
        }, 10L, 20L));
    }
    
    public static void reset() {
        Timer.tasksToSchedule.clear();
        stopTimer();
    }
    
    public static void addTask(final Scheduler task) {
        Timer.tasksToSchedule.add(task);
    }
    
    public static void removeTask(final Scheduler task) {
        Timer.tasksToSchedule.remove(task);
    }
    
    static {
        Timer.timerIDs = new ArrayList<Integer>();
        tasksToSchedule = new ArrayList<Scheduler>();
    }
}
