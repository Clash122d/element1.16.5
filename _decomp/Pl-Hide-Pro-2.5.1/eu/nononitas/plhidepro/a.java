// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro;

import java.time.format.DateTimeFormatter;
import java.time.LocalTime;
import java.io.IOException;
import java.io.Writer;
import java.io.FileWriter;
import java.io.File;
import java.io.BufferedWriter;

public class a
{
    private static a a;
    private final String b;
    private BufferedWriter c;
    private boolean d;
    
    private a(final String b, final boolean d) {
        this.d = d;
        this.b = b;
        if (d) {
            this.d();
        }
    }
    
    public static a a(final String s, final boolean b) {
        return eu.nononitas.plhidepro.a.a = new a(s, b);
    }
    
    public static a a() {
        return eu.nononitas.plhidepro.a.a;
    }
    
    private void d() {
        try {
            final File file = new File(this.b + "/debug.log");
            if (file.exists()) {
                if (this.a(1) > 5) {
                    file.delete();
                    final File[] listFiles = new File(this.b).listFiles((p0, s) -> {
                        if (s.startsWith("debug-") && s.endsWith(".log")) {
                            final int index = s.indexOf("-") + 1;
                            try {
                                if (Integer.parseInt(String.valueOf(s.charAt(index))) <= 5) {
                                    return true;
                                }
                            }
                            catch (final NumberFormatException ex2) {
                                return false;
                            }
                        }
                        return false;
                    });
                    for (int length = listFiles.length, i = 0; i < length; ++i) {
                        listFiles[i].delete();
                    }
                }
                else {
                    file.renameTo(new File(this.b + "/debug-" + this.a(1) + ".log"));
                }
            }
            this.c = new BufferedWriter(new FileWriter(this.b + "/debug.log"));
        }
        catch (final IOException ex) {
            ex.printStackTrace();
        }
    }
    
    private int a(int a) {
        File file;
        if (a > 0) {
            file = new File(this.b + "/debug-" + a + ".log");
        }
        else {
            file = new File(this.b + "/debug.log");
        }
        if (file.exists()) {
            a = this.a(a + 1);
        }
        return a;
    }
    
    public void a(final String s) {
        if (!this.d) {
            return;
        }
        new Thread(() -> {
            LocalTime.now();
            DateTimeFormatter.ofPattern("HH:mm:ss");
            this.b(String.format(format, localTime.format(formatter), s2));
        }).start();
    }
    
    private synchronized void b(final String str) {
        try {
            this.c.write(str);
            this.c.newLine();
            this.c.flush();
        }
        catch (final IOException ex) {
            ex.printStackTrace();
        }
    }
    
    public void b() {
        try {
            if (this.d) {
                this.c.close();
            }
        }
        catch (final IOException ex) {
            ex.printStackTrace();
        }
    }
    
    public boolean c() {
        return this.d;
    }
    
    public void a(final boolean d) {
        if (!d && this.d) {
            this.b();
        }
        else if (d && !this.d) {
            this.d();
        }
        this.d = d;
    }
}
