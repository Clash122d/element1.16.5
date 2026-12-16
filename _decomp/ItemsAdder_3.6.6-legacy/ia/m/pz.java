// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.apache.commons.io.FileUtils;
import java.io.FileInputStream;
import java.util.zip.ZipException;
import java.util.zip.ZipEntry;
import java.util.Iterator;
import java.nio.file.Path;
import java.util.Map;
import java.io.OutputStream;
import java.util.zip.ZipOutputStream;
import java.io.FileOutputStream;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.Files;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import lonelibs.com.alibaba.fastjson2.JSONObject;
import java.io.ByteArrayInputStream;
import org.apache.commons.io.FilenameUtils;
import org.bukkit.ChatColor;
import java.util.ArrayList;
import java.io.InputStream;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

public class pZ
{
    protected final String Qc;
    final boolean Qd;
    final boolean Qe;
    public Set<String> Qf;
    public List<String> Qg;
    public HashMap<File, String> Qh;
    public HashMap<String, String> Qi;
    public HashMap<String, InputStream> Qj;
    
    public pZ(final String qc, final Set<String> qf, final boolean qd, final boolean qe) {
        qf.add("iaentitymodel");
        qf.add("bbmodel");
        qf.add("metadata");
        qf.add("uuid");
        qf.add("vscode");
        qf.add("yml");
        qf.add("zip");
        qf.add("player_animations");
        qf.add("player_advanced_animations");
        this.Qf = qf;
        this.Qc = qc;
        this.Qd = qd;
        this.Qe = qe;
        this.Qh = new HashMap<File, String>();
        this.Qi = new HashMap<String, String>();
        this.Qj = new HashMap<String, InputStream>();
    }
    
    public void ci(final String s) {
        if (this.Qg == null) {
            this.Qg = new ArrayList<String>();
        }
        this.Qg.add(rL.eh(s));
    }
    
    public boolean a(final File file, String eh, final boolean b) {
        eh = rL.eh(eh);
        if (b && this.Qj.containsKey(eh)) {
            ru.dV(ChatColor.AQUA + "Skipped file. Already added as stream: " + eh);
            return false;
        }
        if (this.cj(eh) || this.Qf.contains(FilenameUtils.getExtension(eh))) {
            return false;
        }
        this.Qi.remove(eh);
        if (!this.Qh.containsKey(file)) {
            this.Qh.put(file, eh);
            return true;
        }
        ru.dV("Skipped file because already scheduled for compression: " + rL.r(file));
        return false;
    }
    
    public void u(final String key, final String value) {
        this.Qi.put(key, value);
    }
    
    public void a(final InputStream value, final String key) {
        this.Qj.put(key, value);
    }
    
    public void a(final byte[] buf, final String s) {
        this.a(new ByteArrayInputStream(buf), s);
    }
    
    public void a(final JSONObject jsonObject, final String s) {
        if (R.cT) {
            qd.a(jsonObject);
        }
        this.v(sm.g(jsonObject), s);
    }
    
    public void v(final String s, final String s2) {
        this.a(s.getBytes(StandardCharsets.UTF_8), s2);
    }
    
    public void a(final ByteArrayOutputStream byteArrayOutputStream, final String s) {
        this.a(byteArrayOutputStream.toByteArray(), s);
    }
    
