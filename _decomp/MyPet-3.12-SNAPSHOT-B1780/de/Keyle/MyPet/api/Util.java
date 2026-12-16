// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api;

import java.lang.annotation.Annotation;
import java.util.Set;
import com.google.common.hash.Hasher;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import com.google.common.hash.Hashing;
import java.io.File;
import java.util.List;
import de.Keyle.MyPet.api.util.Colorizer;
import de.Keyle.MyPet.util.nbt.TagInt;
import de.Keyle.MyPet.util.nbt.TagCompound;
import de.Keyle.MyPet.api.util.locale.Translation;
import org.bukkit.ChatColor;
import java.util.ArrayList;
import de.Keyle.MyPet.api.util.chat.parts.ItemTooltip;
import de.Keyle.MyPet.api.entity.StoredMyPet;
import de.Keyle.MyPet.MyPetApi;
import com.google.common.base.Charsets;
import java.util.UUID;
import java.util.Arrays;
import java.nio.charset.Charset;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;
import java.io.InputStream;
import java.io.IOException;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.FileReader;
import org.apache.commons.lang.WordUtils;
import org.apache.commons.lang.Validate;
import java.util.regex.Matcher;
import java.util.Random;

public class Util
{
    static Random rng;
    
    public static Random getRandom() {
        return Util.rng;
    }
    
    public static boolean isInt(final String number) {
        try {
            Integer.parseInt(number);
            return true;
        }
        catch (final NumberFormatException nFE) {
            return false;
        }
    }
    
    public static boolean isByte(final String number) {
        try {
            Byte.parseByte(number);
            return true;
        }
        catch (final NumberFormatException nFE) {
            return false;
        }
    }
    
    public static boolean isDouble(final String number) {
        try {
            Double.parseDouble(number);
            return true;
        }
        catch (final NumberFormatException nFE) {
            return false;
        }
    }
    
    public static boolean isLong(final String number) {
        try {
            Long.parseLong(number);
            return true;
        }
        catch (final NumberFormatException nFE) {
            return false;
        }
    }
    
    public static boolean isFloat(final String number) {
        try {
            Float.parseFloat(number);
            return true;
        }
        catch (final NumberFormatException nFE) {
            return false;
        }
    }
    
    public static boolean isShort(final String number) {
        try {
            Short.parseShort(number);
            return true;
        }
        catch (final NumberFormatException nFE) {
            return false;
        }
    }
    
    public static String cutString(final String string, final int length) {
        if (string.length() > length) {
            return string.substring(0, length - 1);
        }
        return string;
    }
    
    public static String formatText(String text, final Object... values) {
        for (int i = 0; i < values.length; ++i) {
            if (values[i] != null) {
                text = text.replaceAll("\\{" + i + "}", Matcher.quoteReplacement(values[i].toString()));
            }
        }
        return text;
    }
    
    public static String capitalizeName(String name) {
        Validate.notNull((Object)name, "Name can't be null");
        name = name.replace("_", " ");
        name = WordUtils.capitalizeFully(name);
        name = name.replace(" ", "");
        return name;
    }
    
    public static String readFileAsString(final String filePath) throws IOException {
        final StringBuilder fileData = new StringBuilder(1000);
        final BufferedReader reader = new BufferedReader(new FileReader(filePath));
        int numRead;
        for (char[] buf = new char[1024]; (numRead = reader.read(buf)) != -1; buf = new char[1024]) {
            final String readData = String.valueOf(buf, 0, numRead);
            fileData.append(readData);
        }
        reader.close();
        return fileData.toString();
    }
    
    public static String convertStreamToString(final InputStream is) {
        final Scanner s = new Scanner(is).useDelimiter("\\A");
        return s.hasNext() ? s.next() : "";
    }
    
    public static String readUrlContent(final String address) throws IOException {
        return readUrlContent(address, 2000);
    }
    
