// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.cff;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.IOException;
import java.awt.geom.AffineTransform;
import org.apache.fontbox.encoding.StandardEncoding;
import java.util.Collection;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.List;
import java.awt.geom.Point2D;
import java.awt.geom.GeneralPath;
import org.apache.fontbox.type1.Type1CharStringReader;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class Type1CharString
{
    private static final Log LOG;
    private Type1CharStringReader font;
    private final String fontName;
    private final String glyphName;
    private GeneralPath path;
    private int width;
    private Point2D.Float leftSideBearing;
    private Point2D.Float current;
    private boolean isFlex;
    private final List<Point2D.Float> flexPoints;
    protected List<Object> type1Sequence;
    protected int commandCount;
    
    public Type1CharString(final Type1CharStringReader font, final String fontName, final String glyphName, final List<Object> sequence) {
        this(font, fontName, glyphName);
        this.type1Sequence = sequence;
    }
    
    protected Type1CharString(final Type1CharStringReader font, final String fontName, final String glyphName) {
        this.path = null;
        this.width = 0;
        this.leftSideBearing = null;
        this.current = null;
        this.isFlex = false;
        this.flexPoints = new ArrayList<Point2D.Float>();
        this.font = font;
        this.fontName = fontName;
        this.glyphName = glyphName;
        this.current = new Point2D.Float(0.0f, 0.0f);
    }
    
    public String getName() {
        return this.glyphName;
    }
    
    public Rectangle2D getBounds() {
        synchronized (Type1CharString.LOG) {
            if (this.path == null) {
                this.render();
            }
        }
        return this.path.getBounds2D();
    }
    
    public int getWidth() {
        synchronized (Type1CharString.LOG) {
            if (this.path == null) {
                this.render();
            }
        }
        return this.width;
    }
    
    public GeneralPath getPath() {
        synchronized (Type1CharString.LOG) {
            if (this.path == null) {
                this.render();
            }
        }
        return this.path;
    }
    
    public List<Object> getType1Sequence() {
        return this.type1Sequence;
    }
    
    private void render() {
        this.path = new GeneralPath();
        this.leftSideBearing = new Point2D.Float(0.0f, 0.0f);
        this.width = 0;
        final CharStringHandler handler = new CharStringHandler() {
            @Override
            public List<Number> handleCommand(final List<Number> numbers, final CharStringCommand command) {
                return Type1CharString.this.handleCommand(numbers, command);
            }
        };
        handler.handleSequence(this.type1Sequence);
    }
    
    private List<Number> handleCommand(final List<Number> numbers, final CharStringCommand command) {
        ++this.commandCount;
        final String name = CharStringCommand.TYPE1_VOCABULARY.get(command.getKey());
        if ("rmoveto".equals(name)) {
            if (numbers.size() >= 2) {
                if (this.isFlex) {
                    this.flexPoints.add(new Point2D.Float(numbers.get(0).floatValue(), numbers.get(1).floatValue()));
                }
                else {
                    this.rmoveTo(numbers.get(0), numbers.get(1));
                }
            }
        }
        else if ("vmoveto".equals(name)) {
            if (!numbers.isEmpty()) {
                if (this.isFlex) {
                    this.flexPoints.add(new Point2D.Float(0.0f, numbers.get(0).floatValue()));
                }
                else {
                    this.rmoveTo(0, numbers.get(0));
                }
            }
        }
        else if ("hmoveto".equals(name)) {
            if (!numbers.isEmpty()) {
                if (this.isFlex) {
                    this.flexPoints.add(new Point2D.Float(numbers.get(0).floatValue(), 0.0f));
                }
                else {
                    this.rmoveTo(numbers.get(0), 0);
                }
            }
        }
        else if ("rlineto".equals(name)) {
            if (numbers.size() >= 2) {
                this.rlineTo(numbers.get(0), numbers.get(1));
            }
        }
        else if ("hlineto".equals(name)) {
            if (!numbers.isEmpty()) {
                this.rlineTo(numbers.get(0), 0);
            }
        }
        else if ("vlineto".equals(name)) {
            if (!numbers.isEmpty()) {
                this.rlineTo(0, numbers.get(0));
            }
        }
        else if ("rrcurveto".equals(name)) {
            if (numbers.size() >= 6) {
                this.rrcurveTo(numbers.get(0), numbers.get(1), numbers.get(2), numbers.get(3), numbers.get(4), numbers.get(5));
            }
        }
        else if ("closepath".equals(name)) {
            this.closepath();
        }
        else if ("sbw".equals(name)) {
            if (numbers.size() >= 3) {
                this.leftSideBearing = new Point2D.Float(numbers.get(0).floatValue(), numbers.get(1).floatValue());
                this.width = numbers.get(2).intValue();
                this.current.setLocation(this.leftSideBearing);
            }
        }
        else if ("hsbw".equals(name)) {
            if (numbers.size() >= 2) {
                this.leftSideBearing = new Point2D.Float(numbers.get(0).floatValue(), 0.0f);
                this.width = numbers.get(1).intValue();
                this.current.setLocation(this.leftSideBearing);
            }
        }
        else if ("vhcurveto".equals(name)) {
            if (numbers.size() >= 4) {
                this.rrcurveTo(0, numbers.get(0), numbers.get(1), numbers.get(2), numbers.get(3), 0);
            }
        }
        else if ("hvcurveto".equals(name)) {
            if (numbers.size() >= 4) {
                this.rrcurveTo(numbers.get(0), 0, numbers.get(1), numbers.get(2), 0, numbers.get(3));
            }
        }
        else if ("seac".equals(name)) {
            if (numbers.size() >= 5) {
                this.seac(numbers.get(0), numbers.get(1), numbers.get(2), numbers.get(3), numbers.get(4));
            }
        }
        else if ("setcurrentpoint".equals(name)) {
            if (numbers.size() >= 2) {
                this.setcurrentpoint(numbers.get(0), numbers.get(1));
            }
        }
        else if ("callothersubr".equals(name)) {
            if (!numbers.isEmpty()) {
                this.callothersubr(numbers.get(0).intValue());
            }
        }
        else {
            if ("div".equals(name)) {
                final float b = numbers.get(numbers.size() - 1).floatValue();
                final float a = numbers.get(numbers.size() - 2).floatValue();
                final float result = a / b;
                final List<Number> list = new ArrayList<Number>(numbers);
                list.remove(list.size() - 1);
                list.remove(list.size() - 1);
                list.add(result);
                return list;
            }
            if (!"hstem".equals(name) && !"vstem".equals(name) && !"hstem3".equals(name) && !"vstem3".equals(name)) {
                if (!"dotsection".equals(name)) {
                    if (!"endchar".equals(name)) {
                        if ("return".equals(name)) {
                            Type1CharString.LOG.warn("Unexpected charstring command: " + command.getKey() + " in glyph " + this.glyphName + " of font " + this.fontName);
                        }
                        else {
                            if (name != null) {
                                throw new IllegalArgumentException("Unhandled command: " + name);
                            }
                            Type1CharString.LOG.warn("Unknown charstring command: " + command.getKey() + " in glyph " + this.glyphName + " of font " + this.fontName);
                        }
                    }
                }
            }
        }
        return null;
    }
    
    private void setcurrentpoint(final Number x, final Number y) {
        this.current.setLocation(x.floatValue(), y.floatValue());
    }
    
    private void callothersubr(final int num) {
        if (num == 0) {
            this.isFlex = false;
            if (this.flexPoints.size() < 7) {
                Type1CharString.LOG.warn("flex without moveTo in font " + this.fontName + ", glyph " + this.glyphName + ", command " + this.commandCount);
                return;
            }
            final Point2D.Float reference = this.flexPoints.get(0);
            reference.setLocation(this.current.getX() + reference.getX(), this.current.getY() + reference.getY());
            final Point2D.Float first = this.flexPoints.get(1);
            first.setLocation(reference.getX() + first.getX(), reference.getY() + first.getY());
            first.setLocation(first.getX() - this.current.getX(), first.getY() - this.current.getY());
            this.rrcurveTo(this.flexPoints.get(1).getX(), this.flexPoints.get(1).getY(), this.flexPoints.get(2).getX(), this.flexPoints.get(2).getY(), this.flexPoints.get(3).getX(), this.flexPoints.get(3).getY());
            this.rrcurveTo(this.flexPoints.get(4).getX(), this.flexPoints.get(4).getY(), this.flexPoints.get(5).getX(), this.flexPoints.get(5).getY(), this.flexPoints.get(6).getX(), this.flexPoints.get(6).getY());
            this.flexPoints.clear();
        }
        else {
            if (num != 1) {
                throw new IllegalArgumentException("Unexpected other subroutine: " + num);
            }
            this.isFlex = true;
        }
    }
    
    private void rmoveTo(final Number dx, final Number dy) {
        final float x = (float)this.current.getX() + dx.floatValue();
        final float y = (float)this.current.getY() + dy.floatValue();
        this.path.moveTo(x, y);
        this.current.setLocation(x, y);
    }
    
    private void rlineTo(final Number dx, final Number dy) {
        final float x = (float)this.current.getX() + dx.floatValue();
        final float y = (float)this.current.getY() + dy.floatValue();
        if (this.path.getCurrentPoint() == null) {
            Type1CharString.LOG.warn("rlineTo without initial moveTo in font " + this.fontName + ", glyph " + this.glyphName);
            this.path.moveTo(x, y);
        }
        else {
            this.path.lineTo(x, y);
        }
        this.current.setLocation(x, y);
    }
    
    private void rrcurveTo(final Number dx1, final Number dy1, final Number dx2, final Number dy2, final Number dx3, final Number dy3) {
        final float x1 = (float)this.current.getX() + dx1.floatValue();
        final float y1 = (float)this.current.getY() + dy1.floatValue();
        final float x2 = x1 + dx2.floatValue();
        final float y2 = y1 + dy2.floatValue();
        final float x3 = x2 + dx3.floatValue();
        final float y3 = y2 + dy3.floatValue();
        if (this.path.getCurrentPoint() == null) {
            Type1CharString.LOG.warn("rrcurveTo without initial moveTo in font " + this.fontName + ", glyph " + this.glyphName);
            this.path.moveTo(x3, y3);
        }
        else {
            this.path.curveTo(x1, y1, x2, y2, x3, y3);
        }
        this.current.setLocation(x3, y3);
    }
    
    private void closepath() {
        if (this.path.getCurrentPoint() == null) {
            Type1CharString.LOG.warn("closepath without initial moveTo in font " + this.fontName + ", glyph " + this.glyphName);
        }
        else {
            this.path.closePath();
        }
        this.path.moveTo(this.current.getX(), this.current.getY());
    }
    
    private void seac(final Number asb, final Number adx, final Number ady, final Number bchar, final Number achar) {
        final String baseName = StandardEncoding.INSTANCE.getName(bchar.intValue());
        try {
            final Type1CharString base = this.font.getType1CharString(baseName);
            this.path.append(base.getPath().getPathIterator(null), false);
        }
        catch (final IOException e) {
            Type1CharString.LOG.warn("invalid seac character in glyph " + this.glyphName + " of font " + this.fontName);
        }
        final String accentName = StandardEncoding.INSTANCE.getName(achar.intValue());
        try {
            final Type1CharString accent = this.font.getType1CharString(accentName);
            final AffineTransform at = AffineTransform.getTranslateInstance(this.leftSideBearing.getX() + adx.floatValue() - asb.floatValue(), this.leftSideBearing.getY() + ady.floatValue());
            this.path.append(accent.getPath().getPathIterator(at), false);
        }
        catch (final IOException e2) {
            Type1CharString.LOG.warn("invalid seac character in glyph " + this.glyphName + " of font " + this.fontName);
        }
    }
    
    @Override
    public String toString() {
        return this.type1Sequence.toString().replace("|", "\n").replace(",", " ");
    }
    
    static {
        LOG = LogFactory.getLog(Type1CharString.class);
    }
}