    public boolean a(final rz rz) {
        try {
            final Path eg = rL.eg(this.Qc);
            Files.deleteIfExists(eg);
            Files.createDirectories(eg.getParent(), (FileAttribute<?>[])new FileAttribute[0]);
        }
        catch (final Throwable t) {
            ru.a("Failed to delete file or create folders for 'generated.zip'", t);
            return false;
        }
        double n = 0.0;
        double n2 = this.Qi.size() + this.Qj.size() + this.Qh.size();
        if (this.Qe) {
            n2 *= 2.0;
        }
        final byte[] array = new byte[8192];
        try (final FileOutputStream out = new FileOutputStream(this.Qc);
             final ZipOutputStream zipOutputStream = new ZipOutputStream(out)) {
            zipOutputStream.setLevel(9);
            zipOutputStream.setMethod(8);
            if (this.Qi.size() > 0) {
                final byte[] array2 = new byte[1024];
                for (final Map.Entry<String, V> entry : this.Qi.entrySet()) {
                    ++n;
                    if (rz != null) {
                        rz.run(n / n2);
                    }
                    this.b(entry.getKey(), (String)entry.getValue(), zipOutputStream, array2);
                }
            }
            if (this.Qj.size() > 0) {
                final byte[] array3 = new byte[1024];
                for (final Map.Entry<K, InputStream> entry2 : this.Qj.entrySet()) {
                    ++n;
                    if (rz != null) {
                        rz.run(n / n2);
                    }
                    this.a(entry2.getValue(), (String)entry2.getKey(), zipOutputStream, array3);
                }
            }
            for (final Map.Entry<File, V> entry3 : this.Qh.entrySet()) {
                ++n;
                if (rz != null) {
                    rz.run(n / n2);
                }
                this.a(entry3.getKey().getAbsolutePath(), (String)entry3.getValue(), zipOutputStream, array);
            }
            zipOutputStream.finish();
            zipOutputStream.flush();
            zipOutputStream.close();
            out.flush();
            out.close();
            try {
                if (this.Qe) {
                    qk.o(new File(this.Qc));
                }
            }
            catch (final Throwable t2) {
                ru.a("Error protecting resourcepack", t2);
            }
            if (rz != null) {
                rz.run(1.0);
            }
            return true;
        }
        catch (final Throwable t5) {
            ru.a("Error compressing the zip file", t5);
            if (rz != null) {
                rz.run(1.0);
            }
            return false;
        }
    }
    
    private boolean cj(final String s) {
        if (this.Qg == null) {
            return false;
        }
        final Iterator<String> iterator = this.Qg.iterator();
        while (iterator.hasNext()) {
            if (s.endsWith(iterator.next())) {
                return true;
            }
        }
        return false;
    }
    
    private void a(final InputStream inputStream, String eh, final ZipOutputStream zipOutputStream, final byte[] array) {
        eh = rL.eh(eh);
        final ZipEntry e = new ZipEntry(eh);
        try {
            zipOutputStream.putNextEntry(e);
            try {
                int read;
                while ((read = inputStream.read(array)) >= 0) {
                    zipOutputStream.write(array, 0, read);
                }
            }
            finally {
                zipOutputStream.closeEntry();
                if (this.Qd) {
                    qk.a(e);
                }
            }
        }
        catch (final ZipException ex) {
            ru.dV("Stream compression skipped: " + ex.getMessage());
        }
        finally {
            zipOutputStream.closeEntry();
        }
    }
    
    private void a(final String name, String eh, final ZipOutputStream zipOutputStream, final byte[] array) {
        eh = rL.eh(eh);
        final ZipEntry e = new ZipEntry(eh);
        try {
            zipOutputStream.putNextEntry(e);
            try (final FileInputStream fileInputStream = new FileInputStream(name)) {
                int read;
                while ((read = fileInputStream.read(array)) >= 0) {
                    zipOutputStream.write(array, 0, read);
                }
            }
            finally {
                zipOutputStream.closeEntry();
                if (this.Qd) {
                    qk.a(e);
                }
            }
        }
        catch (final ZipException ex) {
            ru.dV("File compression skipped: " + ex.getMessage());
        }
        catch (final Throwable t2) {
            ru.a("File compression skipped, uncaught error", t2);
        }
        finally {
            zipOutputStream.closeEntry();
        }
    }
    
    private void b(final String s, String eh, final ZipOutputStream zipOutputStream, final byte[] array) {
        eh = rL.eh(eh);
        final ZipEntry e = new ZipEntry(eh);
        try {
            zipOutputStream.putNextEntry(e);
        }
        catch (final ZipException ex) {
            ru.dV("Bundled file compression skipped: " + ex.getMessage());
            zipOutputStream.closeEntry();
            return;
        }
        catch (final Throwable t) {
            ru.a("Bundled file compression skipped, uncaught error", t);
            zipOutputStream.closeEntry();
            return;
        }
        try (final InputStream resourceAsStream = this.getClass().getResourceAsStream("/" + s)) {
            if (resourceAsStream == null) {
                ru.dV("Bundled file compression failed, bundled file is null.");
                zipOutputStream.closeEntry();
                if (resourceAsStream != null) {
                    resourceAsStream.close();
                }
                return;
            }
            int read;
            while ((read = resourceAsStream.read(array)) >= 0) {
                zipOutputStream.write(array, 0, read);
            }
        }
        finally {
            zipOutputStream.closeEntry();
            if (this.Qd) {
                qk.a(e);
            }
        }
    }
    
