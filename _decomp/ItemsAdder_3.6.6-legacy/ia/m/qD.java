// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.io.ByteArrayOutputStream;
import org.apache.commons.lang.StringUtils;
import lonelibs.com.jayway.jsonpath.Predicate;
import org.apache.commons.io.FilenameUtils;
import javax.imageio.stream.ImageInputStream;
import javax.imageio.ImageWriteParam;
import java.io.FileOutputStream;
import javax.imageio.metadata.IIOMetadata;
import java.awt.image.BufferedImage;
import javax.imageio.IIOImage;
import java.awt.image.RenderedImage;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.ImageWriter;
import java.io.OutputStream;
import javax.imageio.stream.MemoryCacheImageOutputStream;
import dev.lone.LoneLibs.data.FastBytesOutStream;
import javax.imageio.ImageReader;
import javax.imageio.ImageIO;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.util.ArrayList;
import lonelibs.com.alibaba.fastjson2.JSON;
import java.util.Properties;
import java.io.FileReader;
import org.bukkit.Material;
import lonelibs.com.alibaba.fastjson2.JSONException;
import lonelibs.com.alibaba.fastjson2.JSONArray;
import java.util.Map;
import com.google.common.io.BaseEncoding;
import org.apache.commons.codec.digest.DigestUtils;
import java.io.FileInputStream;
import java.io.ByteArrayInputStream;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.io.Reader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.BufferedReader;
import java.util.Set;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.net.URL;
import org.bukkit.plugin.Plugin;
import java.security.CodeSource;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import java.util.zip.ZipInputStream;
import org.bukkit.ChatColor;
import java.util.Collection;
import dev.lone.itemsadder.Main;
import java.io.File;
import java.util.List;
import lonelibs.com.alibaba.fastjson2.JSONObject;
import java.util.HashMap;
import java.util.HashSet;

public class qd
{
    private final boolean Qs;
    private final boolean Qt;
    private final HashSet<String> Qu;
    private byte[] Qv;
    private String Qw;
    public volatile boolean Qx;
    public volatile boolean Qy;
    qn Qz;
    public HashMap<String, JSONObject> QA;
    public HashMap<String, JSONObject> QB;
    public HashMap<String, JSONObject> QC;
    public JSONObject QD;
    public HashMap<String, String> QE;
    public HashMap<String, JSONObject> QF;
    public JSONObject QG;
    sc<qA> QH;
    public List<File> QI;
    JSONObject QJ;
    
    public qd(final qf qf) {
        this.Qv = null;
        this.Qw = null;
        this.Qx = false;
        this.Qy = false;
        this.QH = new sc<qA>();
        this.QJ = null;
        this.Qs = Main.Aw.a("resource-pack.zip.protect-file-from-unzip.protection_1", true);
        this.Qt = Main.Aw.a("resource-pack.zip.protect-file-from-unzip.protection_2", true);
        this.Qu = new HashSet<String>(Main.Aw.cW("resource-pack.zip.ignore-files-ext"));
        this.Qz = qn.ad(true);
        this.QA = new HashMap<String, JSONObject>();
        this.QB = new HashMap<String, JSONObject>();
        if (!(qf.QO instanceof qM) && nE()) {
            ru.dU(" ");
            ru.dU(" ");
            ru.dU(" ");
            ru.dU(" ");
            ru.dU("[Pack] &cERROR: please remove the &6resource-pack &csetting from &6server.properties &cfile. It's in the root folder of the server. Remove it and restart.");
            ru.dU(" ");
            ru.dU(" ");
            ru.dU(" ");
            ru.dU(" ");
        }
    }
    
