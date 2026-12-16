// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.common.filespecification;

import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;

public class PDComplexFileSpecification extends PDFileSpecification
{
    private final COSDictionary fs;
    private COSDictionary efDictionary;
    
    public PDComplexFileSpecification() {
        (this.fs = new COSDictionary()).setItem(COSName.TYPE, COSName.FILESPEC);
    }
    
    public PDComplexFileSpecification(final COSDictionary dict) {
        if (dict == null) {
            (this.fs = new COSDictionary()).setItem(COSName.TYPE, COSName.FILESPEC);
        }
        else {
            this.fs = dict;
        }
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.fs;
    }
    
    private COSDictionary getEFDictionary() {
        if (this.efDictionary == null && this.fs != null) {
            this.efDictionary = this.fs.getCOSDictionary(COSName.EF);
        }
        return this.efDictionary;
    }
    
    private COSBase getObjectFromEFDictionary(final COSName key) {
        final COSDictionary ef = this.getEFDictionary();
        if (ef != null) {
            return ef.getDictionaryObject(key);
        }
        return null;
    }
    
    public String getFilename() {
        String filename = this.getFileUnicode();
        if (filename == null) {
            filename = this.getFileDos();
        }
        if (filename == null) {
            filename = this.getFileMac();
        }
        if (filename == null) {
            filename = this.getFileUnix();
        }
        if (filename == null) {
            filename = this.getFile();
        }
        return filename;
    }
    
    public String getFileUnicode() {
        return this.fs.getString(COSName.UF);
    }
    
    public void setFileUnicode(final String file) {
        this.fs.setString(COSName.UF, file);
    }
    
    @Override
    public String getFile() {
        return this.fs.getString(COSName.F);
    }
    
    @Override
    public void setFile(final String file) {
        this.fs.setString(COSName.F, file);
    }
    
    public String getFileDos() {
        return this.fs.getString(COSName.DOS);
    }
    
    @Deprecated
    public void setFileDos(final String file) {
        this.fs.setString(COSName.DOS, file);
    }
    
    public String getFileMac() {
        return this.fs.getString(COSName.MAC);
    }
    
    @Deprecated
    public void setFileMac(final String file) {
        this.fs.setString(COSName.MAC, file);
    }
    
    public String getFileUnix() {
        return this.fs.getString(COSName.UNIX);
    }
    
    @Deprecated
    public void setFileUnix(final String file) {
        this.fs.setString(COSName.UNIX, file);
    }
    
    public void setVolatile(final boolean fileIsVolatile) {
        this.fs.setBoolean(COSName.V, fileIsVolatile);
    }
    
    public boolean isVolatile() {
        return this.fs.getBoolean(COSName.V, false);
    }
    
    public PDEmbeddedFile getEmbeddedFile() {
        final COSBase base = this.getObjectFromEFDictionary(COSName.F);
        if (base instanceof COSStream) {
            return new PDEmbeddedFile((COSStream)base);
        }
        return null;
    }
    
    public void setEmbeddedFile(final PDEmbeddedFile file) {
        COSDictionary ef = this.getEFDictionary();
        if (ef == null && file != null) {
            ef = new COSDictionary();
            this.fs.setItem(COSName.EF, ef);
        }
        if (ef != null) {
            ef.setItem(COSName.F, file);
        }
    }
    
    public PDEmbeddedFile getEmbeddedFileDos() {
        final COSBase base = this.getObjectFromEFDictionary(COSName.DOS);
        if (base instanceof COSStream) {
            return new PDEmbeddedFile((COSStream)base);
        }
        return null;
    }
    
    @Deprecated
    public void setEmbeddedFileDos(final PDEmbeddedFile file) {
        COSDictionary ef = this.getEFDictionary();
        if (ef == null && file != null) {
            ef = new COSDictionary();
            this.fs.setItem(COSName.EF, ef);
        }
        if (ef != null) {
            ef.setItem(COSName.DOS, file);
        }
    }
    
    public PDEmbeddedFile getEmbeddedFileMac() {
        final COSBase base = this.getObjectFromEFDictionary(COSName.MAC);
        if (base instanceof COSStream) {
            return new PDEmbeddedFile((COSStream)base);
        }
        return null;
    }
    
    @Deprecated
    public void setEmbeddedFileMac(final PDEmbeddedFile file) {
        COSDictionary ef = this.getEFDictionary();
        if (ef == null && file != null) {
            ef = new COSDictionary();
            this.fs.setItem(COSName.EF, ef);
        }
        if (ef != null) {
            ef.setItem(COSName.MAC, file);
        }
    }
    
    public PDEmbeddedFile getEmbeddedFileUnix() {
        final COSBase base = this.getObjectFromEFDictionary(COSName.UNIX);
        if (base instanceof COSStream) {
            return new PDEmbeddedFile((COSStream)base);
        }
        return null;
    }
    
    @Deprecated
    public void setEmbeddedFileUnix(final PDEmbeddedFile file) {
        COSDictionary ef = this.getEFDictionary();
        if (ef == null && file != null) {
            ef = new COSDictionary();
            this.fs.setItem(COSName.EF, ef);
        }
        if (ef != null) {
            ef.setItem(COSName.UNIX, file);
        }
    }
    
    public PDEmbeddedFile getEmbeddedFileUnicode() {
        final COSBase base = this.getObjectFromEFDictionary(COSName.UF);
        if (base instanceof COSStream) {
            return new PDEmbeddedFile((COSStream)base);
        }
        return null;
    }
    
    public void setEmbeddedFileUnicode(final PDEmbeddedFile file) {
        COSDictionary ef = this.getEFDictionary();
        if (ef == null && file != null) {
            ef = new COSDictionary();
            this.fs.setItem(COSName.EF, ef);
        }
        if (ef != null) {
            ef.setItem(COSName.UF, file);
        }
    }
    
    public void setFileDescription(final String description) {
        this.fs.setString(COSName.DESC, description);
    }
    
    public String getFileDescription() {
        return this.fs.getString(COSName.DESC);
    }
}
