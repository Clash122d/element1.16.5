// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.apps.svgpp;

import java.util.Iterator;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import org.apache.batik.transcoder.TranscoderOutput;
import java.io.FileWriter;
import java.io.Reader;
import org.apache.batik.transcoder.TranscoderInput;
import java.io.FileReader;
import org.apache.batik.transcoder.svg2svg.SVGTranscoder;
import java.util.HashMap;
import org.apache.batik.transcoder.Transcoder;
import java.util.Map;
import org.apache.batik.i18n.LocalizableSupport;

public class Main
{
    public static final String BUNDLE_CLASSNAME = "org.apache.batik.apps.svgpp.resources.Messages";
    protected static LocalizableSupport localizableSupport;
    protected String[] arguments;
    protected int index;
    protected Map handlers;
    protected Transcoder transcoder;
    
    public static void main(final String[] args) {
        new Main(args).run();
    }
    
    public Main(final String[] args) {
        (this.handlers = new HashMap()).put("-doctype", new DoctypeHandler());
        this.handlers.put("-doc-width", new DocWidthHandler());
        this.handlers.put("-newline", new NewlineHandler());
        this.handlers.put("-public-id", new PublicIdHandler());
        this.handlers.put("-no-format", new NoFormatHandler());
        this.handlers.put("-system-id", new SystemIdHandler());
        this.handlers.put("-tab-width", new TabWidthHandler());
        this.handlers.put("-xml-decl", new XMLDeclHandler());
        this.transcoder = new SVGTranscoder();
        this.arguments = args;
    }
    
    public void run() {
        if (this.arguments.length == 0) {
            this.printUsage();
            return;
        }
        Label_0013: {
            break Label_0013;
            try {
                while (true) {
                    final OptionHandler oh = this.handlers.get(this.arguments[this.index]);
                    if (oh == null) {
                        break;
                    }
                    oh.handleOption();
                }
                final TranscoderInput in = new TranscoderInput(new FileReader(this.arguments[this.index++]));
                TranscoderOutput out;
                if (this.index < this.arguments.length) {
                    out = new TranscoderOutput(new FileWriter(this.arguments[this.index]));
                }
                else {
                    out = new TranscoderOutput(new OutputStreamWriter(System.out));
                }
                this.transcoder.transcode(in, out);
            }
            catch (final Exception e) {
                e.printStackTrace();
                this.printUsage();
            }
        }
    }
    
    protected void printUsage() {
        this.printHeader();
        System.out.println(Main.localizableSupport.formatMessage("syntax", null));
        System.out.println();
        System.out.println(Main.localizableSupport.formatMessage("options", null));
        for (final Object o : this.handlers.keySet()) {
            final String s = (String)o;
            System.out.println(this.handlers.get(s).getDescription());
        }
    }
    
    protected void printHeader() {
        System.out.println(Main.localizableSupport.formatMessage("header", null));
    }
    
    static {
        Main.localizableSupport = new LocalizableSupport("org.apache.batik.apps.svgpp.resources.Messages", Main.class.getClassLoader());
    }
    
    protected class DoctypeHandler implements OptionHandler
    {
        protected final Map values;
        
        protected DoctypeHandler() {
            (this.values = new HashMap(6)).put("remove", SVGTranscoder.VALUE_DOCTYPE_REMOVE);
            this.values.put("change", SVGTranscoder.VALUE_DOCTYPE_CHANGE);
        }
        
        @Override
        public void handleOption() {
            final Main this$0 = Main.this;
            ++this$0.index;
            if (Main.this.index >= Main.this.arguments.length) {
                throw new IllegalArgumentException();
            }
            final Object val = this.values.get(Main.this.arguments[Main.this.index++]);
            if (val == null) {
                throw new IllegalArgumentException();
            }
            Main.this.transcoder.addTranscodingHint(SVGTranscoder.KEY_DOCTYPE, val);
        }
        
        @Override
        public String getDescription() {
            return Main.localizableSupport.formatMessage("doctype.description", null);
        }
    }
    
    protected class NewlineHandler implements OptionHandler
    {
        protected final Map values;
        
