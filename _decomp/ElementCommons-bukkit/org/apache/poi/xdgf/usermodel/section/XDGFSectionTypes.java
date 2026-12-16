// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xdgf.usermodel.section;

import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.stream.Stream;
import org.apache.poi.ooxml.POIXMLException;
import java.util.Map;
import org.apache.poi.xdgf.usermodel.XDGFSheet;
import com.microsoft.schemas.office.visio.x2012.main.SectionType;
import java.util.function.BiFunction;
import org.apache.poi.util.Internal;

@Internal
enum XDGFSectionTypes
{
    LINE_GRADIENT("LineGradient", (BiFunction<SectionType, XDGFSheet, ? extends XDGFSection>)GenericSection::new), 
    FILL_GRADIENT("FillGradient", (BiFunction<SectionType, XDGFSheet, ? extends XDGFSection>)GenericSection::new), 
    CHARACTER("Character", (BiFunction<SectionType, XDGFSheet, ? extends XDGFSection>)CharacterSection::new), 
    PARAGRAPH("Paragraph", (BiFunction<SectionType, XDGFSheet, ? extends XDGFSection>)GenericSection::new), 
    TABS("Tabs", (BiFunction<SectionType, XDGFSheet, ? extends XDGFSection>)GenericSection::new), 
    SCRATCH("Scratch", (BiFunction<SectionType, XDGFSheet, ? extends XDGFSection>)GenericSection::new), 
    CONNECTION("Connection", (BiFunction<SectionType, XDGFSheet, ? extends XDGFSection>)GenericSection::new), 
    CONNECTION_ABCD("ConnectionABCD", (BiFunction<SectionType, XDGFSheet, ? extends XDGFSection>)GenericSection::new), 
    FIELD("Field", (BiFunction<SectionType, XDGFSheet, ? extends XDGFSection>)GenericSection::new), 
    CONTROL("Control", (BiFunction<SectionType, XDGFSheet, ? extends XDGFSection>)GenericSection::new), 
    GEOMETRY("Geometry", (BiFunction<SectionType, XDGFSheet, ? extends XDGFSection>)GeometrySection::new), 
    ACTIONS("Actions", (BiFunction<SectionType, XDGFSheet, ? extends XDGFSection>)GenericSection::new), 
    LAYER("Layer", (BiFunction<SectionType, XDGFSheet, ? extends XDGFSection>)GenericSection::new), 
    USER("User", (BiFunction<SectionType, XDGFSheet, ? extends XDGFSection>)GenericSection::new), 
    PROPERTY("Property", (BiFunction<SectionType, XDGFSheet, ? extends XDGFSection>)GenericSection::new), 
    HYPERLINK("Hyperlink", (BiFunction<SectionType, XDGFSheet, ? extends XDGFSection>)GenericSection::new), 
    REVIEWER("Reviewer", (BiFunction<SectionType, XDGFSheet, ? extends XDGFSection>)GenericSection::new), 
    ANNOTATION("Annotation", (BiFunction<SectionType, XDGFSheet, ? extends XDGFSection>)GenericSection::new), 
    ACTION_TAG("ActionTag", (BiFunction<SectionType, XDGFSheet, ? extends XDGFSection>)GenericSection::new);
    
    private final String sectionType;
    private final BiFunction<SectionType, XDGFSheet, ? extends XDGFSection> constructor;
    private static final Map<String, XDGFSectionTypes> LOOKUP;
    
    private XDGFSectionTypes(final String sectionType, final BiFunction<SectionType, XDGFSheet, ? extends XDGFSection> constructor) {
        this.sectionType = sectionType;
        this.constructor = constructor;
    }
    
    public String getSectionType() {
        return this.sectionType;
    }
    
    public static XDGFSection load(final SectionType section, final XDGFSheet containingSheet) {
        final String name = section.getN();
        final XDGFSectionTypes l = XDGFSectionTypes.LOOKUP.get(name);
        if (l == null) {
            final String typeName = section.schemaType().getName().getLocalPart();
            throw new POIXMLException("Invalid '" + typeName + "' name '" + name + "'");
        }
        return (XDGFSection)l.constructor.apply(section, containingSheet);
    }
    
    static {
        LOOKUP = Stream.of(values()).collect(Collectors.toMap((Function<? super XDGFSectionTypes, ? extends String>)XDGFSectionTypes::getSectionType, (Function<? super XDGFSectionTypes, ? extends XDGFSectionTypes>)Function.identity()));
    }
}
