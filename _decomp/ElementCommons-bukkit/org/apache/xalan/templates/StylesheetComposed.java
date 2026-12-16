// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xalan.templates;

import javax.xml.transform.TransformerException;
import java.util.Vector;

public class StylesheetComposed extends Stylesheet
{
    static final long serialVersionUID = -3444072247410233923L;
    private int m_importNumber;
    private int m_importCountComposed;
    private int m_endImportCountComposed;
    private transient Vector m_includesComposed;
    
    public StylesheetComposed(final Stylesheet parent) {
        super(parent);
        this.m_importNumber = -1;
    }
    
    public boolean isAggregatedType() {
        return true;
    }
    
    public void recompose(final Vector recomposableElements) throws TransformerException {
        for (int n = this.getIncludeCountComposed(), i = -1; i < n; ++i) {
            final Stylesheet included = this.getIncludeComposed(i);
            for (int s = included.getOutputCount(), j = 0; j < s; ++j) {
                recomposableElements.addElement(included.getOutput(j));
            }
            for (int s = included.getAttributeSetCount(), j = 0; j < s; ++j) {
                recomposableElements.addElement(included.getAttributeSet(j));
            }
            for (int s = included.getDecimalFormatCount(), j = 0; j < s; ++j) {
                recomposableElements.addElement(included.getDecimalFormat(j));
            }
            for (int s = included.getKeyCount(), j = 0; j < s; ++j) {
                recomposableElements.addElement(included.getKey(j));
            }
            for (int s = included.getNamespaceAliasCount(), j = 0; j < s; ++j) {
                recomposableElements.addElement(included.getNamespaceAlias(j));
            }
            for (int s = included.getTemplateCount(), j = 0; j < s; ++j) {
                recomposableElements.addElement(included.getTemplate(j));
            }
            for (int s = included.getVariableOrParamCount(), j = 0; j < s; ++j) {
                recomposableElements.addElement(included.getVariableOrParam(j));
            }
            for (int s = included.getStripSpaceCount(), j = 0; j < s; ++j) {
                recomposableElements.addElement(included.getStripSpace(j));
            }
            for (int s = included.getPreserveSpaceCount(), j = 0; j < s; ++j) {
                recomposableElements.addElement(included.getPreserveSpace(j));
            }
        }
    }
    
    void recomposeImports() {
        this.m_importNumber = this.getStylesheetRoot().getImportNumber(this);
        final StylesheetRoot root = this.getStylesheetRoot();
        final int globalImportCount = root.getGlobalImportCount();
        this.m_importCountComposed = globalImportCount - this.m_importNumber - 1;
        int count = this.getImportCount();
        if (count > 0) {
            this.m_endImportCountComposed += count;
            while (count > 0) {
                this.m_endImportCountComposed += this.getImport(--count).getEndImportCountComposed();
            }
        }
        count = this.getIncludeCountComposed();
        while (count > 0) {
            int imports = this.getIncludeComposed(--count).getImportCount();
            this.m_endImportCountComposed += imports;
            while (imports > 0) {
                this.m_endImportCountComposed += this.getIncludeComposed(count).getImport(--imports).getEndImportCountComposed();
            }
        }
    }
    
    public StylesheetComposed getImportComposed(final int i) throws ArrayIndexOutOfBoundsException {
        final StylesheetRoot root = this.getStylesheetRoot();
        return root.getGlobalImport(1 + this.m_importNumber + i);
    }
    
    public int getImportCountComposed() {
        return this.m_importCountComposed;
    }
    
    public int getEndImportCountComposed() {
        return this.m_endImportCountComposed;
    }
    
    void recomposeIncludes(final Stylesheet including) {
        final int n = including.getIncludeCount();
        if (n > 0) {
            if (null == this.m_includesComposed) {
                this.m_includesComposed = new Vector();
            }
            for (int i = 0; i < n; ++i) {
                final Stylesheet included = including.getInclude(i);
                this.m_includesComposed.addElement(included);
                this.recomposeIncludes(included);
            }
        }
    }
    
    public Stylesheet getIncludeComposed(final int i) throws ArrayIndexOutOfBoundsException {
        if (-1 == i) {
            return this;
        }
        if (null == this.m_includesComposed) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return this.m_includesComposed.elementAt(i);
    }
    
    public int getIncludeCountComposed() {
        return (null != this.m_includesComposed) ? this.m_includesComposed.size() : 0;
    }
    
    public void recomposeTemplates(final boolean flushFirst) throws TransformerException {
    }
}