    public static String readUrlContent(final String address, final int timeout) throws IOException {
        final StringBuilder contents = new StringBuilder(2048);
        BufferedReader br = null;
        try {
            final URL url = new URL(address);
            final HttpURLConnection huc = (HttpURLConnection)url.openConnection();
            huc.setConnectTimeout(timeout);
            huc.setReadTimeout(timeout);
            huc.setRequestMethod("GET");
            huc.connect();
            br = new BufferedReader(new InputStreamReader(huc.getInputStream()));
            String line;
            while ((line = br.readLine()) != null) {
                contents.append(line);
            }
        }
        finally {
            try {
                if (br != null) {
                    br.close();
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        return contents.toString();
    }
    
    public static String decimal2roman(int src) {
        final char[] digits = { 'I', 'V', 'X', 'L', 'C', 'D', 'M' };
        String thousands = "";
        String result = "";
        for (int i = src / 1000; i > 0; --i) {
            thousands += "M";
        }
        src %= 1000;
        int rang = 0;
        while (src > 0) {
            final int digit = src % 10;
            src /= 10;
            switch (digit) {
                case 1: {
                    result = "" + digits[rang] + result;
                    break;
                }
                case 2: {
                    result = "" + digits[rang] + digits[rang] + result;
                    break;
                }
                case 3: {
                    result = "" + digits[rang] + digits[rang] + digits[rang] + result;
                    break;
                }
                case 4: {
                    result = "" + digits[rang] + digits[rang + 1] + result;
                    break;
                }
                case 5: {
                    result = "" + digits[rang + 1] + result;
                    break;
                }
                case 6: {
                    result = "" + digits[rang + 1] + digits[rang] + result;
                    break;
                }
                case 7: {
                    result = "" + digits[rang + 1] + digits[rang] + digits[rang] + result;
                    break;
                }
                case 8: {
                    result = "" + digits[rang + 1] + digits[rang] + digits[rang] + digits[rang] + result;
                    break;
                }
                case 9: {
                    result = "" + digits[rang] + digits[rang + 2] + result;
                    break;
                }
            }
            rang += 2;
        }
        return thousands + result;
    }
    
    public static String toString(final InputStream is, final Charset charset) {
        String content = "";
        try {
            final InputStreamReader in = new InputStreamReader(is, charset);
            final char[] buf = new char[512];
            int numBytes;
            while ((numBytes = in.read(buf)) != -1) {
                content += String.copyValueOf(buf, 0, numBytes);
            }
        }
        catch (final Exception ex) {}
        return content;
    }
    
    public static int versionCompare(final String str1, final String str2) {
        String[] vals1 = str1.split("\\.");
        String[] vals2 = str2.split("\\.");
        if (vals1.length > vals2.length) {
            final int oldLength = vals2.length;
            vals2 = Arrays.copyOf(vals2, vals1.length);
            for (int i = oldLength; i < vals1.length; ++i) {
                vals2[i] = "0";
            }
        }
        else if (vals2.length > vals1.length) {
            final int oldLength = vals1.length;
            vals1 = Arrays.copyOf(vals1, vals2.length);
            for (int i = oldLength; i < vals2.length; ++i) {
                vals1[i] = "0";
            }
        }
        int j;
        for (j = 0; j < vals1.length - 1 && vals1[j].equals(vals2[j]); ++j) {}
        if (j < vals1.length) {
            try {
                return Integer.valueOf(vals1[j]).compareTo(Integer.valueOf(vals2[j]));
            }
            catch (final NumberFormatException ex) {}
        }
        return 0;
    }
    
    public static boolean isBetween(final int intMin, final int intMax, final int intValue) {
        return intValue >= intMin && intValue <= intMax;
    }
    
    public static double clamp(final double val, final double min, final double max) {
        return Math.max(min, Math.min(max, val));
    }
    
    public static float clamp(final float val, final float min, final float max) {
        return Math.max(min, Math.min(max, val));
    }
    
    public static int clamp(final int val, final int min, final int max) {
        return Math.max(min, Math.min(max, val));
    }
    
    public static UUID getOfflinePlayerUUID(final String name) {
        return UUID.nameUUIDFromBytes(("OfflinePlayer:" + name).getBytes(Charsets.UTF_8));
    }
    
    public static boolean findClassInStackTrace(final StackTraceElement[] stackTrace, final String className) {
        return findClassInStackTrace(stackTrace, className, 0, stackTrace.length - 1, false);
    }
    
    public static boolean findClassInStackTrace(final StackTraceElement[] stackTrace, final String className, final int element) {
        return findClassInStackTrace(stackTrace, className, element, element, false);
    }
    
    public static boolean findClassInStackTrace(final StackTraceElement[] stackTrace, final String className, final int from, int to, final boolean debug) {
        Validate.isTrue(to >= from, "\"to\" has to be >= \"from\".");
        Validate.isTrue(from >= 0, "\"from\" has to be >= 0.");
        to = Math.min(stackTrace.length - 1, to);
        if (debug) {
            MyPetApi.getLogger().info("=====================================================================================================================================");
        }
        for (int i = from; i <= to; ++i) {
            if (stackTrace[i].getClassName().equals(className)) {
                if (debug) {
                    MyPetApi.getLogger().info("=====================================================================================================================================");
                }
                return true;
            }
        }
        if (debug) {
            MyPetApi.getLogger().info("=====================================================================================================================================");
        }
        return false;
    }
    
    public static boolean findStringInThrowable(final Throwable throwable, final String string) {
        for (final StackTraceElement el : throwable.getStackTrace()) {
            if (el.getClassName().contains(string)) {
                return true;
            }
        }
        return throwable.getCause() != null && findStringInThrowable(throwable.getCause(), string);
    }
    
    public static ItemTooltip myPetToItemTooltip(final StoredMyPet mypet, final String lang) {
        final List<String> lore = new ArrayList<String>();
        lore.add(ChatColor.RESET + Translation.getString("Name.Hunger", lang) + ": " + ChatColor.GOLD + Math.round(mypet.getSaturation()));
        if (!Configuration.Respawn.DISABLE_AUTO_RESPAWN) {
            if (mypet.getRespawnTime() > 0) {
                lore.add(ChatColor.RESET + Translation.getString("Name.Respawntime", lang) + ": " + ChatColor.GOLD + mypet.getRespawnTime() + "sec");
            }
            else {
                lore.add(ChatColor.RESET + Translation.getString("Name.HP", lang) + ": " + ChatColor.GOLD + String.format("%1.2f", mypet.getHealth()));
            }
        }
        else if (mypet.getRespawnTime() <= 0) {
            lore.add(ChatColor.RESET + Translation.getString("Name.HP", lang) + ": " + ChatColor.GOLD + String.format("%1.2f", mypet.getHealth()));
        }
        lore.add(ChatColor.RESET + Translation.getString("Name.Exp", lang) + ": " + ChatColor.GOLD + String.format("%1.2f", mypet.getExp()));
        if (mypet.getInfo().containsKey("storage")) {
            final TagCompound storage = mypet.getInfo().getAs("storage", TagCompound.class);
            if (storage.containsKey("level")) {
                lore.add(ChatColor.RESET + Translation.getString("Name.Level", lang) + ": " + ChatColor.GOLD + storage.getAs("level", TagInt.class).getIntData());
            }
        }
        lore.add(ChatColor.RESET + Translation.getString("Name.Type", lang) + ": " + ChatColor.GOLD + mypet.getPetType().name());
        lore.add(ChatColor.RESET + Translation.getString("Name.Skilltree", lang) + ": " + ChatColor.GOLD + ((mypet.getSkilltree() != null) ? Colorizer.setColors(mypet.getSkilltree().getDisplayName()) : "-"));
        if (Configuration.Respawn.DISABLE_AUTO_RESPAWN && mypet.getRespawnTime() > 0) {
            lore.add(ChatColor.RED + Translation.getString("Name.Dead", lang));
        }
        return new ItemTooltip().addLore(lore).setTitle(mypet.getPetName());
    }
    
    public static String stackTraceToString() {
        String trace = "";
        for (final StackTraceElement e1 : Thread.currentThread().getStackTrace()) {
            trace = trace + "\t " + e1.toString() + "\n";
        }
        return trace;
    }
    
    public static int getJavaUpdate() {
        try {
            final String[] javaVersionElements = System.getProperty("java.runtime.version").split("\\.|_|-b");
            return Integer.parseInt(javaVersionElements[3]);
        }
        catch (final Exception e) {
            return -1;
        }
    }
    
    public static String getFileExtension(final String fileName) {
        String extension = "";
        final int i = fileName.lastIndexOf(46);
        if (i > 0) {
            extension = fileName.substring(i + 1);
        }
        return extension;
    }
    
    public static long getSha256FromFile(final File file) {
        try {
            final Hasher hasher = Hashing.sha256().newHasher();
            final BufferedInputStream bis = new BufferedInputStream(new FileInputStream(file));
            final byte[] buf = new byte[1024];
            int numRead;
            while ((numRead = bis.read(buf)) != -1) {
                hasher.putBytes(buf, 0, numRead);
            }
            bis.close();
            return hasher.hash().asLong();
        }
        catch (final IOException e) {
            e.printStackTrace();
            return 0L;
        }
    }
    
    public static <T> void getClassParents(final Class clazz, final Class<T> type, final Set<Class<? extends T>> result) {
        if (type != null && clazz != null && result != null && clazz != type) {
            if (clazz == Object.class) {
                return;
            }
            if (type.isAssignableFrom(clazz)) {
                result.add(clazz);
            }
            getClassParents(clazz.getSuperclass(), (Class<Object>)type, (Set<Class<?>>)result);
            for (final Class c : clazz.getInterfaces()) {
                getClassParents(c, (Class<Object>)type, (Set<Class<?>>)result);
            }
        }
    }
    
    public static <T extends Annotation> T getClassAnnotation(final Class clazz, final Class<T> annotation) {
        if (annotation != null && clazz != null) {
            if (clazz == Object.class) {
                return null;
            }
            T a = clazz.getAnnotation(annotation);
            if (a != null) {
                return a;
            }
            a = (T)getClassAnnotation(clazz.getSuperclass(), (Class<Annotation>)annotation);
            if (a != null) {
                return a;
            }
            for (final Class c : clazz.getInterfaces()) {
                a = (T)getClassAnnotation(c, (Class<Annotation>)annotation);
                if (a != null) {
                    return a;
                }
            }
        }
        return null;
    }
    
    public static String escapeJsonString(final String s) {
        final StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); ++i) {
            final char ch = s.charAt(i);
            switch (ch) {
                case '\b': {
                    sb.append("\\b");
                    break;
                }
                case '\t': {
                    sb.append("\\t");
                    break;
                }
                case '\n': {
                    sb.append("\\n");
                    break;
                }
                case '\f': {
                    sb.append("\\f");
                    break;
                }
                case '\r': {
                    sb.append("\\r");
                    break;
                }
                case '\"': {
                    sb.append("\\\"");
                    break;
                }
                case '/': {
                    sb.append("\\/");
                    break;
                }
                case '\\': {
                    sb.append("\\\\");
                    break;
                }
                default: {
                    if (ch <= '\u001f' || (ch >= '\u007f' && ch <= '\u009f') || (ch >= '\u2000' && ch <= '\u20ff')) {
                        final String ss = Integer.toHexString(ch);
                        sb.append("\\u");
                        for (int k = 0; k < 4 - ss.length(); ++k) {
                            sb.append('0');
                        }
                        sb.append(ss.toUpperCase());
                        break;
                    }
                    sb.append(ch);
                    break;
                }
            }
        }
        return sb.toString();
    }
    
    public static String getClassName(final Class clazz) {
        if (clazz != null) {
            return clazz.getName();
        }
        return null;
    }
    
    public static boolean stringsEqual(final String a, final String b, final boolean ignoreCase) {
        if (a == null) {
            return b == null;
        }
        if (b == null) {
            return a == null;
        }
        return ignoreCase ? a.equalsIgnoreCase(b) : a.equals(b);
    }
    
    static {
        Util.rng = new Random();
    }
}