    public static void nu() {
        final CodeSource codeSource = Main.class.getProtectionDomain().getCodeSource();
        if (codeSource != null) {
            final Plugin iv = Main.iV();
            if (Main.AC) {
                ru.dT(ChatColor.AQUA + "[Pack] Extracting internal contents from .jar");
            }
            final URL location = codeSource.getLocation();
            boolean b = false;
            try {
                final ZipInputStream zipInputStream = new ZipInputStream(location.openStream());
                try {
                    while (true) {
                        final ZipEntry nextEntry = zipInputStream.getNextEntry();
                        if (nextEntry == null) {
                            break;
                        }
                        final String name = nextEntry.getName();
                        if (name.startsWith("contents/") && !nextEntry.isDirectory()) {
                            b = true;
                            final File file = new File(iv.getDataFolder() + File.separator + name);
                            if (file.exists()) {
                                continue;
                            }
                            final InputStream resource = iv.getResource(name);
                            if (resource == null) {
                                continue;
                            }
                            FileUtils.copyInputStreamToFile(resource, file);
                            ru.dT(ChatColor.AQUA + "[Pack] - Extracted " + name);
                        }
                        else {
                            if (b) {
                                break;
                            }
                            continue;
                        }
                    }
                    try {
                        final File file2 = new File(iv.getDataFolder() + "/contents/_iainternal/resourcepack/assets/_iainternal/font/gui.json");
                        if (file2.exists()) {
                            final JSONObject w = sm.w(file2);
                            for (final JSONObject jsonObject : w.getJSONArray("providers")) {
                                if (jsonObject.getString("file").equals("base/black.png")) {
                                    jsonObject.put((Object)"file", (Object)"char/black.png");
                                }
                            }
                            FileUtils.write(file2, (CharSequence)sm.g(w));
                        }
                    }
                    catch (final Throwable t) {
                        ru.a("[Pack] Failed to update old 'contents/_iainternal' files. Consider deleting the folder and regenerate your pack.", t);
                    }
                    if (Main.AC) {
                        ru.dT(ChatColor.GREEN + "[Pack] DONE extracting internal contents from .jar");
                    }
                    zipInputStream.close();
                }
                catch (final Throwable t2) {
                    try {
                        zipInputStream.close();
                    }
                    catch (final Throwable exception) {
                        t2.addSuppressed(exception);
                    }
                    throw t2;
                }
            }
            catch (final IOException ex) {
                ru.a("[Pack] ERROR EXTRACTING internal contents!", ex);
            }
        }
        else {
            ru.dU("[Pack] ERROR EXTRACTING internal contents! Try to download the plugin JAR again and restart.");
        }
    }
    
    public File nv() {
        return new File(G.ac);
    }
    
    public String nw() {
        return FileUtils.byteCountToDisplaySize(this.nv().length());
    }
    
