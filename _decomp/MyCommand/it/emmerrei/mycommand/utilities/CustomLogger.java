// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.utilities;

import java.io.IOException;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.FileWriter;
import it.emmerrei.mycommand.Main;

public class CustomLogger
{
    public static void writeLog(final String info, final String filename) {
        final String FILENAME = Main.instance.getDataFolder() + "/logs/" + filename;
        BufferedWriter bw = null;
        FileWriter fw = null;
        try {
            fw = new FileWriter(FILENAME, true);
            bw = new BufferedWriter(fw);
            final String data_and_time = "[" + Scheduler.DateTime(Scheduler.DATE_FORMAT) + " - " + Scheduler.GetTime() + "] ";
            bw.write(String.valueOf(data_and_time) + info);
            bw.write("\n");
        }
        catch (final IOException e) {
            e.printStackTrace();
            try {
                if (bw != null) {
                    bw.close();
                }
                if (fw != null) {
                    fw.close();
                }
            }
            catch (final IOException ex) {
                ex.printStackTrace();
            }
            return;
        }
        finally {
            try {
                if (bw != null) {
                    bw.close();
                }
                if (fw != null) {
                    fw.close();
                }
            }
            catch (final IOException ex) {
                ex.printStackTrace();
            }
        }
        try {
            if (bw != null) {
                bw.close();
            }
            if (fw != null) {
                fw.close();
            }
        }
        catch (final IOException ex) {
            ex.printStackTrace();
        }
    }
}
