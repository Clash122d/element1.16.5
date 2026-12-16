// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.fdf;

import java.io.BufferedWriter;
import java.io.OutputStreamWriter;
import org.apache.pdfbox.pdfwriter.COSWriter;
import java.io.OutputStream;
import java.io.FileOutputStream;
import org.apache.pdfbox.util.XMLUtil;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.File;
import org.apache.pdfbox.pdfparser.FDFParser;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.cos.COSName;
import java.io.Writer;
import org.w3c.dom.Element;
import java.io.IOException;
import org.w3c.dom.Document;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSDocument;
import java.io.Closeable;

public class FDFDocument implements Closeable
{
    private COSDocument document;
    
    public FDFDocument() {
        (this.document = new COSDocument()).setVersion(1.2f);
        this.document.setTrailer(new COSDictionary());
        final FDFCatalog catalog = new FDFCatalog();
        this.setCatalog(catalog);
    }
    
    public FDFDocument(final COSDocument doc) {
        this.document = doc;
    }
    
    public FDFDocument(final Document doc) throws IOException {
        this();
        final Element xfdf = doc.getDocumentElement();
        if (!xfdf.getNodeName().equals("xfdf")) {
            throw new IOException("Error while importing xfdf document, root should be 'xfdf' and not '" + xfdf.getNodeName() + "'");
        }
        final FDFCatalog cat = new FDFCatalog(xfdf);
        this.setCatalog(cat);
    }
    
    public void writeXML(final Writer output) throws IOException {
        output.write("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        output.write("<xfdf xmlns=\"http://ns.adobe.com/xfdf/\" xml:space=\"preserve\">\n");
        this.getCatalog().writeXML(output);
        output.write("</xfdf>\n");
    }
    
    public COSDocument getDocument() {
        return this.document;
    }
    
    public FDFCatalog getCatalog() {
        FDFCatalog retval = null;
        final COSDictionary trailer = this.document.getTrailer();
        final COSDictionary root = trailer.getCOSDictionary(COSName.ROOT);
        if (root == null) {
            retval = new FDFCatalog();
            this.setCatalog(retval);
        }
        else {
            retval = new FDFCatalog(root);
        }
        return retval;
    }
    
    public void setCatalog(final FDFCatalog cat) {
        final COSDictionary trailer = this.document.getTrailer();
        trailer.setItem(COSName.ROOT, cat);
    }
    
    public static FDFDocument load(final String filename) throws IOException {
        final FDFParser parser = new FDFParser(filename);
        parser.parse();
        return new FDFDocument(parser.getDocument());
    }
    
    public static FDFDocument load(final File file) throws IOException {
        final FDFParser parser = new FDFParser(file);
        parser.parse();
        return new FDFDocument(parser.getDocument());
    }
    
    public static FDFDocument load(final InputStream input) throws IOException {
        final FDFParser parser = new FDFParser(input);
        parser.parse();
        return new FDFDocument(parser.getDocument());
    }
    
    public static FDFDocument loadXFDF(final String filename) throws IOException {
        return loadXFDF(new BufferedInputStream(new FileInputStream(filename)));
    }
    
    public static FDFDocument loadXFDF(final File file) throws IOException {
        return loadXFDF(new BufferedInputStream(new FileInputStream(file)));
    }
    
    public static FDFDocument loadXFDF(final InputStream input) throws IOException {
        return new FDFDocument(XMLUtil.parse(input));
    }
    
    public void save(final File fileName) throws IOException {
        this.save(new FileOutputStream(fileName));
    }
    
    public void save(final String fileName) throws IOException {
        this.save(new FileOutputStream(fileName));
    }
    
    public void save(final OutputStream output) throws IOException {
        COSWriter writer = null;
        try {
            writer = new COSWriter(output);
            writer.write(this);
            writer.close();
        }
        finally {
            if (writer != null) {
                writer.close();
            }
        }
    }
    
    public void saveXFDF(final File fileName) throws IOException {
        this.saveXFDF(new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileName), "UTF-8")));
    }
    
    public void saveXFDF(final String fileName) throws IOException {
        this.saveXFDF(new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileName), "UTF-8")));
    }
    
    public void saveXFDF(final Writer output) throws IOException {
        try {
            this.writeXML(output);
        }
        finally {
            if (output != null) {
                output.close();
            }
        }
    }
    
    @Override
    public void close() throws IOException {
        this.document.close();
    }
}
