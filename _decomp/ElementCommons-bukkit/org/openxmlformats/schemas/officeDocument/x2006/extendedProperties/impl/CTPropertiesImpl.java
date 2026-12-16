// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.officeDocument.x2006.extendedProperties.impl;

import org.openxmlformats.schemas.officeDocument.x2006.extendedProperties.CTDigSigBlob;
import org.openxmlformats.schemas.officeDocument.x2006.extendedProperties.CTVectorLpstr;
import org.openxmlformats.schemas.officeDocument.x2006.extendedProperties.CTVectorVariant;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlInt;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.officeDocument.x2006.extendedProperties.CTProperties;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPropertiesImpl extends XmlComplexContentImpl implements CTProperties
{
    private static final long serialVersionUID = 1L;
    private static final QName TEMPLATE$0;
    private static final QName MANAGER$2;
    private static final QName COMPANY$4;
    private static final QName PAGES$6;
    private static final QName WORDS$8;
    private static final QName CHARACTERS$10;
    private static final QName PRESENTATIONFORMAT$12;
    private static final QName LINES$14;
    private static final QName PARAGRAPHS$16;
    private static final QName SLIDES$18;
    private static final QName NOTES$20;
    private static final QName TOTALTIME$22;
    private static final QName HIDDENSLIDES$24;
    private static final QName MMCLIPS$26;
    private static final QName SCALECROP$28;
    private static final QName HEADINGPAIRS$30;
    private static final QName TITLESOFPARTS$32;
    private static final QName LINKSUPTODATE$34;
    private static final QName CHARACTERSWITHSPACES$36;
    private static final QName SHAREDDOC$38;
    private static final QName HYPERLINKBASE$40;
    private static final QName HLINKS$42;
    private static final QName HYPERLINKSCHANGED$44;
    private static final QName DIGSIG$46;
    private static final QName APPLICATION$48;
    private static final QName APPVERSION$50;
    private static final QName DOCSECURITY$52;
    
    public CTPropertiesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getTemplate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.TEMPLATE$0, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetTemplate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTPropertiesImpl.TEMPLATE$0, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetTemplate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertiesImpl.TEMPLATE$0) != 0;
        }
    }
    
    @Override
    public void setTemplate(final String template) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.TEMPLATE$0, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertiesImpl.TEMPLATE$0);
            }
            target.setStringValue(template);
        }
    }
    
    @Override
    public void xsetTemplate(final XmlString template) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTPropertiesImpl.TEMPLATE$0, 0);
            if (target == null) {
                target = (XmlString)this.get_store().add_element_user(CTPropertiesImpl.TEMPLATE$0);
            }
            target.set(template);
        }
    }
    
    @Override
    public void unsetTemplate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertiesImpl.TEMPLATE$0, 0);
        }
    }
    
    @Override
    public String getManager() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.MANAGER$2, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetManager() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTPropertiesImpl.MANAGER$2, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetManager() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertiesImpl.MANAGER$2) != 0;
        }
    }
    
    @Override
    public void setManager(final String manager) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.MANAGER$2, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertiesImpl.MANAGER$2);
            }
            target.setStringValue(manager);
        }
    }
    
    @Override
    public void xsetManager(final XmlString manager) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTPropertiesImpl.MANAGER$2, 0);
            if (target == null) {
                target = (XmlString)this.get_store().add_element_user(CTPropertiesImpl.MANAGER$2);
            }
            target.set(manager);
        }
    }
    
    @Override
    public void unsetManager() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertiesImpl.MANAGER$2, 0);
        }
    }
    
    @Override
    public String getCompany() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.COMPANY$4, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetCompany() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTPropertiesImpl.COMPANY$4, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetCompany() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertiesImpl.COMPANY$4) != 0;
        }
    }
    
    @Override
    public void setCompany(final String company) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.COMPANY$4, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertiesImpl.COMPANY$4);
            }
            target.setStringValue(company);
        }
    }
    
    @Override
    public void xsetCompany(final XmlString company) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTPropertiesImpl.COMPANY$4, 0);
            if (target == null) {
                target = (XmlString)this.get_store().add_element_user(CTPropertiesImpl.COMPANY$4);
            }
            target.set(company);
        }
    }
    
    @Override
    public void unsetCompany() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertiesImpl.COMPANY$4, 0);
        }
    }
    
    @Override
    public int getPages() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.PAGES$6, 0);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetPages() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_element_user(CTPropertiesImpl.PAGES$6, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetPages() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertiesImpl.PAGES$6) != 0;
        }
    }
    
    @Override
    public void setPages(final int pages) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.PAGES$6, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertiesImpl.PAGES$6);
            }
            target.setIntValue(pages);
        }
    }
    
    @Override
    public void xsetPages(final XmlInt pages) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_element_user(CTPropertiesImpl.PAGES$6, 0);
            if (target == null) {
                target = (XmlInt)this.get_store().add_element_user(CTPropertiesImpl.PAGES$6);
            }
            target.set(pages);
        }
    }
    
    @Override
    public void unsetPages() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertiesImpl.PAGES$6, 0);
        }
    }
    
    @Override
    public int getWords() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.WORDS$8, 0);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetWords() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_element_user(CTPropertiesImpl.WORDS$8, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetWords() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertiesImpl.WORDS$8) != 0;
        }
    }
    
    @Override
    public void setWords(final int words) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.WORDS$8, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertiesImpl.WORDS$8);
            }
            target.setIntValue(words);
        }
    }
    
    @Override
    public void xsetWords(final XmlInt words) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_element_user(CTPropertiesImpl.WORDS$8, 0);
            if (target == null) {
                target = (XmlInt)this.get_store().add_element_user(CTPropertiesImpl.WORDS$8);
            }
            target.set(words);
        }
    }
    
    @Override
    public void unsetWords() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertiesImpl.WORDS$8, 0);
        }
    }
    
    @Override
    public int getCharacters() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.CHARACTERS$10, 0);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetCharacters() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_element_user(CTPropertiesImpl.CHARACTERS$10, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetCharacters() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertiesImpl.CHARACTERS$10) != 0;
        }
    }
    
    @Override
    public void setCharacters(final int characters) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.CHARACTERS$10, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertiesImpl.CHARACTERS$10);
            }
            target.setIntValue(characters);
        }
    }
    
    @Override
    public void xsetCharacters(final XmlInt characters) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_element_user(CTPropertiesImpl.CHARACTERS$10, 0);
            if (target == null) {
                target = (XmlInt)this.get_store().add_element_user(CTPropertiesImpl.CHARACTERS$10);
            }
            target.set(characters);
        }
    }
    
    @Override
    public void unsetCharacters() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertiesImpl.CHARACTERS$10, 0);
        }
    }
    
    @Override
    public String getPresentationFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.PRESENTATIONFORMAT$12, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetPresentationFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTPropertiesImpl.PRESENTATIONFORMAT$12, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetPresentationFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertiesImpl.PRESENTATIONFORMAT$12) != 0;
        }
    }
    
    @Override
    public void setPresentationFormat(final String presentationFormat) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.PRESENTATIONFORMAT$12, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertiesImpl.PRESENTATIONFORMAT$12);
            }
            target.setStringValue(presentationFormat);
        }
    }
    
    @Override
    public void xsetPresentationFormat(final XmlString presentationFormat) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTPropertiesImpl.PRESENTATIONFORMAT$12, 0);
            if (target == null) {
                target = (XmlString)this.get_store().add_element_user(CTPropertiesImpl.PRESENTATIONFORMAT$12);
            }
            target.set(presentationFormat);
        }
    }
    
    @Override
    public void unsetPresentationFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertiesImpl.PRESENTATIONFORMAT$12, 0);
        }
    }
    
    @Override
    public int getLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.LINES$14, 0);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_element_user(CTPropertiesImpl.LINES$14, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertiesImpl.LINES$14) != 0;
        }
    }
    
    @Override
    public void setLines(final int lines) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.LINES$14, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertiesImpl.LINES$14);
            }
            target.setIntValue(lines);
        }
    }
    
    @Override
    public void xsetLines(final XmlInt lines) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_element_user(CTPropertiesImpl.LINES$14, 0);
            if (target == null) {
                target = (XmlInt)this.get_store().add_element_user(CTPropertiesImpl.LINES$14);
            }
            target.set(lines);
        }
    }
    
    @Override
    public void unsetLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertiesImpl.LINES$14, 0);
        }
    }
    
    @Override
    public int getParagraphs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.PARAGRAPHS$16, 0);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetParagraphs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_element_user(CTPropertiesImpl.PARAGRAPHS$16, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetParagraphs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertiesImpl.PARAGRAPHS$16) != 0;
        }
    }
    
    @Override
    public void setParagraphs(final int paragraphs) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.PARAGRAPHS$16, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertiesImpl.PARAGRAPHS$16);
            }
            target.setIntValue(paragraphs);
        }
    }
    
    @Override
    public void xsetParagraphs(final XmlInt paragraphs) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_element_user(CTPropertiesImpl.PARAGRAPHS$16, 0);
            if (target == null) {
                target = (XmlInt)this.get_store().add_element_user(CTPropertiesImpl.PARAGRAPHS$16);
            }
            target.set(paragraphs);
        }
    }
    
    @Override
    public void unsetParagraphs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertiesImpl.PARAGRAPHS$16, 0);
        }
    }
    
    @Override
    public int getSlides() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.SLIDES$18, 0);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetSlides() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_element_user(CTPropertiesImpl.SLIDES$18, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetSlides() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertiesImpl.SLIDES$18) != 0;
        }
    }
    
    @Override
    public void setSlides(final int slides) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.SLIDES$18, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertiesImpl.SLIDES$18);
            }
            target.setIntValue(slides);
        }
    }
    
    @Override
    public void xsetSlides(final XmlInt slides) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_element_user(CTPropertiesImpl.SLIDES$18, 0);
            if (target == null) {
                target = (XmlInt)this.get_store().add_element_user(CTPropertiesImpl.SLIDES$18);
            }
            target.set(slides);
        }
    }
    
    @Override
    public void unsetSlides() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertiesImpl.SLIDES$18, 0);
        }
    }
    
    @Override
    public int getNotes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.NOTES$20, 0);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetNotes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_element_user(CTPropertiesImpl.NOTES$20, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetNotes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertiesImpl.NOTES$20) != 0;
        }
    }
    
    @Override
    public void setNotes(final int notes) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.NOTES$20, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertiesImpl.NOTES$20);
            }
            target.setIntValue(notes);
        }
    }
    
    @Override
    public void xsetNotes(final XmlInt notes) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_element_user(CTPropertiesImpl.NOTES$20, 0);
            if (target == null) {
                target = (XmlInt)this.get_store().add_element_user(CTPropertiesImpl.NOTES$20);
            }
            target.set(notes);
        }
    }
    
    @Override
    public void unsetNotes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertiesImpl.NOTES$20, 0);
        }
    }
    
    @Override
    public int getTotalTime() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.TOTALTIME$22, 0);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetTotalTime() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_element_user(CTPropertiesImpl.TOTALTIME$22, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetTotalTime() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertiesImpl.TOTALTIME$22) != 0;
        }
    }
    
    @Override
    public void setTotalTime(final int totalTime) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.TOTALTIME$22, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertiesImpl.TOTALTIME$22);
            }
            target.setIntValue(totalTime);
        }
    }
    
    @Override
    public void xsetTotalTime(final XmlInt totalTime) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_element_user(CTPropertiesImpl.TOTALTIME$22, 0);
            if (target == null) {
                target = (XmlInt)this.get_store().add_element_user(CTPropertiesImpl.TOTALTIME$22);
            }
            target.set(totalTime);
        }
    }
    
    @Override
    public void unsetTotalTime() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertiesImpl.TOTALTIME$22, 0);
        }
    }
    
    @Override
    public int getHiddenSlides() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.HIDDENSLIDES$24, 0);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetHiddenSlides() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_element_user(CTPropertiesImpl.HIDDENSLIDES$24, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetHiddenSlides() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertiesImpl.HIDDENSLIDES$24) != 0;
        }
    }
    
    @Override
    public void setHiddenSlides(final int hiddenSlides) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.HIDDENSLIDES$24, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertiesImpl.HIDDENSLIDES$24);
            }
            target.setIntValue(hiddenSlides);
        }
    }
    
    @Override
    public void xsetHiddenSlides(final XmlInt hiddenSlides) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_element_user(CTPropertiesImpl.HIDDENSLIDES$24, 0);
            if (target == null) {
                target = (XmlInt)this.get_store().add_element_user(CTPropertiesImpl.HIDDENSLIDES$24);
            }
            target.set(hiddenSlides);
        }
    }
    
    @Override
    public void unsetHiddenSlides() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertiesImpl.HIDDENSLIDES$24, 0);
        }
    }
    
    @Override
    public int getMMClips() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.MMCLIPS$26, 0);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetMMClips() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_element_user(CTPropertiesImpl.MMCLIPS$26, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetMMClips() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertiesImpl.MMCLIPS$26) != 0;
        }
    }
    
    @Override
    public void setMMClips(final int mmClips) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.MMCLIPS$26, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertiesImpl.MMCLIPS$26);
            }
            target.setIntValue(mmClips);
        }
    }
    
    @Override
    public void xsetMMClips(final XmlInt mmClips) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_element_user(CTPropertiesImpl.MMCLIPS$26, 0);
            if (target == null) {
                target = (XmlInt)this.get_store().add_element_user(CTPropertiesImpl.MMCLIPS$26);
            }
            target.set(mmClips);
        }
    }
    
    @Override
    public void unsetMMClips() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertiesImpl.MMCLIPS$26, 0);
        }
    }
    
    @Override
    public boolean getScaleCrop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.SCALECROP$28, 0);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetScaleCrop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_element_user(CTPropertiesImpl.SCALECROP$28, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetScaleCrop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertiesImpl.SCALECROP$28) != 0;
        }
    }
    
    @Override
    public void setScaleCrop(final boolean scaleCrop) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.SCALECROP$28, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertiesImpl.SCALECROP$28);
            }
            target.setBooleanValue(scaleCrop);
        }
    }
    
    @Override
    public void xsetScaleCrop(final XmlBoolean scaleCrop) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_element_user(CTPropertiesImpl.SCALECROP$28, 0);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_element_user(CTPropertiesImpl.SCALECROP$28);
            }
            target.set(scaleCrop);
        }
    }
    
    @Override
    public void unsetScaleCrop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertiesImpl.SCALECROP$28, 0);
        }
    }
    
    @Override
    public CTVectorVariant getHeadingPairs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTVectorVariant target = null;
            target = (CTVectorVariant)this.get_store().find_element_user(CTPropertiesImpl.HEADINGPAIRS$30, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHeadingPairs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertiesImpl.HEADINGPAIRS$30) != 0;
        }
    }
    
    @Override
    public void setHeadingPairs(final CTVectorVariant headingPairs) {
        this.generatedSetterHelperImpl(headingPairs, CTPropertiesImpl.HEADINGPAIRS$30, 0, (short)1);
    }
    
    @Override
    public CTVectorVariant addNewHeadingPairs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTVectorVariant target = null;
            target = (CTVectorVariant)this.get_store().add_element_user(CTPropertiesImpl.HEADINGPAIRS$30);
            return target;
        }
    }
    
    @Override
    public void unsetHeadingPairs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertiesImpl.HEADINGPAIRS$30, 0);
        }
    }
    
    @Override
    public CTVectorLpstr getTitlesOfParts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTVectorLpstr target = null;
            target = (CTVectorLpstr)this.get_store().find_element_user(CTPropertiesImpl.TITLESOFPARTS$32, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTitlesOfParts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertiesImpl.TITLESOFPARTS$32) != 0;
        }
    }
    
    @Override
    public void setTitlesOfParts(final CTVectorLpstr titlesOfParts) {
        this.generatedSetterHelperImpl(titlesOfParts, CTPropertiesImpl.TITLESOFPARTS$32, 0, (short)1);
    }
    
    @Override
    public CTVectorLpstr addNewTitlesOfParts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTVectorLpstr target = null;
            target = (CTVectorLpstr)this.get_store().add_element_user(CTPropertiesImpl.TITLESOFPARTS$32);
            return target;
        }
    }
    
    @Override
    public void unsetTitlesOfParts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertiesImpl.TITLESOFPARTS$32, 0);
        }
    }
    
    @Override
    public boolean getLinksUpToDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.LINKSUPTODATE$34, 0);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetLinksUpToDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_element_user(CTPropertiesImpl.LINKSUPTODATE$34, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetLinksUpToDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertiesImpl.LINKSUPTODATE$34) != 0;
        }
    }
    
    @Override
    public void setLinksUpToDate(final boolean linksUpToDate) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.LINKSUPTODATE$34, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertiesImpl.LINKSUPTODATE$34);
            }
            target.setBooleanValue(linksUpToDate);
        }
    }
    
    @Override
    public void xsetLinksUpToDate(final XmlBoolean linksUpToDate) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_element_user(CTPropertiesImpl.LINKSUPTODATE$34, 0);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_element_user(CTPropertiesImpl.LINKSUPTODATE$34);
            }
            target.set(linksUpToDate);
        }
    }
    
    @Override
    public void unsetLinksUpToDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertiesImpl.LINKSUPTODATE$34, 0);
        }
    }
    
    @Override
    public int getCharactersWithSpaces() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.CHARACTERSWITHSPACES$36, 0);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetCharactersWithSpaces() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_element_user(CTPropertiesImpl.CHARACTERSWITHSPACES$36, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetCharactersWithSpaces() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertiesImpl.CHARACTERSWITHSPACES$36) != 0;
        }
    }
    
    @Override
    public void setCharactersWithSpaces(final int charactersWithSpaces) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.CHARACTERSWITHSPACES$36, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertiesImpl.CHARACTERSWITHSPACES$36);
            }
            target.setIntValue(charactersWithSpaces);
        }
    }
    
    @Override
    public void xsetCharactersWithSpaces(final XmlInt charactersWithSpaces) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_element_user(CTPropertiesImpl.CHARACTERSWITHSPACES$36, 0);
            if (target == null) {
                target = (XmlInt)this.get_store().add_element_user(CTPropertiesImpl.CHARACTERSWITHSPACES$36);
            }
            target.set(charactersWithSpaces);
        }
    }
    
    @Override
    public void unsetCharactersWithSpaces() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertiesImpl.CHARACTERSWITHSPACES$36, 0);
        }
    }
    
    @Override
    public boolean getSharedDoc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.SHAREDDOC$38, 0);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetSharedDoc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_element_user(CTPropertiesImpl.SHAREDDOC$38, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetSharedDoc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertiesImpl.SHAREDDOC$38) != 0;
        }
    }
    
    @Override
    public void setSharedDoc(final boolean sharedDoc) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.SHAREDDOC$38, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertiesImpl.SHAREDDOC$38);
            }
            target.setBooleanValue(sharedDoc);
        }
    }
    
    @Override
    public void xsetSharedDoc(final XmlBoolean sharedDoc) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_element_user(CTPropertiesImpl.SHAREDDOC$38, 0);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_element_user(CTPropertiesImpl.SHAREDDOC$38);
            }
            target.set(sharedDoc);
        }
    }
    
    @Override
    public void unsetSharedDoc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertiesImpl.SHAREDDOC$38, 0);
        }
    }
    
    @Override
    public String getHyperlinkBase() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.HYPERLINKBASE$40, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetHyperlinkBase() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTPropertiesImpl.HYPERLINKBASE$40, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetHyperlinkBase() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertiesImpl.HYPERLINKBASE$40) != 0;
        }
    }
    
    @Override
    public void setHyperlinkBase(final String hyperlinkBase) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.HYPERLINKBASE$40, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertiesImpl.HYPERLINKBASE$40);
            }
            target.setStringValue(hyperlinkBase);
        }
    }
    
    @Override
    public void xsetHyperlinkBase(final XmlString hyperlinkBase) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTPropertiesImpl.HYPERLINKBASE$40, 0);
            if (target == null) {
                target = (XmlString)this.get_store().add_element_user(CTPropertiesImpl.HYPERLINKBASE$40);
            }
            target.set(hyperlinkBase);
        }
    }
    
    @Override
    public void unsetHyperlinkBase() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertiesImpl.HYPERLINKBASE$40, 0);
        }
    }
    
    @Override
    public CTVectorVariant getHLinks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTVectorVariant target = null;
            target = (CTVectorVariant)this.get_store().find_element_user(CTPropertiesImpl.HLINKS$42, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHLinks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertiesImpl.HLINKS$42) != 0;
        }
    }
    
    @Override
    public void setHLinks(final CTVectorVariant hLinks) {
        this.generatedSetterHelperImpl(hLinks, CTPropertiesImpl.HLINKS$42, 0, (short)1);
    }
    
    @Override
    public CTVectorVariant addNewHLinks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTVectorVariant target = null;
            target = (CTVectorVariant)this.get_store().add_element_user(CTPropertiesImpl.HLINKS$42);
            return target;
        }
    }
    
    @Override
    public void unsetHLinks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertiesImpl.HLINKS$42, 0);
        }
    }
    
    @Override
    public boolean getHyperlinksChanged() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.HYPERLINKSCHANGED$44, 0);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetHyperlinksChanged() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_element_user(CTPropertiesImpl.HYPERLINKSCHANGED$44, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetHyperlinksChanged() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertiesImpl.HYPERLINKSCHANGED$44) != 0;
        }
    }
    
    @Override
    public void setHyperlinksChanged(final boolean hyperlinksChanged) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.HYPERLINKSCHANGED$44, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertiesImpl.HYPERLINKSCHANGED$44);
            }
            target.setBooleanValue(hyperlinksChanged);
        }
    }
    
    @Override
    public void xsetHyperlinksChanged(final XmlBoolean hyperlinksChanged) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_element_user(CTPropertiesImpl.HYPERLINKSCHANGED$44, 0);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_element_user(CTPropertiesImpl.HYPERLINKSCHANGED$44);
            }
            target.set(hyperlinksChanged);
        }
    }
    
    @Override
    public void unsetHyperlinksChanged() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertiesImpl.HYPERLINKSCHANGED$44, 0);
        }
    }
    
    @Override
    public CTDigSigBlob getDigSig() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDigSigBlob target = null;
            target = (CTDigSigBlob)this.get_store().find_element_user(CTPropertiesImpl.DIGSIG$46, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDigSig() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertiesImpl.DIGSIG$46) != 0;
        }
    }
    
    @Override
    public void setDigSig(final CTDigSigBlob digSig) {
        this.generatedSetterHelperImpl(digSig, CTPropertiesImpl.DIGSIG$46, 0, (short)1);
    }
    
    @Override
    public CTDigSigBlob addNewDigSig() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDigSigBlob target = null;
            target = (CTDigSigBlob)this.get_store().add_element_user(CTPropertiesImpl.DIGSIG$46);
            return target;
        }
    }
    
    @Override
    public void unsetDigSig() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertiesImpl.DIGSIG$46, 0);
        }
    }
    
    @Override
    public String getApplication() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.APPLICATION$48, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetApplication() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTPropertiesImpl.APPLICATION$48, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetApplication() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertiesImpl.APPLICATION$48) != 0;
        }
    }
    
    @Override
    public void setApplication(final String application) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.APPLICATION$48, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertiesImpl.APPLICATION$48);
            }
            target.setStringValue(application);
        }
    }
    
    @Override
    public void xsetApplication(final XmlString application) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTPropertiesImpl.APPLICATION$48, 0);
            if (target == null) {
                target = (XmlString)this.get_store().add_element_user(CTPropertiesImpl.APPLICATION$48);
            }
            target.set(application);
        }
    }
    
    @Override
    public void unsetApplication() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertiesImpl.APPLICATION$48, 0);
        }
    }
    
    @Override
    public String getAppVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.APPVERSION$50, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetAppVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTPropertiesImpl.APPVERSION$50, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetAppVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertiesImpl.APPVERSION$50) != 0;
        }
    }
    
    @Override
    public void setAppVersion(final String appVersion) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.APPVERSION$50, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertiesImpl.APPVERSION$50);
            }
            target.setStringValue(appVersion);
        }
    }
    
    @Override
    public void xsetAppVersion(final XmlString appVersion) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTPropertiesImpl.APPVERSION$50, 0);
            if (target == null) {
                target = (XmlString)this.get_store().add_element_user(CTPropertiesImpl.APPVERSION$50);
            }
            target.set(appVersion);
        }
    }
    
    @Override
    public void unsetAppVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertiesImpl.APPVERSION$50, 0);
        }
    }
    
    @Override
    public int getDocSecurity() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.DOCSECURITY$52, 0);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetDocSecurity() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_element_user(CTPropertiesImpl.DOCSECURITY$52, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetDocSecurity() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertiesImpl.DOCSECURITY$52) != 0;
        }
    }
    
    @Override
    public void setDocSecurity(final int docSecurity) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTPropertiesImpl.DOCSECURITY$52, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTPropertiesImpl.DOCSECURITY$52);
            }
            target.setIntValue(docSecurity);
        }
    }
    
    @Override
    public void xsetDocSecurity(final XmlInt docSecurity) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_element_user(CTPropertiesImpl.DOCSECURITY$52, 0);
            if (target == null) {
                target = (XmlInt)this.get_store().add_element_user(CTPropertiesImpl.DOCSECURITY$52);
            }
            target.set(docSecurity);
        }
    }
    
    @Override
    public void unsetDocSecurity() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertiesImpl.DOCSECURITY$52, 0);
        }
    }
    
    static {
        TEMPLATE$0 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/extended-properties", "Template");
        MANAGER$2 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/extended-properties", "Manager");
        COMPANY$4 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/extended-properties", "Company");
        PAGES$6 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/extended-properties", "Pages");
        WORDS$8 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/extended-properties", "Words");
        CHARACTERS$10 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/extended-properties", "Characters");
        PRESENTATIONFORMAT$12 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/extended-properties", "PresentationFormat");
        LINES$14 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/extended-properties", "Lines");
        PARAGRAPHS$16 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/extended-properties", "Paragraphs");
        SLIDES$18 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/extended-properties", "Slides");
        NOTES$20 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/extended-properties", "Notes");
        TOTALTIME$22 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/extended-properties", "TotalTime");
        HIDDENSLIDES$24 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/extended-properties", "HiddenSlides");
        MMCLIPS$26 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/extended-properties", "MMClips");
        SCALECROP$28 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/extended-properties", "ScaleCrop");
        HEADINGPAIRS$30 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/extended-properties", "HeadingPairs");
        TITLESOFPARTS$32 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/extended-properties", "TitlesOfParts");
        LINKSUPTODATE$34 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/extended-properties", "LinksUpToDate");
        CHARACTERSWITHSPACES$36 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/extended-properties", "CharactersWithSpaces");
        SHAREDDOC$38 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/extended-properties", "SharedDoc");
        HYPERLINKBASE$40 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/extended-properties", "HyperlinkBase");
        HLINKS$42 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/extended-properties", "HLinks");
        HYPERLINKSCHANGED$44 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/extended-properties", "HyperlinksChanged");
        DIGSIG$46 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/extended-properties", "DigSig");
        APPLICATION$48 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/extended-properties", "Application");
        APPVERSION$50 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/extended-properties", "AppVersion");
        DOCSECURITY$52 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/extended-properties", "DocSecurity");
    }
}