        protected NewlineHandler() {
            (this.values = new HashMap(6)).put("cr", SVGTranscoder.VALUE_NEWLINE_CR);
            this.values.put("cr-lf", SVGTranscoder.VALUE_NEWLINE_CR_LF);
            this.values.put("lf", SVGTranscoder.VALUE_NEWLINE_LF);
        }
        
        @Override
        public void handleOption() {
            final Main this$0 = Main.this;
            ++this$0.index;
            if (Main.this.index >= Main.this.arguments.length) {
                throw new IllegalArgumentException();
            }
            final Object val = this.values.get(Main.this.arguments[Main.this.index++]);
            if (val == null) {
                throw new IllegalArgumentException();
            }
            Main.this.transcoder.addTranscodingHint(SVGTranscoder.KEY_NEWLINE, val);
        }
        
        @Override
        public String getDescription() {
            return Main.localizableSupport.formatMessage("newline.description", null);
        }
    }
    
    protected class NoFormatHandler implements OptionHandler
    {
        @Override
        public void handleOption() {
            final Main this$0 = Main.this;
            ++this$0.index;
            Main.this.transcoder.addTranscodingHint(SVGTranscoder.KEY_FORMAT, Boolean.FALSE);
        }
        
        @Override
        public String getDescription() {
            return Main.localizableSupport.formatMessage("no-format.description", null);
        }
    }
    
    protected class PublicIdHandler implements OptionHandler
    {
        @Override
        public void handleOption() {
            final Main this$0 = Main.this;
            ++this$0.index;
            if (Main.this.index >= Main.this.arguments.length) {
                throw new IllegalArgumentException();
            }
            final String s = Main.this.arguments[Main.this.index++];
            Main.this.transcoder.addTranscodingHint(SVGTranscoder.KEY_PUBLIC_ID, s);
        }
        
        @Override
        public String getDescription() {
            return Main.localizableSupport.formatMessage("public-id.description", null);
        }
    }
    
    protected class SystemIdHandler implements OptionHandler
    {
        @Override
        public void handleOption() {
            final Main this$0 = Main.this;
            ++this$0.index;
            if (Main.this.index >= Main.this.arguments.length) {
                throw new IllegalArgumentException();
            }
            final String s = Main.this.arguments[Main.this.index++];
            Main.this.transcoder.addTranscodingHint(SVGTranscoder.KEY_SYSTEM_ID, s);
        }
        
        @Override
        public String getDescription() {
            return Main.localizableSupport.formatMessage("system-id.description", null);
        }
    }
    
    protected class XMLDeclHandler implements OptionHandler
    {
        @Override
        public void handleOption() {
            final Main this$0 = Main.this;
            ++this$0.index;
            if (Main.this.index >= Main.this.arguments.length) {
                throw new IllegalArgumentException();
            }
            final String s = Main.this.arguments[Main.this.index++];
            Main.this.transcoder.addTranscodingHint(SVGTranscoder.KEY_XML_DECLARATION, s);
        }
        
        @Override
        public String getDescription() {
            return Main.localizableSupport.formatMessage("xml-decl.description", null);
        }
    }
    
    protected class TabWidthHandler implements OptionHandler
    {
        @Override
        public void handleOption() {
            final Main this$0 = Main.this;
            ++this$0.index;
            if (Main.this.index >= Main.this.arguments.length) {
                throw new IllegalArgumentException();
            }
            Main.this.transcoder.addTranscodingHint(SVGTranscoder.KEY_TABULATION_WIDTH, Integer.valueOf(Main.this.arguments[Main.this.index++]));
        }
        
        @Override
        public String getDescription() {
            return Main.localizableSupport.formatMessage("tab-width.description", null);
        }
    }
    
    protected class DocWidthHandler implements OptionHandler
    {
        @Override
        public void handleOption() {
            final Main this$0 = Main.this;
            ++this$0.index;
            if (Main.this.index >= Main.this.arguments.length) {
                throw new IllegalArgumentException();
            }
            Main.this.transcoder.addTranscodingHint(SVGTranscoder.KEY_DOCUMENT_WIDTH, Integer.valueOf(Main.this.arguments[Main.this.index++]));
        }
        
        @Override
        public String getDescription() {
            return Main.localizableSupport.formatMessage("doc-width.description", null);
        }
    }
    
    protected interface OptionHandler
    {
        void handleOption();
        
        String getDescription();
    }
}
