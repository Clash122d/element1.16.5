// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xslf.model;

import java.util.function.Consumer;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextCharacterProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextParagraphProperties;
import org.apache.poi.xslf.usermodel.XSLFSheet;
import org.apache.poi.xslf.usermodel.XSLFSlideMaster;
import org.apache.xmlbeans.XmlException;
import org.apache.poi.xslf.usermodel.XSLFShape;
import org.apache.poi.xslf.usermodel.XSLFTextRun;
import org.apache.poi.util.Internal;

@Internal
public final class CharacterPropertyFetcher<T> extends PropertyFetcher<T>
{
    private final XSLFTextRun run;
    int _level;
    private final CharPropFetcher<T> fetcher;
    
    public CharacterPropertyFetcher(final XSLFTextRun run, final CharPropFetcher<T> fetcher) {
        this._level = run.getParagraph().getIndentLevel();
        this.fetcher = fetcher;
        this.run = run;
    }
    
    @Override
    public boolean fetch(final XSLFShape shape) {
        try {
            this.fetchProp(ParagraphPropertyFetcher.select(shape, this._level));
        }
        catch (final XmlException ex) {}
        return this.isSet();
    }
    
    public T fetchProperty(final XSLFShape shape) {
        final XSLFSheet sheet = shape.getSheet();
        if (!(sheet instanceof XSLFSlideMaster)) {
            this.fetchRunProp();
            this.fetchShapeProp(shape);
            this.fetchThemeProp(shape);
        }
        this.fetchMasterProp();
        return this.isSet() ? this.getValue() : null;
    }
    
    private void fetchRunProp() {
        this.fetchProp(this.run.getRPr(false));
    }
    
    private void fetchShapeProp(final XSLFShape shape) {
        if (!this.isSet()) {
            shape.fetchShapeProperty(this);
        }
    }
    
    private void fetchThemeProp(final XSLFShape shape) {
        if (!this.isSet()) {
            this.fetchProp(ParagraphPropertyFetcher.getThemeProps(shape, this._level));
        }
    }
    
    private void fetchMasterProp() {
        if (!this.isSet()) {
            this.fetchProp(this.run.getParagraph().getDefaultMasterStyle());
        }
    }
    
    private void fetchProp(final CTTextParagraphProperties props) {
        if (props != null) {
            this.fetchProp(props.getDefRPr());
        }
    }
    
    private void fetchProp(final CTTextCharacterProperties props) {
        if (props != null) {
            this.fetcher.fetch(props, this::setValue);
        }
    }
    
    public interface CharPropFetcher<S>
    {
        void fetch(final CTTextCharacterProperties p0, final Consumer<S> p1);
    }
}
