// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.apps.rasterizer;

import java.util.StringTokenizer;
import org.apache.batik.parser.ParseException;
import org.apache.batik.parser.ClockHandler;
import org.apache.batik.parser.ClockParser;
import java.awt.Color;
import java.awt.geom.Rectangle2D;
import java.util.HashMap;
import org.apache.batik.transcoder.Transcoder;
import java.util.Iterator;
import java.io.FileFilter;
import java.io.File;
import org.apache.batik.util.ApplicationSecurityEnforcer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Main implements SVGConverterController
{
    public static final String RASTERIZER_SECURITY_POLICY = "org/apache/batik/apps/rasterizer/resources/rasterizer.policy";
    public static String USAGE;
    public static String CL_OPTION_OUTPUT;
    public static String CL_OPTION_OUTPUT_DESCRIPTION;
    public static String CL_OPTION_MIME_TYPE;
    public static String CL_OPTION_MIME_TYPE_DESCRIPTION;
    public static String CL_OPTION_WIDTH;
    public static String CL_OPTION_WIDTH_DESCRIPTION;
    public static String CL_OPTION_HEIGHT;
    public static String CL_OPTION_HEIGHT_DESCRIPTION;
    public static String CL_OPTION_MAX_WIDTH;
    public static String CL_OPTION_MAX_WIDTH_DESCRIPTION;
    public static String CL_OPTION_MAX_HEIGHT;
    public static String CL_OPTION_MAX_HEIGHT_DESCRIPTION;
    public static String CL_OPTION_AOI;
    public static String CL_OPTION_AOI_DESCRIPTION;
    public static String CL_OPTION_BACKGROUND_COLOR;
    public static String CL_OPTION_BACKGROUND_COLOR_DESCRIPTION;
    public static String CL_OPTION_MEDIA_TYPE;
    public static String CL_OPTION_MEDIA_TYPE_DESCRIPTION;
    public static String CL_OPTION_DEFAULT_FONT_FAMILY;
    public static String CL_OPTION_DEFAULT_FONT_FAMILY_DESCRIPTION;
    public static String CL_OPTION_ALTERNATE_STYLESHEET;
    public static String CL_OPTION_ALTERNATE_STYLESHEET_DESCRIPTION;
    public static String CL_OPTION_VALIDATE;
    public static String CL_OPTION_VALIDATE_DESCRIPTION;
    public static String CL_OPTION_ONLOAD;
    public static String CL_OPTION_ONLOAD_DESCRIPTION;
    public static String CL_OPTION_SNAPSHOT_TIME;
    public static String CL_OPTION_SNAPSHOT_TIME_DESCRIPTION;
    public static String CL_OPTION_LANGUAGE;
    public static String CL_OPTION_LANGUAGE_DESCRIPTION;
    public static String CL_OPTION_USER_STYLESHEET;
    public static String CL_OPTION_USER_STYLESHEET_DESCRIPTION;
    public static String CL_OPTION_DPI;
    public static String CL_OPTION_DPI_DESCRIPTION;
    public static String CL_OPTION_QUALITY;
    public static String CL_OPTION_QUALITY_DESCRIPTION;
    public static String CL_OPTION_INDEXED;
    public static String CL_OPTION_INDEXED_DESCRIPTION;
    public static String CL_OPTION_ALLOWED_SCRIPTS;
    public static String CL_OPTION_ALLOWED_SCRIPTS_DESCRIPTION;
    public static String CL_OPTION_CONSTRAIN_SCRIPT_ORIGIN;
    public static String CL_OPTION_CONSTRAIN_SCRIPT_ORIGIN_DESCRIPTION;
    public static String CL_OPTION_BLOCK_EXTERNAL_RESOURCES;
    public static String CL_OPTION_BLOCK_EXTERNAL_RESOURCES_DESCRIPTION;
    public static String CL_OPTION_SECURITY_OFF;
    public static String CL_OPTION_SECURITY_OFF_DESCRIPTION;
    protected static Map optionMap;
    protected static Map mimeTypeMap;
    protected List args;
    public static final String ERROR_NOT_ENOUGH_OPTION_VALUES = "Main.error.not.enough.option.values";
    public static final String ERROR_ILLEGAL_ARGUMENT = "Main.error.illegal.argument";
    public static final String ERROR_WHILE_CONVERTING_FILES = "Main.error.while.converting.files";
    public static final String MESSAGE_ABOUT_TO_TRANSCODE = "Main.message.about.to.transcode";
    public static final String MESSAGE_ABOUT_TO_TRANSCODE_SOURCE = "Main.message.about.to.transcode.source";
    public static final String MESSAGE_CONVERSION_FAILED = "Main.message.conversion.failed";
    public static final String MESSAGE_CONVERSION_SUCCESS = "Main.message.conversion.success";
    
    public Main(final String[] args) {
        this.args = new ArrayList();
        for (final String arg : args) {
            this.args.add(arg);
        }
    }
    
    protected void error(final String errorCode, final Object[] errorArgs) {
        System.err.println(Messages.formatMessage(errorCode, errorArgs));
    }
    
    public void execute() {
        final SVGConverter c = new SVGConverter(this);
        final List sources = new ArrayList();
        for (int nArgs = this.args.size(), i = 0; i < nArgs; ++i) {
            final String v = this.args.get(i);
            final OptionHandler optionHandler = Main.optionMap.get(v);
            if (optionHandler == null) {
                sources.add(v);
            }
            else {
                final int nOptionArgs = optionHandler.getOptionValuesLength();
                if (i + nOptionArgs >= nArgs) {
                    this.error("Main.error.not.enough.option.values", new Object[] { v, optionHandler.getOptionDescription() });
                    return;
                }
                final String[] optionValues = new String[nOptionArgs];
                for (int j = 0; j < nOptionArgs; ++j) {
                    optionValues[j] = this.args.get(1 + i + j);
                }
                i += nOptionArgs;
                try {
                    optionHandler.handleOption(optionValues, c);
                }
                catch (final IllegalArgumentException e) {
                    e.printStackTrace();
                    this.error("Main.error.illegal.argument", new Object[] { v, optionHandler.getOptionDescription(), this.toString(optionValues) });
                    return;
                }
            }
        }
        final ApplicationSecurityEnforcer securityEnforcer = new ApplicationSecurityEnforcer(this.getClass(), "org/apache/batik/apps/rasterizer/resources/rasterizer.policy");
        securityEnforcer.enforceSecurity(!c.getSecurityOff());
        final String[] expandedSources = this.expandSources(sources);
        c.setSources(expandedSources);
        this.validateConverterConfig(c);
        if (expandedSources == null || expandedSources.length < 1) {
            System.out.println(Main.USAGE);
            System.out.flush();
            securityEnforcer.enforceSecurity(false);
            return;
        }
        try {
            c.execute();
        }
        catch (final SVGConverterException e2) {
            this.error("Main.error.while.converting.files", new Object[] { e2.getMessage() });
        }
        finally {
            System.out.flush();
            securityEnforcer.enforceSecurity(false);
        }
    }
    
    protected String toString(final String[] v) {
        final StringBuffer sb = new StringBuffer();
        for (int n = (v != null) ? v.length : 0, i = 0; i < n; ++i) {
            sb.append(v[i]);
            sb.append(' ');
        }
        return sb.toString();
    }
    
    public void validateConverterConfig(final SVGConverter c) {
    }
    
    protected String[] expandSources(final List sources) {
        final List expandedSources = new ArrayList();
        for (final Object source : sources) {
            final String v = (String)source;
            final File f = new File(v);
            if (f.exists() && f.isDirectory()) {
                final File[] listFiles;
                final File[] fl = listFiles = f.listFiles(new SVGConverter.SVGFileFilter());
                for (final File aFl : listFiles) {
                    expandedSources.add(aFl.getPath());
                }
            }
            else {
                expandedSources.add(v);
            }
        }
        final String[] s = new String[expandedSources.size()];
        expandedSources.toArray(s);
        return s;
    }
    
    public static void main(final String[] args) {
        new Main(args).execute();
        System.exit(0);
    }
    
    @Override
    public boolean proceedWithComputedTask(final Transcoder transcoder, final Map hints, final List sources, final List dest) {
        System.out.println(Messages.formatMessage("Main.message.about.to.transcode", new Object[] { "" + sources.size() }));
        return true;
    }
    
    @Override
    public boolean proceedWithSourceTranscoding(final SVGConverterSource source, final File dest) {
        System.out.print(Messages.formatMessage("Main.message.about.to.transcode.source", new Object[] { source.toString(), dest.toString() }));
        return true;
    }
    
    @Override
    public boolean proceedOnSourceTranscodingFailure(final SVGConverterSource source, final File dest, final String errorCode) {
        System.out.println(Messages.formatMessage("Main.message.conversion.failed", new Object[] { errorCode }));
        return true;
    }
    
    @Override
    public void onSourceTranscodingSuccess(final SVGConverterSource source, final File dest) {
        System.out.println(Messages.formatMessage("Main.message.conversion.success", null));
    }
    
    static {
        Main.USAGE = Messages.formatMessage("Main.usage", null);
        Main.CL_OPTION_OUTPUT = Messages.get("Main.cl.option.output", "-d");
        Main.CL_OPTION_OUTPUT_DESCRIPTION = Messages.get("Main.cl.option.output.description", "No description");
        Main.CL_OPTION_MIME_TYPE = Messages.get("Main.cl.option.mime.type", "-m");
        Main.CL_OPTION_MIME_TYPE_DESCRIPTION = Messages.get("Main.cl.option.mime.type.description", "No description");
        Main.CL_OPTION_WIDTH = Messages.get("Main.cl.option.width", "-w");
        Main.CL_OPTION_WIDTH_DESCRIPTION = Messages.get("Main.cl.option.width.description", "No description");
        Main.CL_OPTION_HEIGHT = Messages.get("Main.cl.option.height", "-h");
        Main.CL_OPTION_HEIGHT_DESCRIPTION = Messages.get("Main.cl.option.height.description", "No description");
        Main.CL_OPTION_MAX_WIDTH = Messages.get("Main.cl.option.max.width", "-maxw");
        Main.CL_OPTION_MAX_WIDTH_DESCRIPTION = Messages.get("Main.cl.option.max.width.description", "No description");
        Main.CL_OPTION_MAX_HEIGHT = Messages.get("Main.cl.option.max.height", "-maxh");
        Main.CL_OPTION_MAX_HEIGHT_DESCRIPTION = Messages.get("Main.cl.option.max.height.description", "No description");
        Main.CL_OPTION_AOI = Messages.get("Main.cl.option.aoi", "-a");
        Main.CL_OPTION_AOI_DESCRIPTION = Messages.get("Main.cl.option.aoi.description", "No description");
        Main.CL_OPTION_BACKGROUND_COLOR = Messages.get("Main.cl.option.background.color", "-bg");
        Main.CL_OPTION_BACKGROUND_COLOR_DESCRIPTION = Messages.get("Main.cl.option.background.color.description", "No description");
        Main.CL_OPTION_MEDIA_TYPE = Messages.get("Main.cl.option.media.type", "-cssMedia");
        Main.CL_OPTION_MEDIA_TYPE_DESCRIPTION = Messages.get("Main.cl.option.media.type.description", "No description");
        Main.CL_OPTION_DEFAULT_FONT_FAMILY = Messages.get("Main.cl.option.default.font.family", "-font-family");
        Main.CL_OPTION_DEFAULT_FONT_FAMILY_DESCRIPTION = Messages.get("Main.cl.option.default.font.family.description", "No description");
        Main.CL_OPTION_ALTERNATE_STYLESHEET = Messages.get("Main.cl.option.alternate.stylesheet", "-cssAlternate");
        Main.CL_OPTION_ALTERNATE_STYLESHEET_DESCRIPTION = Messages.get("Main.cl.option.alternate.stylesheet.description", "No description");
        Main.CL_OPTION_VALIDATE = Messages.get("Main.cl.option.validate", "-validate");
        Main.CL_OPTION_VALIDATE_DESCRIPTION = Messages.get("Main.cl.option.validate.description", "No description");
        Main.CL_OPTION_ONLOAD = Messages.get("Main.cl.option.onload", "-onload");
        Main.CL_OPTION_ONLOAD_DESCRIPTION = Messages.get("Main.cl.option.onload.description", "No description");
        Main.CL_OPTION_SNAPSHOT_TIME = Messages.get("Main.cl.option.snapshot.time", "-snapshotTime");
        Main.CL_OPTION_SNAPSHOT_TIME_DESCRIPTION = Messages.get("Main.cl.option.snapshot.time.description", "No description");
        Main.CL_OPTION_LANGUAGE = Messages.get("Main.cl.option.language", "-lang");
        Main.CL_OPTION_LANGUAGE_DESCRIPTION = Messages.get("Main.cl.option.language.description", "No description");
        Main.CL_OPTION_USER_STYLESHEET = Messages.get("Main.cl.option.user.stylesheet", "-cssUser");
        Main.CL_OPTION_USER_STYLESHEET_DESCRIPTION = Messages.get("Main.cl.option.user.stylesheet.description", "No description");
        Main.CL_OPTION_DPI = Messages.get("Main.cl.option.dpi", "-dpi");
        Main.CL_OPTION_DPI_DESCRIPTION = Messages.get("Main.cl.option.dpi.description", "No description");
        Main.CL_OPTION_QUALITY = Messages.get("Main.cl.option.quality", "-q");
        Main.CL_OPTION_QUALITY_DESCRIPTION = Messages.get("Main.cl.option.quality.description", "No description");
        Main.CL_OPTION_INDEXED = Messages.get("Main.cl.option.indexed", "-indexed");
        Main.CL_OPTION_INDEXED_DESCRIPTION = Messages.get("Main.cl.option.indexed.description", "No description");
        Main.CL_OPTION_ALLOWED_SCRIPTS = Messages.get("Main.cl.option.allowed.scripts", "-scripts");
        Main.CL_OPTION_ALLOWED_SCRIPTS_DESCRIPTION = Messages.get("Main.cl.option.allowed.scripts.description", "No description");
        Main.CL_OPTION_CONSTRAIN_SCRIPT_ORIGIN = Messages.get("Main.cl.option.constrain.script.origin", "-anyScriptOrigin");
        Main.CL_OPTION_CONSTRAIN_SCRIPT_ORIGIN_DESCRIPTION = Messages.get("Main.cl.option.constrain.script.origin.description", "No description");
        Main.CL_OPTION_BLOCK_EXTERNAL_RESOURCES = Messages.get("Main.cl.option.block.external.resources", "-blockExternalResources");
        Main.CL_OPTION_BLOCK_EXTERNAL_RESOURCES_DESCRIPTION = Messages.get("Main.cl.option.block.external.resources.description", "No description");
        Main.CL_OPTION_SECURITY_OFF = Messages.get("Main.cl.option.security.off", "-scriptSecurityOff");
        Main.CL_OPTION_SECURITY_OFF_DESCRIPTION = Messages.get("Main.cl.option.security.off.description", "No description");
        Main.optionMap = new HashMap();
        (Main.mimeTypeMap = new HashMap()).put("image/jpg", DestinationType.JPEG);
        Main.mimeTypeMap.put("image/jpeg", DestinationType.JPEG);
        Main.mimeTypeMap.put("image/jpe", DestinationType.JPEG);
        Main.mimeTypeMap.put("image/png", DestinationType.PNG);
        Main.mimeTypeMap.put("application/pdf", DestinationType.PDF);
        Main.mimeTypeMap.put("image/tiff", DestinationType.TIFF);
        Main.optionMap.put(Main.CL_OPTION_OUTPUT, new SingleValueOptionHandler() {
            @Override
            public void handleOption(final String optionValue, final SVGConverter c) {
                c.setDst(new File(optionValue));
            }
            
            @Override
            public String getOptionDescription() {
                return Main.CL_OPTION_OUTPUT_DESCRIPTION;
            }
        });
        Main.optionMap.put(Main.CL_OPTION_MIME_TYPE, new SingleValueOptionHandler() {
            @Override
            public void handleOption(final String optionValue, final SVGConverter c) {
                final DestinationType dstType = Main.mimeTypeMap.get(optionValue);
                if (dstType == null) {
                    throw new IllegalArgumentException();
                }
                c.setDestinationType(dstType);
            }
            
            @Override
            public String getOptionDescription() {
                return Main.CL_OPTION_MIME_TYPE_DESCRIPTION;
            }
        });
        Main.optionMap.put(Main.CL_OPTION_WIDTH, new FloatOptionHandler() {
            @Override
            public void handleOption(final float optionValue, final SVGConverter c) {
                if (optionValue <= 0.0f) {
                    throw new IllegalArgumentException();
                }
                c.setWidth(optionValue);
            }
            
            @Override
            public String getOptionDescription() {
                return Main.CL_OPTION_WIDTH_DESCRIPTION;
            }
        });
        Main.optionMap.put(Main.CL_OPTION_HEIGHT, new FloatOptionHandler() {
            @Override
            public void handleOption(final float optionValue, final SVGConverter c) {
                if (optionValue <= 0.0f) {
                    throw new IllegalArgumentException();
                }
                c.setHeight(optionValue);
            }
            
            @Override
            public String getOptionDescription() {
                return Main.CL_OPTION_HEIGHT_DESCRIPTION;
            }
        });
        Main.optionMap.put(Main.CL_OPTION_MAX_WIDTH, new FloatOptionHandler() {
            @Override
            public void handleOption(final float optionValue, final SVGConverter c) {
                if (optionValue <= 0.0f) {
                    throw new IllegalArgumentException();
                }
                c.setMaxWidth(optionValue);
            }
            
            @Override
            public String getOptionDescription() {
                return Main.CL_OPTION_MAX_WIDTH_DESCRIPTION;
            }
        });
        Main.optionMap.put(Main.CL_OPTION_MAX_HEIGHT, new FloatOptionHandler() {
            @Override
            public void handleOption(final float optionValue, final SVGConverter c) {
                if (optionValue <= 0.0f) {
                    throw new IllegalArgumentException();
                }
                c.setMaxHeight(optionValue);
            }
            
            @Override
            public String getOptionDescription() {
                return Main.CL_OPTION_MAX_HEIGHT_DESCRIPTION;
            }
        });
        Main.optionMap.put(Main.CL_OPTION_AOI, new RectangleOptionHandler() {
            @Override
            public void handleOption(final Rectangle2D optionValue, final SVGConverter c) {
                c.setArea(optionValue);
            }
            
            @Override
            public String getOptionDescription() {
                return Main.CL_OPTION_AOI_DESCRIPTION;
            }
        });
        Main.optionMap.put(Main.CL_OPTION_BACKGROUND_COLOR, new ColorOptionHandler() {
            @Override
            public void handleOption(final Color optionValue, final SVGConverter c) {
                c.setBackgroundColor(optionValue);
            }
            
            @Override
            public String getOptionDescription() {
                return Main.CL_OPTION_BACKGROUND_COLOR_DESCRIPTION;
            }
        });
        Main.optionMap.put(Main.CL_OPTION_MEDIA_TYPE, new SingleValueOptionHandler() {
            @Override
            public void handleOption(final String optionValue, final SVGConverter c) {
                c.setMediaType(optionValue);
            }
            
            @Override
            public String getOptionDescription() {
                return Main.CL_OPTION_MEDIA_TYPE_DESCRIPTION;
            }
        });
        Main.optionMap.put(Main.CL_OPTION_DEFAULT_FONT_FAMILY, new SingleValueOptionHandler() {
            @Override
            public void handleOption(final String optionValue, final SVGConverter c) {
                c.setDefaultFontFamily(optionValue);
            }
            
            @Override
            public String getOptionDescription() {
                return Main.CL_OPTION_DEFAULT_FONT_FAMILY_DESCRIPTION;
            }
        });
        Main.optionMap.put(Main.CL_OPTION_ALTERNATE_STYLESHEET, new SingleValueOptionHandler() {
            @Override
            public void handleOption(final String optionValue, final SVGConverter c) {
                c.setAlternateStylesheet(optionValue);
            }
            
            @Override
            public String getOptionDescription() {
                return Main.CL_OPTION_ALTERNATE_STYLESHEET_DESCRIPTION;
            }
        });
        Main.optionMap.put(Main.CL_OPTION_USER_STYLESHEET, new SingleValueOptionHandler() {
            @Override
            public void handleOption(final String optionValue, final SVGConverter c) {
                c.setUserStylesheet(optionValue);
            }
            
            @Override
            public String getOptionDescription() {
                return Main.CL_OPTION_USER_STYLESHEET_DESCRIPTION;
            }
        });
        Main.optionMap.put(Main.CL_OPTION_LANGUAGE, new SingleValueOptionHandler() {
            @Override
            public void handleOption(final String optionValue, final SVGConverter c) {
                c.setLanguage(optionValue);
            }
            
            @Override
            public String getOptionDescription() {
                return Main.CL_OPTION_LANGUAGE_DESCRIPTION;
            }
        });
        Main.optionMap.put(Main.CL_OPTION_DPI, new FloatOptionHandler() {
            @Override
            public void handleOption(final float optionValue, final SVGConverter c) {
                if (optionValue <= 0.0f) {
                    throw new IllegalArgumentException();
                }
                c.setPixelUnitToMillimeter(2.54f / optionValue * 10.0f);
            }
            
            @Override
            public String getOptionDescription() {
                return Main.CL_OPTION_DPI_DESCRIPTION;
            }
        });
        Main.optionMap.put(Main.CL_OPTION_QUALITY, new FloatOptionHandler() {
            @Override
            public void handleOption(final float optionValue, final SVGConverter c) {
                if (optionValue <= 0.0f || optionValue >= 1.0f) {
                    throw new IllegalArgumentException();
                }
                c.setQuality(optionValue);
            }
            
            @Override
            public String getOptionDescription() {
                return Main.CL_OPTION_QUALITY_DESCRIPTION;
            }
        });
        Main.optionMap.put(Main.CL_OPTION_INDEXED, new FloatOptionHandler() {
            @Override
            public void handleOption(final float optionValue, final SVGConverter c) {
                if (optionValue != 1.0f && optionValue != 2.0f && optionValue != 4.0f && optionValue != 8.0f) {
                    throw new IllegalArgumentException();
                }
                c.setIndexed((int)optionValue);
            }
            
            @Override
            public String getOptionDescription() {
                return Main.CL_OPTION_INDEXED_DESCRIPTION;
            }
        });
        Main.optionMap.put(Main.CL_OPTION_VALIDATE, new NoValueOptionHandler() {
            @Override
            public void handleOption(final SVGConverter c) {
                c.setValidate(true);
            }
            
            @Override
            public String getOptionDescription() {
                return Main.CL_OPTION_VALIDATE_DESCRIPTION;
            }
        });
        Main.optionMap.put(Main.CL_OPTION_ONLOAD, new NoValueOptionHandler() {
            @Override
            public void handleOption(final SVGConverter c) {
                c.setExecuteOnload(true);
            }
            
            @Override
            public String getOptionDescription() {
                return Main.CL_OPTION_ONLOAD_DESCRIPTION;
            }
        });
        Main.optionMap.put(Main.CL_OPTION_SNAPSHOT_TIME, new TimeOptionHandler() {
            @Override
            public void handleOption(final float optionValue, final SVGConverter c) {
                c.setExecuteOnload(true);
                c.setSnapshotTime(optionValue);
            }
            
            @Override
            public String getOptionDescription() {
                return Main.CL_OPTION_SNAPSHOT_TIME_DESCRIPTION;
            }
        });
        Main.optionMap.put(Main.CL_OPTION_ALLOWED_SCRIPTS, new SingleValueOptionHandler() {
            @Override
            public void handleOption(final String optionValue, final SVGConverter c) {
                c.setAllowedScriptTypes(optionValue);
            }
            
            @Override
            public String getOptionDescription() {
                return Main.CL_OPTION_ALLOWED_SCRIPTS_DESCRIPTION;
            }
        });
        Main.optionMap.put(Main.CL_OPTION_CONSTRAIN_SCRIPT_ORIGIN, new NoValueOptionHandler() {
            @Override
            public void handleOption(final SVGConverter c) {
                c.setConstrainScriptOrigin(false);
            }
            
            @Override
            public String getOptionDescription() {
                return Main.CL_OPTION_CONSTRAIN_SCRIPT_ORIGIN_DESCRIPTION;
            }
        });
        Main.optionMap.put(Main.CL_OPTION_SECURITY_OFF, new NoValueOptionHandler() {
            @Override
            public void handleOption(final SVGConverter c) {
                c.setSecurityOff(true);
            }
            
            @Override
            public String getOptionDescription() {
                return Main.CL_OPTION_SECURITY_OFF_DESCRIPTION;
            }
        });
        Main.optionMap.put(Main.CL_OPTION_BLOCK_EXTERNAL_RESOURCES, new NoValueOptionHandler() {
            @Override
            public void handleOption(final SVGConverter c) {
                c.allowExternalResources = false;
            }
            
            @Override
            public String getOptionDescription() {
                return Main.CL_OPTION_BLOCK_EXTERNAL_RESOURCES_DESCRIPTION;
            }
        });
    }
    
    public abstract static class AbstractOptionHandler implements OptionHandler
    {
        @Override
        public void handleOption(final String[] optionValues, final SVGConverter c) {
            final int nOptions = (optionValues != null) ? optionValues.length : 0;
            if (nOptions != this.getOptionValuesLength()) {
                throw new IllegalArgumentException();
            }
            this.safeHandleOption(optionValues, c);
        }
        
        public abstract void safeHandleOption(final String[] p0, final SVGConverter p1);
    }
    
    public abstract static class NoValueOptionHandler extends AbstractOptionHandler
    {
        @Override
        public void safeHandleOption(final String[] optionValues, final SVGConverter c) {
            this.handleOption(c);
        }
        
        @Override
        public int getOptionValuesLength() {
            return 0;
        }
        
        public abstract void handleOption(final SVGConverter p0);
    }
    
    public abstract static class SingleValueOptionHandler extends AbstractOptionHandler
    {
        @Override
        public void safeHandleOption(final String[] optionValues, final SVGConverter c) {
            this.handleOption(optionValues[0], c);
        }
        
        @Override
        public int getOptionValuesLength() {
            return 1;
        }
        
        public abstract void handleOption(final String p0, final SVGConverter p1);
    }
    
    public abstract static class FloatOptionHandler extends SingleValueOptionHandler
    {
        @Override
        public void handleOption(final String optionValue, final SVGConverter c) {
            try {
                this.handleOption(Float.parseFloat(optionValue), c);
            }
            catch (final NumberFormatException e) {
                throw new IllegalArgumentException();
            }
        }
        
        public abstract void handleOption(final float p0, final SVGConverter p1);
    }
    
    public abstract static class TimeOptionHandler extends FloatOptionHandler
    {
        @Override
        public void handleOption(final String optionValue, final SVGConverter c) {
            try {
                final ClockParser p = new ClockParser(false);
                p.setClockHandler(new ClockHandler() {
                    @Override
                    public void clockValue(final float v) {
                        TimeOptionHandler.this.handleOption(v, c);
                    }
                });
                p.parse(optionValue);
            }
            catch (final ParseException e) {
                throw new IllegalArgumentException();
            }
        }
        
        @Override
        public abstract void handleOption(final float p0, final SVGConverter p1);
    }
    
    public abstract static class RectangleOptionHandler extends SingleValueOptionHandler
    {
        @Override
        public void handleOption(final String optionValue, final SVGConverter c) {
            final Rectangle2D r = this.parseRect(optionValue);
            if (r == null) {
                throw new IllegalArgumentException();
            }
            this.handleOption(r, c);
        }
        
        public abstract void handleOption(final Rectangle2D p0, final SVGConverter p1);
        
        public Rectangle2D.Float parseRect(String rectValue) {
            Rectangle2D.Float rect = null;
            if (rectValue != null) {
                if (!rectValue.toLowerCase().endsWith("f")) {
                    rectValue += "f";
                }
                final StringTokenizer st = new StringTokenizer(rectValue, ",");
                if (st.countTokens() == 4) {
                    final String xStr = st.nextToken();
                    final String yStr = st.nextToken();
                    final String wStr = st.nextToken();
                    final String hStr = st.nextToken();
                    float x = Float.NaN;
                    float y = Float.NaN;
                    float w = Float.NaN;
                    float h = Float.NaN;
                    try {
                        x = Float.parseFloat(xStr);
                        y = Float.parseFloat(yStr);
                        w = Float.parseFloat(wStr);
                        h = Float.parseFloat(hStr);
                    }
                    catch (final NumberFormatException ex) {}
                    if (!Float.isNaN(x) && !Float.isNaN(y) && !Float.isNaN(w) && w > 0.0f && !Float.isNaN(h) && h > 0.0f) {
                        rect = new Rectangle2D.Float(x, y, w, h);
                    }
                }
            }
            return rect;
        }
    }
    
    public abstract static class ColorOptionHandler extends SingleValueOptionHandler
    {
        @Override
        public void handleOption(final String optionValue, final SVGConverter c) {
            final Color color = this.parseARGB(optionValue);
            if (color == null) {
                throw new IllegalArgumentException();
            }
            this.handleOption(color, c);
        }
        
        public abstract void handleOption(final Color p0, final SVGConverter p1);
        
        public Color parseARGB(final String argbVal) {
            Color c = null;
            if (argbVal != null) {
                final StringTokenizer st = new StringTokenizer(argbVal, ".");
                if (st.countTokens() == 4) {
                    final String aStr = st.nextToken();
                    final String rStr = st.nextToken();
                    final String gStr = st.nextToken();
                    final String bStr = st.nextToken();
                    int a = -1;
                    int r = -1;
                    int g = -1;
                    int b = -1;
                    try {
                        a = Integer.parseInt(aStr);
                        r = Integer.parseInt(rStr);
                        g = Integer.parseInt(gStr);
                        b = Integer.parseInt(bStr);
                    }
                    catch (final NumberFormatException ex) {}
                    if (a >= 0 && a <= 255 && r >= 0 && r <= 255 && g >= 0 && g <= 255 && b >= 0 && b <= 255) {
                        c = new Color(r, g, b, a);
                    }
                }
            }
            return c;
        }
    }
    
    public interface OptionHandler
    {
        void handleOption(final String[] p0, final SVGConverter p1);
        
        int getOptionValuesLength();
        
        String getOptionDescription();
    }
}
