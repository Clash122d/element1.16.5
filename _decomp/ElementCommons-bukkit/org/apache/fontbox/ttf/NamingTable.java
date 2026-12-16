// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.ttf;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.HashMap;
import org.apache.fontbox.util.Charsets;
import java.util.ArrayList;
import java.util.Map;
import java.util.List;

public class NamingTable extends TTFTable
{
    public static final String TAG = "name";
    private List<NameRecord> nameRecords;
    private Map<Integer, Map<Integer, Map<Integer, Map<Integer, String>>>> lookupTable;
    private String fontFamily;
    private String fontSubFamily;
    private String psName;
    
    NamingTable(final TrueTypeFont font) {
        super(font);
        this.fontFamily = null;
        this.fontSubFamily = null;
        this.psName = null;
    }
    
    @Override
    void read(final TrueTypeFont ttf, final TTFDataStream data) throws IOException {
        final int formatSelector = data.readUnsignedShort();
        final int numberOfNameRecords = data.readUnsignedShort();
        final int offsetToStartOfStringStorage = data.readUnsignedShort();
        this.nameRecords = new ArrayList<NameRecord>(numberOfNameRecords);
        for (int i = 0; i < numberOfNameRecords; ++i) {
            final NameRecord nr = new NameRecord();
            nr.initData(ttf, data);
            this.nameRecords.add(nr);
        }
        final Iterator<NameRecord> iterator = this.nameRecords.iterator();
        while (iterator.hasNext()) {
            final NameRecord nr = iterator.next();
            if (nr.getStringOffset() > this.getLength()) {
                nr.setString(null);
            }
            else {
                data.seek(this.getOffset() + 6L + numberOfNameRecords * 2 * 6 + nr.getStringOffset());
                final int platform = nr.getPlatformId();
                final int encoding = nr.getPlatformEncodingId();
                Charset charset = Charsets.ISO_8859_1;
                if (platform == 3 && (encoding == 0 || encoding == 1)) {
                    charset = Charsets.UTF_16;
                }
                else if (platform == 0) {
                    charset = Charsets.UTF_16;
                }
                else if (platform == 2) {
                    switch (encoding) {
                        case 0: {
                            charset = Charsets.US_ASCII;
                            break;
                        }
                        case 1: {
                            charset = Charsets.ISO_10646;
                            break;
                        }
                        case 2: {
                            charset = Charsets.ISO_8859_1;
                            break;
                        }
                    }
                }
                final String string = data.readString(nr.getStringLength(), charset);
                nr.setString(string);
            }
        }
        this.lookupTable = new HashMap<Integer, Map<Integer, Map<Integer, Map<Integer, String>>>>(this.nameRecords.size());
        final Iterator<NameRecord> iterator2 = this.nameRecords.iterator();
        while (iterator2.hasNext()) {
            final NameRecord nr = iterator2.next();
            Map<Integer, Map<Integer, Map<Integer, String>>> platformLookup = this.lookupTable.get(nr.getNameId());
            if (platformLookup == null) {
                platformLookup = new HashMap<Integer, Map<Integer, Map<Integer, String>>>();
                this.lookupTable.put(nr.getNameId(), platformLookup);
            }
            Map<Integer, Map<Integer, String>> encodingLookup = platformLookup.get(nr.getPlatformId());
            if (encodingLookup == null) {
                encodingLookup = new HashMap<Integer, Map<Integer, String>>();
                platformLookup.put(nr.getPlatformId(), encodingLookup);
            }
            Map<Integer, String> languageLookup = encodingLookup.get(nr.getPlatformEncodingId());
            if (languageLookup == null) {
                languageLookup = new HashMap<Integer, String>();
                encodingLookup.put(nr.getPlatformEncodingId(), languageLookup);
            }
            languageLookup.put(nr.getLanguageId(), nr.getString());
        }
        this.fontFamily = this.getEnglishName(1);
        this.fontSubFamily = this.getEnglishName(2);
        this.psName = this.getName(6, 1, 0, 0);
        if (this.psName == null) {
            this.psName = this.getName(6, 3, 1, 1033);
        }
        if (this.psName != null) {
            this.psName = this.psName.trim();
        }
        this.initialized = true;
    }
    
    private String getEnglishName(final int nameId) {
        for (int i = 4; i >= 0; --i) {
            final String nameUni = this.getName(nameId, 0, i, 0);
            if (nameUni != null) {
                return nameUni;
            }
        }
        final String nameWin = this.getName(nameId, 3, 1, 1033);
        if (nameWin != null) {
            return nameWin;
        }
        final String nameMac = this.getName(nameId, 1, 0, 0);
        if (nameMac != null) {
            return nameMac;
        }
        return null;
    }
    
    public String getName(final int nameId, final int platformId, final int encodingId, final int languageId) {
        final Map<Integer, Map<Integer, Map<Integer, String>>> platforms = this.lookupTable.get(nameId);
        if (platforms == null) {
            return null;
        }
        final Map<Integer, Map<Integer, String>> encodings = platforms.get(platformId);
        if (encodings == null) {
            return null;
        }
        final Map<Integer, String> languages = encodings.get(encodingId);
        if (languages == null) {
            return null;
        }
        return languages.get(languageId);
    }
    
    public List<NameRecord> getNameRecords() {
        return this.nameRecords;
    }
    
    public String getFontFamily() {
        return this.fontFamily;
    }
    
    public String getFontSubFamily() {
        return this.fontSubFamily;
    }
    
    public String getPostScriptName() {
        return this.psName;
    }
}
