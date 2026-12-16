// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.ttf;

import java.io.BufferedInputStream;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.Arrays;
import java.io.IOException;
import java.util.Iterator;
import java.util.StringTokenizer;
import java.io.Reader;
import java.io.LineNumberReader;
import java.io.InputStreamReader;
import java.util.TreeMap;
import java.util.Comparator;
import java.io.InputStream;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public final class OpenTypeScript
{
    private static final Log LOG;
    public static final String INHERITED = "Inherited";
    public static final String UNKNOWN = "Unknown";
    public static final String TAG_DEFAULT = "DFLT";
    private static final Map<String, String[]> UNICODE_SCRIPT_TO_OPENTYPE_TAG_MAP;
    private static int[] unicodeRangeStarts;
    private static String[] unicodeRangeScripts;
    
    private OpenTypeScript() {
    }
    
    private static void parseScriptsFile(final InputStream inputStream) throws IOException {
        final Map<int[], String> unicodeRanges = new TreeMap<int[], String>(new Comparator<int[]>() {
            @Override
            public int compare(final int[] o1, final int[] o2) {
                return (o1[0] < o2[0]) ? -1 : ((o1[0] == o2[0]) ? 0 : 1);
            }
        });
        final LineNumberReader rd = new LineNumberReader(new InputStreamReader(inputStream));
        int[] lastRange = { Integer.MIN_VALUE, Integer.MIN_VALUE };
        String lastScript = null;
        while (true) {
            String s = rd.readLine();
            if (s == null) {
                break;
            }
            final int comment = s.indexOf(35);
            if (comment != -1) {
                s = s.substring(0, comment);
            }
            if (s.length() < 2) {
                continue;
            }
            final StringTokenizer st = new StringTokenizer(s, ";");
            final int nFields = st.countTokens();
            if (nFields < 2) {
                continue;
            }
            final String characters = st.nextToken().trim();
            final String script = st.nextToken().trim();
            final int[] range = new int[2];
            final int rangeDelim = characters.indexOf("..");
            if (rangeDelim == -1) {
                range[0] = (range[1] = Integer.parseInt(characters, 16));
            }
            else {
                range[0] = Integer.parseInt(characters.substring(0, rangeDelim), 16);
                range[1] = Integer.parseInt(characters.substring(rangeDelim + 2), 16);
            }
            if (range[0] == lastRange[1] + 1 && script.equals(lastScript)) {
                lastRange[1] = range[1];
            }
            else {
                unicodeRanges.put(range, script);
                lastRange = range;
                lastScript = script;
            }
        }
        rd.close();
        OpenTypeScript.unicodeRangeStarts = new int[unicodeRanges.size()];
        OpenTypeScript.unicodeRangeScripts = new String[unicodeRanges.size()];
        int i = 0;
        for (final Map.Entry<int[], String> e : unicodeRanges.entrySet()) {
            OpenTypeScript.unicodeRangeStarts[i] = e.getKey()[0];
            OpenTypeScript.unicodeRangeScripts[i] = e.getValue();
            ++i;
        }
    }
    
    private static String getUnicodeScript(final int codePoint) {
        ensureValidCodePoint(codePoint);
        final int type = Character.getType(codePoint);
        if (type == 0) {
            return "Unknown";
        }
        int scriptIndex = Arrays.binarySearch(OpenTypeScript.unicodeRangeStarts, codePoint);
        if (scriptIndex < 0) {
            scriptIndex = -scriptIndex - 2;
        }
        return OpenTypeScript.unicodeRangeScripts[scriptIndex];
    }
    
    public static String[] getScriptTags(final int codePoint) {
        ensureValidCodePoint(codePoint);
        final String unicode = getUnicodeScript(codePoint);
        return OpenTypeScript.UNICODE_SCRIPT_TO_OPENTYPE_TAG_MAP.get(unicode);
    }
    
    private static void ensureValidCodePoint(final int codePoint) {
        if (codePoint < 0 || codePoint > 1114111) {
            throw new IllegalArgumentException("Invalid codepoint: " + codePoint);
        }
    }
    
    static {
        LOG = LogFactory.getLog(OpenTypeScript.class);
        final Object[][] table = { { "Adlam", { "adlm" } }, { "Ahom", { "ahom" } }, { "Anatolian_Hieroglyphs", { "hluw" } }, { "Arabic", { "arab" } }, { "Armenian", { "armn" } }, { "Avestan", { "avst" } }, { "Balinese", { "bali" } }, { "Bamum", { "bamu" } }, { "Bassa_Vah", { "bass" } }, { "Batak", { "batk" } }, { "Bengali", { "bng2", "beng" } }, { "Bhaiksuki", { "bhks" } }, { "Bopomofo", { "bopo" } }, { "Brahmi", { "brah" } }, { "Braille", { "brai" } }, { "Buginese", { "bugi" } }, { "Buhid", { "buhd" } }, { "Canadian_Aboriginal", { "cans" } }, { "Carian", { "cari" } }, { "Caucasian_Albanian", { "aghb" } }, { "Chakma", { "cakm" } }, { "Cham", { "cham" } }, { "Cherokee", { "cher" } }, { "Common", { "DFLT" } }, { "Coptic", { "copt" } }, { "Cuneiform", { "xsux" } }, { "Cypriot", { "cprt" } }, { "Cyrillic", { "cyrl" } }, { "Deseret", { "dsrt" } }, { "Devanagari", { "dev2", "deva" } }, { "Duployan", { "dupl" } }, { "Egyptian_Hieroglyphs", { "egyp" } }, { "Elbasan", { "elba" } }, { "Ethiopic", { "ethi" } }, { "Georgian", { "geor" } }, { "Glagolitic", { "glag" } }, { "Gothic", { "goth" } }, { "Grantha", { "gran" } }, { "Greek", { "grek" } }, { "Gujarati", { "gjr2", "gujr" } }, { "Gurmukhi", { "gur2", "guru" } }, { "Han", { "hani" } }, { "Hangul", { "hang" } }, { "Hanunoo", { "hano" } }, { "Hatran", { "hatr" } }, { "Hebrew", { "hebr" } }, { "Hiragana", { "kana" } }, { "Imperial_Aramaic", { "armi" } }, { "Inherited", { "Inherited" } }, { "Inscriptional_Pahlavi", { "phli" } }, { "Inscriptional_Parthian", { "prti" } }, { "Javanese", { "java" } }, { "Kaithi", { "kthi" } }, { "Kannada", { "knd2", "knda" } }, { "Katakana", { "kana" } }, { "Kayah_Li", { "kali" } }, { "Kharoshthi", { "khar" } }, { "Khmer", { "khmr" } }, { "Khojki", { "khoj" } }, { "Khudawadi", { "sind" } }, { "Lao", { "lao " } }, { "Latin", { "latn" } }, { "Lepcha", { "lepc" } }, { "Limbu", { "limb" } }, { "Linear_A", { "lina" } }, { "Linear_B", { "linb" } }, { "Lisu", { "lisu" } }, { "Lycian", { "lyci" } }, { "Lydian", { "lydi" } }, { "Mahajani", { "mahj" } }, { "Malayalam", { "mlm2", "mlym" } }, { "Mandaic", { "mand" } }, { "Manichaean", { "mani" } }, { "Marchen", { "marc" } }, { "Meetei_Mayek", { "mtei" } }, { "Mende_Kikakui", { "mend" } }, { "Meroitic_Cursive", { "merc" } }, { "Meroitic_Hieroglyphs", { "mero" } }, { "Miao", { "plrd" } }, { "Modi", { "modi" } }, { "Mongolian", { "mong" } }, { "Mro", { "mroo" } }, { "Multani", { "mult" } }, { "Myanmar", { "mym2", "mymr" } }, { "Nabataean", { "nbat" } }, { "Newa", { "newa" } }, { "New_Tai_Lue", { "talu" } }, { "Nko", { "nko " } }, { "Ogham", { "ogam" } }, { "Ol_Chiki", { "olck" } }, { "Old_Italic", { "ital" } }, { "Old_Hungarian", { "hung" } }, { "Old_North_Arabian", { "narb" } }, { "Old_Permic", { "perm" } }, { "Old_Persian", { "xpeo" } }, { "Old_South_Arabian", { "sarb" } }, { "Old_Turkic", { "orkh" } }, { "Oriya", { "ory2", "orya" } }, { "Osage", { "osge" } }, { "Osmanya", { "osma" } }, { "Pahawh_Hmong", { "hmng" } }, { "Palmyrene", { "palm" } }, { "Pau_Cin_Hau", { "pauc" } }, { "Phags_Pa", { "phag" } }, { "Phoenician", { "phnx" } }, { "Psalter_Pahlavi", { "phlp" } }, { "Rejang", { "rjng" } }, { "Runic", { "runr" } }, { "Samaritan", { "samr" } }, { "Saurashtra", { "saur" } }, { "Sharada", { "shrd" } }, { "Shavian", { "shaw" } }, { "Siddham", { "sidd" } }, { "SignWriting", { "sgnw" } }, { "Sinhala", { "sinh" } }, { "Sora_Sompeng", { "sora" } }, { "Sundanese", { "sund" } }, { "Syloti_Nagri", { "sylo" } }, { "Syriac", { "syrc" } }, { "Tagalog", { "tglg" } }, { "Tagbanwa", { "tagb" } }, { "Tai_Le", { "tale" } }, { "Tai_Tham", { "lana" } }, { "Tai_Viet", { "tavt" } }, { "Takri", { "takr" } }, { "Tamil", { "tml2", "taml" } }, { "Tangut", { "tang" } }, { "Telugu", { "tel2", "telu" } }, { "Thaana", { "thaa" } }, { "Thai", { "thai" } }, { "Tibetan", { "tibt" } }, { "Tifinagh", { "tfng" } }, { "Tirhuta", { "tirh" } }, { "Ugaritic", { "ugar" } }, { "Unknown", { "DFLT" } }, { "Vai", { "vai " } }, { "Warang_Citi", { "wara" } }, { "Yi", { "yi  " } } };
        UNICODE_SCRIPT_TO_OPENTYPE_TAG_MAP = new HashMap<String, String[]>(table.length);
        for (final Object[] array : table) {
            OpenTypeScript.UNICODE_SCRIPT_TO_OPENTYPE_TAG_MAP.put((String)array[0], (String[])array[1]);
        }
        final String path = "/org/apache/fontbox/unicode/Scripts.txt";
        InputStream input = null;
        try {
            input = new BufferedInputStream(OpenTypeScript.class.getResourceAsStream(path));
            parseScriptsFile(input);
        }
        catch (final IOException e) {
            OpenTypeScript.LOG.warn("Could not parse Scripts.txt, mirroring char map will be empty: " + e.getMessage());
            if (input != null) {
                try {
                    input.close();
                }
                catch (final IOException ex) {
                    OpenTypeScript.LOG.warn("Could not close Scripts.txt");
                }
            }
        }
        finally {
            if (input != null) {
                try {
                    input.close();
                }
                catch (final IOException ex2) {
                    OpenTypeScript.LOG.warn("Could not close Scripts.txt");
                }
            }
        }
    }
}