    public String nx() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(this.nv().lastModified()));
    }
    
    public String ny() {
        return rL.t(this.nv()).replace("\\", "/");
    }
    
    public byte[] nz() {
        return this.Qv;
    }
    
    public String nA() {
        return this.Qw;
    }
    
    public void a(final Runnable runnable, final rz rz) {
        this.Qy = false;
        this.Qx = true;
        rA.c(() -> {
            if (this.Qs || this.Qt) {
                ru.dT(ChatColor.GREEN + "[OK] Your zip file will be protected from unzip (as set in config.yml)");
            }
            else {
                ru.dT(ChatColor.YELLOW + "[!] Your zip file WON'T be protected from unzip (as set in config.yml)");
            }
            ru.dT(ChatColor.AQUA + "[Pack] Compressing resource_pack ... ");
            try {
                final pZ pz = new pZ(G.ac, this.Qu, this.Qs, this.Qt);
                if (R.ez || R.ey) {
                    pz.u("internal/s/normal/f.internal", rD.Uh);
                    pz.u("internal/s/normal/j.internal", rD.Ui);
                }
                if (R.ez) {
                    if (R.ey) {
                        pz.u("internal/s/sb/v.internal", rD.Ug);
                    }
                    else {
                        pz.u("internal/s/sb/v2.internal", rD.Ug);
                    }
                }
                else if (R.ey) {
                    pz.u("internal/s/normal/v.internal", rD.Ug);
                }
                if (R.cU || R.cV) {
                    if (R.cU) {
                        if (this.Qz.nW()) {
                            this.getClass().getResourceAsStream("/internal/as/a.internal");
                            final InputStream in;
                            if (in != null) {
                                new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));
                                final BufferedReader bufferedReader;
                                pz.a(new ByteArrayInputStream(bufferedReader.lines().collect(Collectors.joining("\n")).replace("%TEX_RES%", String.valueOf(this.Qz.Ro)).getBytes(StandardCharsets.UTF_8)), "assets/minecraft/shaders/core/rendertype_armor_cutout_no_cull.fsh");
                            }
                            else {
                                ru.dU("Corrupted JAR! Can't find '/internal/as/a.internal' file inside the JAR!");
                            }
                            pz.u("internal/as/b.internal", "assets/minecraft/shaders/core/rendertype_armor_cutout_no_cull.json");
                            pz.u("internal/as/c.internal", "assets/minecraft/shaders/core/rendertype_armor_cutout_no_cull.vsh");
                            pz.a(this.Qz.Rr, "assets/minecraft/textures/models/armor/leather_layer_1.png");
                            pz.a(this.Qz.Rs, "assets/minecraft/textures/models/armor/leather_layer_2.png");
                            pz.u("templates/textures/leather_layer_1_overlay.png", "assets/minecraft/textures/models/armor/leather_layer_1_overlay.png");
                            pz.u("templates/textures/leather_layer_2_overlay.png", "assets/minecraft/textures/models/armor/leather_layer_2_overlay.png");
                        }
                        else {
                            this.a(pz);
                        }
                    }
                    if (R.cV) {
                        this.Qz.Rz.forEach((s, byteArrayOutputStream) -> pz2.a(byteArrayOutputStream, s));
                    }
                    this.Qz.RA.iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        pz.ci(iterator.next());
                    }
                    pz.ci("assets/minecraft/textures/models/armor/leather_layer_1.png");
                    pz.ci("assets/minecraft/textures/models/armor/leather_layer_2.png");
                    pz.ci("assets/minecraft/textures/models/armor/leather_layer_1_overlay.png");
                    pz.ci("assets/minecraft/textures/models/armor/leather_layer_2_overlay.png");
                    pz.u("internal/emissive.properties", "assets/minecraft/optifine/emissive.properties");
                    this.Qz.clear();
                }
                else {
                    this.a(pz);
                }
                if (R.dj) {
                    pz.u("internal/player/parm_left_3.json", "assets/_iainternal/models/entity/player/parm_left_3.json");
                    pz.u("internal/player/parm_left_3.json", "assets/_iainternal/models/entity/player/parm_left_3.json");
                    pz.u("internal/player/parm_right_4.json", "assets/_iainternal/models/entity/player/parm_right_4.json");
                    pz.u("internal/player/pbody_2.json", "assets/_iainternal/models/entity/player/pbody_2.json");
                    pz.u("internal/player/phead_0.json", "assets/_iainternal/models/entity/player/phead_0.json");
                    pz.u("internal/player/pleg_left_1.json", "assets/_iainternal/models/entity/player/pleg_left_1.json");
                    pz.u("internal/player/pleg_right_5.json", "assets/_iainternal/models/entity/player/pleg_right_5.json");
                    pz.u("internal/player/sus_6.json", "assets/_iainternal/models/entity/player/sus_6.json");
                    if (R.dn) {
                        pz.u("internal/pp/q.internal", rD.Uj);
                        pz.u("internal/pp/y.internal", rD.Uk);
                    }
                }
                pz.u("templates/textures/empty.png", "assets/minecraft/textures/item/empty.png");
                pz.u("templates/textures/black.png", "assets/minecraft/textures/char/black.png");
                pz.u("templates/models/item/base/furniture_big_painting.json", "assets/minecraft/models/item/base/furniture_big_painting.json");
                pz.u("templates/models/item/base/furniture_long_painting.json", "assets/minecraft/models/item/base/furniture_long_painting.json");
                pz.u("templates/models/item/base/furniture_painting.json", "assets/minecraft/models/item/base/furniture_painting.json");
                pz.u("templates/models/item/base/furniture_tall_painting.json", "assets/minecraft/models/item/base/furniture_tall_painting.json");
                pz.u("templates/models/block/base/block_tile.json", "assets/minecraft/models/block/base/block_tile.json");
                pz.u("templates/models/block/original/brown_mushroom_block.json", "assets/minecraft/models/block/original/brown_mushroom_block.json");
                pz.u("templates/models/block/original/chorus_plant.json", "assets/minecraft/models/block/original/chorus_plant.json");
                pz.u("templates/models/block/original/mushroom_stem.json", "assets/minecraft/models/block/original/mushroom_stem.json");
                pz.u("templates/models/block/original/note_block.json", "assets/minecraft/models/block/original/note_block.json");
                pz.u("templates/models/block/original/red_mushroom_block.json", "assets/minecraft/models/block/original/red_mushroom_block.json");
                pz.u("templates/models/block/spawner.json", "assets/minecraft/models/block/spawner.json");
                this.QA.forEach((s2, jsonObject) -> pz3.a(jsonObject, "assets/minecraft/models/item/" + s2 + ".json"));
                this.QB.forEach((s3, jsonObject2) -> pz4.a(jsonObject2, s3));
                this.QC.forEach((s4, jsonObject3) -> pz5.a(jsonObject3, s4));
                this.QE.forEach((s5, s6) -> pz6.v(s6, "assets/minecraft/lang/" + s5 + ".json"));
                this.QF.forEach((s7, jsonObject4) -> pz7.a(jsonObject4, "assets/minecraft/atlases/" + s7));
                if (this.QG != null) {
                    pz.a(this.QG, "assets/minecraft/sounds.json");
                }
                pz.a(this.QD, "assets/minecraft/font/default.json");
                if (R.dH) {
                    pz.a(this.QD, "assets/minecraft/font/uniform.json");
                }
                pz.a(this.QJ, "pack.mcmeta");
                pz.ns();
                this.t();
                if (pz.a(rz2)) {
                    this.nB();
                }
                if (rz2 != null) {
                    rz2.run(1.0);
                }
            }
            catch (final Exception ex) {
                ex.printStackTrace();
            }
            if (runnable2 != null) {
                runnable2.run();
            }
            this.Qy = true;
            this.Qx = false;
        });
    }
    
    private void a(final pZ pz) {
        if (R.cW) {
            return;
        }
        pz.u("templates/textures/leather_layer_1.png", "assets/minecraft/textures/models/armor/leather_layer_1.png");
        pz.u("templates/textures/leather_layer_2.png", "assets/minecraft/textures/models/armor/leather_layer_2.png");
        pz.u("templates/textures/leather_layer_1_overlay.png", "assets/minecraft/textures/models/armor/leather_layer_1_overlay.png");
        pz.u("templates/textures/leather_layer_2_overlay.png", "assets/minecraft/textures/models/armor/leather_layer_2_overlay.png");
    }
    
    public byte[] nB() {
        try (final FileInputStream fileInputStream = new FileInputStream(this.nv())) {
            this.Qv = DigestUtils.sha1((InputStream)fileInputStream);
        }
        if (this.Qv != null) {
            this.Qw = this.c(this.Qv);
        }
        else {
            this.Qw = BaseEncoding.base16().lowerCase().encode("null".getBytes());
        }
        return this.Qv;
    }
    
    public byte[] b(final byte[] qv) {
        this.Qv = qv;
        if (this.Qv != null) {
            this.Qw = this.c(this.Qv);
        }
        else {
            this.Qw = BaseEncoding.base16().lowerCase().encode("null".getBytes());
        }
        return this.Qv;
    }
    
    public static byte[] cp(final String s) {
        return BaseEncoding.base16().lowerCase().decode((CharSequence)s);
    }
    
    public String c(final byte[] array) {
        if (array == null) {
            return null;
        }
        return BaseEncoding.base16().lowerCase().encode(array);
    }
    
    public void b(final HashMap<String, eL> hashMap) {
        for (eL el : hashMap.values()) {
            if (el.getNamespace().equals("minecraft")) {
                ru.dU("Please don't use 'minecraft' as namespace. Item '" + el.getNamespacedID() + "'. File: " + el.gQ().oV());
            }
            else if (el.bU()) {
                for (final Map.Entry entry : new qr(el, this).oc().entrySet()) {
                    final qD e = new qy((String)entry.getKey()).e((JSONObject)entry.getValue());
                    if (e != null) {
                        this.QB.put(e.RZ, e.Sa);
                        this.QH.addAll((Collection<?>)e.Sb);
                    }
                }
            }
            else {
                final qD ob = new qq(el).ob();
                if (ob == null) {
                    continue;
                }
                this.QB.put(ob.RZ, ob.Sa);
                this.QH.addAll((Collection<?>)ob.Sb);
            }
        }
    }
    
    public void c(final HashMap<String, eL> hashMap) {
        this.QC = new qo(hashMap.values()).oa();
    }
    
    public void d(final HashMap<String, aS> hashMap) {
        this.QD = new qt(hashMap.values()).of();
    }
    
    void nC() {
        this.QF = new HashMap<String, JSONObject>();
        final JSONObject value = new JSONObject();
        final JSONArray jsonArray = new JSONArray();
        value.put((Object)"sources", (Object)jsonArray);
        this.QF.put("blocks.json", value);
        final Iterator<File> iterator = G.k().an.iterator();
        while (iterator.hasNext()) {
            final File file = new File(iterator.next(), "minecraft/atlases/");
            if (!file.exists()) {
                continue;
            }
            for (File file2 : rL.a(file, file3 -> file3.getName().endsWith(".json"))) {
                try {
                    final JSONObject w = sm.w(file2);
                    if (!w.containsKey("sources") || !(w.get("sources") instanceof JSONArray)) {
                        throw new RuntimeException("Atlas file has invalid 'sources' attribute.");
                    }
                    if (!this.QF.containsKey(file2.getName())) {
                        this.QF.put(file2.getName(), w);
                    }
                    else {
                        this.QF.get(file2.getName()).getJSONArray("sources").addAll((Collection)w.getJSONArray("sources"));
                    }
                }
                catch (final JSONException ex) {
                    ru.dU("Malformed JSON file. File: " + rL.ee(file2.getAbsolutePath()));
                    ru.dU(ex.getMessage());
                }
                catch (final Throwable t) {
                    ru.a("Error opening a custom atlas file. Make sure it's valid or delete it. File: " + rL.ee(file2.getAbsolutePath()), t);
                }
            }
        }
        if (Main.Aw.a("resource-pack.1_19_3_atlas_support", true)) {
            final Iterator<Object> iterator3 = G.E().iterator();
            while (iterator3.hasNext()) {
                final qD oi = new qx(iterator3.next()).oi();
                if (oi != null) {
                    this.QH.addAll((Collection<?>)oi.Sb);
                }
            }
            for (final qA qa : this.QH) {
                if (!qa.RV.contains("/textures/item/")) {
                    if (qa.RV.contains("/textures/block/")) {
                        continue;
                    }
                    final JSONObject jsonObject = new JSONObject();
                    jsonObject.put((Object)"type", (Object)"single");
                    jsonObject.put((Object)"resource", (Object)qa.RW);
                    jsonArray.add((Object)jsonObject);
                }
            }
        }
    }
    
    public void e(final HashMap<Material, List<eV>> hashMap) {
        for (final Map.Entry entry : hashMap.entrySet()) {
            final qu qu = new qu((Material)entry.getKey(), (List<eV>)entry.getValue());
            this.QA.put(qu.og(), qu.oh());
        }
    }
    
    public void nD() {
        if (R.cU) {
            this.Qz.nT();
        }
        if (R.cV) {
            this.Qz.nX();
        }
    }
    
    private void t() {
        this.QA.clear();
        this.QB.clear();
        this.QC.clear();
        this.QE.clear();
        this.QF.clear();
        this.QI.clear();
        this.QH.clear();
        this.QD = null;
        this.QJ = null;
        this.Qz.t();
    }
    
    public static boolean nE() {
        String property;
        try {
            final BufferedReader reader = new BufferedReader(new FileReader("server.properties"));
            final Properties properties = new Properties();
            properties.load(reader);
            reader.close();
            property = properties.getProperty("resource-pack");
        }
        catch (final Exception ex) {
            ru.dU("Failed to read server.properties (you can probably ignore this): " + ex.getMessage());
            ex.printStackTrace();
            return false;
        }
        return property != null && !property.isEmpty() && !property.equals(" ");
    }
    
    public void nF() {
        final File a = G.A("pack.mcmeta");
        try {
            if (a != null && a.exists()) {
                this.QJ = JSON.parseObject(hF.replaceFontImages(FileUtils.readFileToString(a, StandardCharsets.UTF_8)));
            }
            else {
                (this.QJ = new JSONObject()).put((Object)"pack", (Object)new JSONObject());
            }
            this.QJ.getJSONObject("pack").put((Object)"pack_format", (Object)iV.jH());
            if (!this.QJ.getJSONObject("pack").containsKey("description")) {
                this.QJ.getJSONObject("pack").put((Object)"description", (Object)ru.TO);
            }
        }
        catch (final Throwable t) {
            ru.dU("Error reading/writing pack.mcmeta file: " + t.getMessage());
        }
    }
    
    public void nG() {
        final Iterator<File> iterator = G.k().an.iterator();
        while (iterator.hasNext()) {
            i(iterator.next());
        }
    }
    
    public static void i(final File file) {
        j(file);
    }
    
    public static void j(final File file) {
        final rT rt = new rT();
        int n = 0;
        long n2 = 0L;
        long n3 = 0L;
        if (file.exists()) {
            int n4 = 0;
            ImageWriter imageWriter = null;
            ImageWriteParam defaultWriteParam = null;
            final ArrayList list = new ArrayList(FileUtils.listFiles(file, new String[] { "png" }, true));
            for (int i = 0; i < list.size(); ++i) {
                final File file2 = list.get(i);
                try {
                    if (!l(file2)) {
                        final long length = file2.length();
                        n2 += length;
                        BufferedImage read;
                        try (final ImageInputStream imageInputStream = ImageIO.createImageInputStream(Files.newInputStream(file2.toPath(), new OpenOption[0]))) {
                            final ImageReader imageReader = ImageIO.getImageReadersByFormatName("png").next();
                            imageReader.setInput(imageInputStream, true, false);
                            read = imageReader.read(0);
                            imageReader.dispose();
                        }
                        final FastBytesOutStream stream = new FastBytesOutStream();
                        try (final MemoryCacheImageOutputStream output = new MemoryCacheImageOutputStream((OutputStream)stream)) {
                            if (n4 == 0) {
                                imageWriter = ImageIO.getImageWriters(ImageTypeSpecifier.createFromRenderedImage(read), "png").next();
                                defaultWriteParam = imageWriter.getDefaultWriteParam();
                                n4 = 1;
                            }
                            imageWriter.setOutput(output);
                            imageWriter.write(null, new IIOImage(read, null, null), defaultWriteParam);
                            final long n5 = stream.size();
                            if (n5 < length) {
                                final byte[] raw = stream.raw();
                                try (final FileOutputStream fileOutputStream = new FileOutputStream(file2)) {
                                    fileOutputStream.write(raw, 0, stream.size());
                                    ++n;
                                }
                            }
                            n3 += n5;
                            k(file2);
                        }
                    }
                }
                catch (final Throwable t4) {
                    ru.dU("Error stripping metadata of file '" + file2.getAbsolutePath().replace(file.getAbsolutePath(), "") + "': " + t4.getMessage());
                }
            }
            if (imageWriter != null) {
                imageWriter.dispose();
            }
        }
        else {
            ru.dU("Error stripping metadata. Respack folder not found!");
        }
        if (n > 0) {
            ru.dT(ChatColor.GREEN + "Compressed " + n + " PNGs in " + rt.pB() + "ms. " + rL.b(n2) + "->" + rL.b(n3));
        }
    }
    
    private static void k(final File file) {
        pW.d(file, "ia_compression_handled");
    }
    
    private static boolean l(final File file) {
        return pW.e(file, "ia_compression_handled");
    }
    
    public static void a(final JSONObject jsonObject) {
        jsonObject.remove((Object)"groups");
    }
    
    public void nH() {
        this.QI = new ArrayList<File>();
        final HashMap m = new HashMap();
        final List<File> an = G.k().an;
        for (File parent : an) {
            if (parent.listFiles(File::isDirectory) == null) {
                continue;
            }
            final File parent2 = new File(parent, "minecraft/models");
            if (!parent2.exists()) {
                continue;
            }
            final File file = new File(parent2, "item");
            if (!file.exists()) {
                continue;
            }
            final File[] listFiles = file.listFiles(File::isFile);
            if (listFiles == null) {
                continue;
            }
            final File[] array = listFiles;
            for (int length = array.length, i = 0; i < length; ++i) {
                final File file2 = array[i];
                try {
                    final JSONObject w = sm.w(file2);
                    final String name = file2.getName();
                    final String removeExtension = FilenameUtils.removeExtension(name);
                    if (w.containsKey("overrides")) {
                        if (m.containsKey(removeExtension)) {
                            final JSONObject jsonObject = m.get(removeExtension);
                            final JSONArray jsonArray = w.getJSONArray("overrides");
                            if (jsonObject.containsKey("overrides")) {
                                final JSONArray jsonArray2 = jsonObject.getJSONArray("overrides");
                                final JSONArray jsonArray3 = (JSONArray)sm.h(jsonObject).read("$.overrides[?(@.predicate)].predicate[?(@.custom_model_data)].custom_model_data", new Predicate[0]);
                                for (Object next : jsonArray) {
                                    final Object value = ((JSONArray)sm.h((JSONObject)next).read("$.predicate[?(@.custom_model_data)]", new Predicate[0])).getJSONObject(0).get("custom_model_data");
                                    if (value != null) {
                                        if (jsonArray3.contains(value)) {
                                            ru.dV("Duplicate CustomModelData " + value + " for item '" + removeExtension + "'. File: " + rL.r(file2));
                                        }
                                        else {
                                            final Material bs = lW.bS(removeExtension);
                                            if (bs != null) {
                                                final eL a = G.k().a(bs, (int)value);
                                                if (a == null) {
                                                    jsonArray2.add(next);
                                                }
                                                else {
                                                    ru.dV("Skipped CustomModelData '" + value + "' for item override '" + name + "'. Already used by ItemsAdder custom item '" + a.uz + "'. Item file: " + a.gQ().oV());
                                                }
                                            }
                                            else {
                                                ru.dV("Cannot find Bukkit material for model file: " + rL.r(file2));
                                            }
                                        }
                                    }
                                }
                            }
                            else {
                                jsonObject.put((Object)"overrides", (Object)jsonArray);
                            }
                        }
                        else {
                            m.put(removeExtension, w);
                        }
                    }
                    else {
                        m.put(removeExtension, w);
                    }
                }
                catch (final IOException ex) {
                    ru.a("Failed to process item file: " + rL.r(file2), (Throwable)ex);
                }
                catch (final Throwable t) {
                    ru.dU("Malformed JSON " + rL.r(file2));
                    ru.dU(t.getMessage());
                }
            }
        }
        for (Map.Entry entry : this.QA.entrySet()) {
            try {
                final String s = (String)entry.getKey();
                final JSONObject jsonObject2 = (JSONObject)entry.getValue();
                JSONObject value2 = m.get(s);
                if (value2 != null) {
                    if (!value2.containsKey("overrides")) {
                        value2.put((Object)"overrides", (Object)new JSONArray());
                    }
                    value2.getJSONArray("overrides").addAll((Collection)jsonObject2.getJSONArray("overrides"));
                }
                else {
                    value2 = jsonObject2;
                    m.put(s, value2);
                }
                qu.d(value2);
                final JSONArray jsonArray4 = value2.getJSONArray("overrides");
                try {
                    if (jsonArray4.getJSONObject(jsonArray4.size() - 1).getString("model").equals("item/" + (String)entry.getKey())) {
                        continue;
                    }
                    final JSONObject jsonObject3 = new JSONObject();
                    final int intValue = jsonArray4.getJSONObject(jsonArray4.size() - 1).getJSONObject("predicate").getInteger("custom_model_data");
                    jsonObject3.put((Object)"predicate", (Object)new JSONObject());
                    jsonObject3.getJSONObject("predicate").put((Object)"custom_model_data", (Object)(intValue + 1));
                    jsonObject3.put((Object)"model", "item/" + (String)entry.getKey());
                    jsonArray4.add((Object)jsonObject3);
                }
                catch (final Exception ex2) {}
            }
            catch (final Throwable t2) {
                ru.a("Failed to process item file: " + (String)entry.getKey(), t2);
            }
        }
        this.QA.clear();
        this.QA.putAll(m);
        m.clear();
        if (!this.QD.containsKey("providers")) {
            this.QD.put((Object)"providers", (Object)new JSONArray());
        }
        final Iterator<File> iterator4 = an.iterator();
        while (iterator4.hasNext()) {
            final File file3 = new File(iterator4.next(), "minecraft/font/default.json");
            if (file3.exists()) {
                JSONObject w2;
                try {
                    w2 = sm.w(file3);
                }
                catch (final JSONException ex3) {
                    ru.dU("Malformed JSON file. File: " + rL.ee(file3.getAbsolutePath()));
                    ru.dU(ex3.getMessage());
                    continue;
                }
                catch (final Throwable t3) {
                    ru.a("Error opening a custom font file. Make sure it's valid or delete it. File: " + rL.ee(file3.getAbsolutePath()), t3);
                    continue;
                }
                if (w2 == null || !w2.containsKey("providers")) {
                    continue;
                }
                final JSONArray b = this.b(this.QD);
                final JSONArray jsonArray5 = this.QD.getJSONArray("providers");
                for (Object next2 : w2.getJSONArray("providers")) {
                    try {
                        final JSONObject jsonObject4 = (JSONObject)next2;
                        if (jsonObject4.containsKey("type") && jsonObject4.getString("type").equals("bitmap")) {
                            if (!jsonObject4.containsKey("file")) {
                                ru.dV("Missing 'file' property for provider. File: " + rL.r(file3));
                                ru.dV(sm.a(jsonObject4, true, true).replace("\\\"", "\""));
                            }
                            else if (!jsonObject4.containsKey("chars")) {
                                ru.dV("Missing 'chars' property for provider '" + jsonObject4.getString("file") + "'. File: " + rL.r(file3));
                            }
                            else {
                                boolean b2 = true;
                                final JSONArray jsonArray6 = jsonObject4.getJSONArray("chars");
                                for (Object next3 : jsonArray6) {
                                    if (b.contains(next3)) {
                                        this.a("Duplicate char ", next3, jsonObject4, file3);
                                        if (sm.k(next3)) {
                                            final aS an2 = G.k().aT.an((String)next3);
                                            if (an2 != null) {
                                                ru.dV("It's already used by an ItemsAdder font_image '" + an2.getNamespacedID() + "'.");
                                            }
                                        }
                                        b2 = false;
                                    }
                                }
                                if (!b2) {
                                    continue;
                                }
                                if (jsonObject4.containsKey("ascent") && jsonObject4.containsKey("height")) {
                                    final int intValue2 = jsonObject4.getInteger("ascent");
                                    final int intValue3 = jsonObject4.getInteger("height");
                                    if (intValue2 > intValue3) {
                                        this.a("Ascent " + intValue2 + " higher than height " + intValue3, (Object)jsonArray6, jsonObject4, file3);
                                    }
                                }
                                final String string = jsonObject4.getString("file");
                                if (!string.startsWith("minecraft:")) {
                                    String s2;
                                    if (string.contains(":")) {
                                        s2 = "assets/" + string.replace(":", "/textures/");
                                    }
                                    else {
                                        s2 = "assets/minecraft/textures/" + string;
                                    }
                                    final File b3 = G.B(w(s2, "png"));
                                    if (b3 == null || !b3.exists()) {
                                        this.a("png not found for ", jsonArray6, jsonObject4, file3);
                                    }
                                    else {
                                        jsonArray5.add(next2);
                                        this.QI.add(b3);
                                    }
                                }
                                else {
                                    jsonArray5.add(next2);
                                }
                            }
                        }
                        else {
                            jsonArray5.add(next2);
                        }
                    }
                    catch (final Throwable t4) {
                        ru.a("Error reading JSON file: " + rL.r(file3), t4);
                    }
                }
            }
        }
        final Iterator<Map.Entry<String, aS>> iterator7 = G.k().aT.ki.entrySet().iterator();
        while (iterator7.hasNext()) {
            final File da = ((Map.Entry<K, aS>)iterator7.next()).getValue().da();
            if (da != null) {
                this.QI.add(da);
            }
        }
        this.nC();
        this.QG = qz.of();
    }
    
    private void a(final String s, final Object o, final JSONObject jsonObject, final File file) {
        final String s2 = "'. File: " + rL.r(file);
        final String string = jsonObject.getString("file");
        if (o instanceof JSONArray) {
            final JSONArray jsonArray = (JSONArray)o;
            if (jsonArray.size() == 1) {
                final String string2 = jsonArray.getString(0);
                ru.dV(s + string2 + " (" + aS.ar(string2) + ") '" + string + s2);
            }
            else {
                ru.dV(s + o + " (" + aS.ar(o.toString()) + ") '" + string + s2);
            }
        }
        else {
            ru.dV(s + o + " (" + aS.ar(o.toString()) + ") '" + string + s2);
        }
    }
    
    JSONArray b(final JSONObject jsonObject) {
        final JSONArray jsonArray = (JSONArray)sm.h(jsonObject).read("$.providers[?(@.chars)].chars", new Predicate[0]);
        final JSONArray jsonArray2 = new JSONArray();
        final Iterator iterator = jsonArray.iterator();
        while (iterator.hasNext()) {
            jsonArray2.addAll((Collection)iterator.next());
        }
        return jsonArray2;
    }
    
    public static String w(final String s, final String suffix) {
        String s2 = "";
        if (!s.startsWith("assets/")) {
            s2 = "assets/";
        }
        String s3 = s2 + s.replace(":", "/");
        if (!s3.endsWith(suffix)) {
            s3 = s3 + "." + suffix;
        }
        return s3;
    }
    
    public static String a(final String s, final qe qe, final String suffix) {
        String s2 = "";
        if (!s.startsWith("assets/")) {
            s2 = "assets/";
        }
        String s3 = s2 + s.replace((CharSequence)":", "/" + qe.str);
        if (!s3.endsWith(suffix)) {
            s3 = s3 + "." + suffix;
        }
        return s3;
    }
    
    public static boolean cq(final String s) {
        return s.startsWith("minecraft:") || !s.contains(":");
    }
    
    public static String m(final File file) {
        return StringUtils.substringBefore(rL.F(rL.F(rL.r(file), "contents/"), "/contents/"), "/");
    }
}
