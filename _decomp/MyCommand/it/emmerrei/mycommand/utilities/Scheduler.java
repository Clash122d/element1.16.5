// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.utilities;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import org.bukkit.Bukkit;
import java.util.Iterator;
import java.util.List;
import it.emmerrei.mycommand.listener.ConsoleListener;
import java.util.ArrayList;
import org.bukkit.plugin.Plugin;
import it.emmerrei.mycommand.Main;
import java.util.logging.Logger;

public class Scheduler
{
    static Logger log;
    private static Integer scheduler_id;
    public static String DATE_FORMAT;
    public static int FIRST_CHECK_AFTER_SEC;
    public static int LAUNCH_CHECK_ON_EVERY_N_MIN;
    public static boolean ENABLED;
    public static boolean first_run;
    
    static {
        Scheduler.log = Logger.getLogger("Minecraft");
        Scheduler.scheduler_id = null;
        Scheduler.FIRST_CHECK_AFTER_SEC = 1;
        Scheduler.LAUNCH_CHECK_ON_EVERY_N_MIN = 60;
        Scheduler.ENABLED = false;
        Scheduler.first_run = false;
    }
    
    public static void StartScheduler(final boolean server_start) {
        if (server_start) {
            Scheduler.log.info("| The scheduler is now running. First execution in " + Scheduler.FIRST_CHECK_AFTER_SEC + " sec");
        }
        else {
            Scheduler.log.info("[Mycmd] The scheduler is now running");
        }
        Main.instance.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)Main.instance, (Runnable)new Runnable() {
            @Override
            public void run() {
                try {
                    Scheduler.SchedulerCommand();
                    Scheduler.log.info("[MyCmd Scheduler] Next execution in " + Scheduler.LAUNCH_CHECK_ON_EVERY_N_MIN + " min.");
                }
                catch (final Exception ex) {}
            }
        }, Scheduler.FIRST_CHECK_AFTER_SEC * 20L);
        MainScheduler();
    }
    
    public static void MainScheduler() {
        Scheduler.scheduler_id = Main.instance.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)Main.instance, (Runnable)new Runnable() {
            @Override
            public void run() {
                try {
                    Scheduler.SchedulerCommand();
                    Scheduler.MainScheduler();
                }
                catch (final Exception ex) {}
            }
        }, Scheduler.LAUNCH_CHECK_ON_EVERY_N_MIN * 60 * 20L);
    }
    
    public static void SchedulerCommand() {
        final String DatadiOggi = DateTime(Scheduler.DATE_FORMAT);
        if (!Main.instance.scheduler.isSet("scheduler")) {
            Scheduler.log.info("Database not initialized");
            return;
        }
        final String[] schedulerlist = Main.instance.scheduler.getConfigurationSection("scheduler").getKeys(false).toArray(new String[0]);
        String[] array;
        for (int length = (array = schedulerlist).length, i = 0; i < length; ++i) {
            final String list = array[i];
            final String data = Main.instance.scheduler.getString("scheduler." + list + ".date");
            if (data.equalsIgnoreCase(DatadiOggi) || data.equalsIgnoreCase("always") || (data.equalsIgnoreCase("start") && !Scheduler.first_run)) {
                boolean run = true;
                List<String> orari = new ArrayList<String>();
                if (Main.instance.scheduler.isSet("scheduler." + list + ".times")) {
                    orari = Main.instance.scheduler.getStringList("scheduler." + list + ".times");
                }
                if (!orari.isEmpty()) {
                    run = false;
                    final String time = GetTime();
                    for (final String times : orari) {
                        if (times.split(":").length > 0) {
                            if (times.split(":")[0].equalsIgnoreCase(time.split(":")[0]) && times.split(":")[1].equalsIgnoreCase(time.split(":")[1])) {
                                run = true;
                                break;
                            }
                            continue;
                        }
                        else {
                            if (times.split(":")[0].equalsIgnoreCase(time.split(":")[0])) {
                                run = true;
                                break;
                            }
                            continue;
                        }
                    }
                }
                if (run) {
                    Scheduler.log.info("[MyCmd Scheduler] Running " + list + " Date : " + data);
                    final List<String> comandi = Main.instance.scheduler.getStringList("scheduler." + list + ".commands");
                    for (String comandodaavviare : comandi) {
                        if (comandodaavviare.contains("/")) {
                            comandodaavviare = comandodaavviare.replaceFirst("/", "");
                        }
                        comandodaavviare = ConsoleListener.ReplaceVariablesForConsole(comandodaavviare, "", 0, ReplaceVariables.ReplaceExceptions.NORMAL_MODE);
                        Main.instance.RunCommandsAsConsoleSender(comandodaavviare);
                    }
                }
            }
        }
        Scheduler.first_run = true;
    }
    
    public void cancel() {
        if (Scheduler.scheduler_id != null) {
            Bukkit.getServer().getScheduler().cancelTask((int)Scheduler.scheduler_id);
            Scheduler.scheduler_id = null;
        }
    }
    
    public static String DateTime(final String dateFormat) {
        final Calendar cal = Calendar.getInstance();
        final SimpleDateFormat data = new SimpleDateFormat(dateFormat);
        return data.format(cal.getTime());
    }
    
    public static String GetTime() {
        final Calendar cal = Calendar.getInstance();
        final int hours = cal.get(11);
        final int minutes = cal.get(12);
        final int seconds = cal.get(13);
        final String time = String.valueOf(setupInt(hours)) + ":" + setupInt(minutes) + ":" + setupInt(seconds);
        return time;
    }
    
    public static String setupInt(final int i) {
        String s = String.valueOf(i);
        if (i < 10) {
            s = "0" + i;
        }
        return s;
    }
}