    public void ns() {
        for (File file : G.D()) {
            for (File file2 : FileUtils.listFiles(file, (String[])null, true)) {
                final String eh = rL.eh("assets" + file2.getAbsolutePath().replace(file.getParentFile().getAbsolutePath(), ""));
                if (this.Qj.containsKey(eh)) {
                    if (eh.startsWith("assets/minecraft/atlases/")) {
                        continue;
                    }
                    if (eh.equals("assets/minecraft/font/default.json") || eh.startsWith("assets/minecraft/lang/")) {
                        continue;
                    }
                    if (eh.startsWith("assets/minecraft/blockstates/")) {
                        continue;
                    }
                    if (eh.startsWith("assets/minecraft/models/item/")) {
                        continue;
                    }
                    continue;
                }
                else {
                    if (!ck(rL.r(file2))) {
                        continue;
                    }
                    this.a(file2, eh, false);
                }
            }
        }
        final File a = G.A("pack.png");
        if (a != null) {
            this.a(a, a.getName(), false);
        }
    }
    
    public static void nt() {
        ru.dU("Allowed characters: _ . - abcdefghijklmnopqrstuvwxyz 1234567890");
    }
    
    public static boolean ck(final String s) {
        try {
            if (!s.contains("minecraft/texts/") && s.endsWith(".txt")) {
                return true;
            }
            String s2 = rL.ee(rL.eh(s));
            if (s2.startsWith("assets/")) {
                s2 = s2.substring(7);
            }
            final String[] split = s2.split("/");
            String substring;
            if (split.length < 2) {
                substring = s2;
            }
            else {
                final String str = split[1];
                substring = s2.substring(s2.indexOf(str));
                if (!cm(str)) {
                    ru.dU("Invalid character in namespace '" + str + "' of file: " + rL.ee(s));
                    return false;
                }
            }
            if (!cl(substring)) {
                ru.dU("Invalid character in folders/name of file: " + rL.ee(s));
                return false;
            }
        }
        catch (final Throwable t) {
            t.printStackTrace();
        }
        return true;
    }
    
    public static boolean cl(final String s) {
        for (int i = 0; i < s.length(); ++i) {
            final char char1 = s.charAt(i);
            if (char1 != '/' && char1 != '_' && char1 != '-' && (char1 < 'a' || char1 > 'z') && (char1 < '0' || char1 > '9') && char1 != '.') {
                return false;
            }
        }
        return true;
    }
    
    public static boolean cm(final String s) {
        for (int i = 0; i < s.length(); ++i) {
            final char char1 = s.charAt(i);
            if (char1 != '_' && char1 != '-' && (char1 < 'a' || char1 > 'z') && (char1 < '0' || char1 > '9') && char1 != '.') {
                return false;
            }
        }
        return true;
    }
    
    public static List<Character> cn(final String s) {
        List<Character> list = null;
        for (int i = 0; i < s.length(); ++i) {
            final char char1 = s.charAt(i);
            if (char1 != '/' && char1 != ':' && char1 != '_' && char1 != '-' && (char1 < 'a' || char1 > 'z') && (char1 < '0' || char1 > '9')) {
                if (char1 != '.') {
                    if (list == null) {
                        list = new ArrayList<Character>();
                    }
                    list.add(char1);
                }
            }
        }
        return list;
    }
    
    public static List<Character> co(final String s) {
        List<Character> list = null;
        for (int i = 0; i < s.length(); ++i) {
            final char char1 = s.charAt(i);
            if (char1 != '/' && char1 != ':' && char1 != '_' && char1 != '-' && (char1 < 'a' || char1 > 'z')) {
                if (char1 < '0' || char1 > '9') {
                    if (list == null) {
                        list = new ArrayList<Character>();
                    }
                    list.add(char1);
                }
            }
        }
        return list;
    }
}
