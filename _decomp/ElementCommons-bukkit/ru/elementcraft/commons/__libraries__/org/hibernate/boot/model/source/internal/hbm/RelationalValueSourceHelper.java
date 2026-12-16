// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SizeSource;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TruthValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmColumnType;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.DerivedValueSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.ColumnSource;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MappingException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.RelationalValueSource;

public class RelationalValueSourceHelper
{
    public static RelationalValueSource buildValueSource(final MappingDocument mappingDocument, final String containingTableName, final ColumnsAndFormulasSource columnsAndFormulasSource) {
        final List<RelationalValueSource> sources = buildValueSources(mappingDocument, containingTableName, columnsAndFormulasSource);
        if (sources.size() > 1) {
            String errorMessage;
            if (columnsAndFormulasSource.getSourceType().canBeNamed() && StringHelper.isNotEmpty(columnsAndFormulasSource.getSourceName())) {
                errorMessage = String.format(Locale.ENGLISH, "Expecting just a single formula/column in context of <%s name=\"%s\"/>", columnsAndFormulasSource.getSourceType().getElementName(), columnsAndFormulasSource.getSourceName());
            }
            else {
                errorMessage = String.format(Locale.ENGLISH, "Expecting just a single formula/column in context of <%s/>", columnsAndFormulasSource.getSourceType().getElementName());
            }
            throw new MappingException(errorMessage, mappingDocument.getOrigin());
        }
        return sources.get(0);
    }
    
    public static ColumnSource buildColumnSource(final MappingDocument mappingDocument, final String containingTableName, final ColumnsAndFormulasSource columnsAndFormulasSource) {
        final List<RelationalValueSource> sources = buildValueSources(mappingDocument, containingTableName, columnsAndFormulasSource);
        if (sources.size() > 1) {
            String errorMessage;
            if (columnsAndFormulasSource.getSourceType().canBeNamed() && StringHelper.isNotEmpty(columnsAndFormulasSource.getSourceName())) {
                errorMessage = String.format(Locale.ENGLISH, "Expecting just a single formula/column in context of <%s name=\"%s\"/>", columnsAndFormulasSource.getSourceType().getElementName(), columnsAndFormulasSource.getSourceName());
            }
            else {
                errorMessage = String.format(Locale.ENGLISH, "Expecting just a single formula/column in context of <%s/>", columnsAndFormulasSource.getSourceType().getElementName());
            }
            throw new MappingException(errorMessage, mappingDocument.getOrigin());
        }
        final RelationalValueSource result = sources.get(0);
        if (!(result instanceof ColumnSource)) {
            String errorMessage2;
            if (columnsAndFormulasSource.getSourceType().canBeNamed() && StringHelper.isNotEmpty(columnsAndFormulasSource.getSourceName())) {
                errorMessage2 = String.format(Locale.ENGLISH, "Expecting single column in context of <%s name=\"%s\"/>, but found formula [%s]", columnsAndFormulasSource.getSourceType().getElementName(), columnsAndFormulasSource.getSourceName(), ((DerivedValueSource)result).getExpression());
            }
            else {
                errorMessage2 = String.format(Locale.ENGLISH, "Expecting single column in context of <%s/>, but found formula [%s]", columnsAndFormulasSource.getSourceType().getElementName(), ((DerivedValueSource)result).getExpression());
            }
            throw new MappingException(errorMessage2, mappingDocument.getOrigin());
        }
        return (ColumnSource)result;
    }
    
    public static List<ColumnSource> buildColumnSources(final MappingDocument mappingDocument, final String containingTableName, final ColumnsAndFormulasSource columnsAndFormulasSource) {
        final List<RelationalValueSource> sources = buildValueSources(mappingDocument, containingTableName, columnsAndFormulasSource);
        final List<ColumnSource> columnSources = (List<ColumnSource>)CollectionHelper.arrayList(sources.size());
        for (final RelationalValueSource source : sources) {
            if (!(source instanceof ColumnSource)) {
                String errorMessage;
                if (columnsAndFormulasSource.getSourceType().canBeNamed() && StringHelper.isNotEmpty(columnsAndFormulasSource.getSourceName())) {
                    errorMessage = String.format(Locale.ENGLISH, "Expecting only columns in context of <%s name=\"%s\"/>, but found formula [%s]", columnsAndFormulasSource.getSourceType().getElementName(), columnsAndFormulasSource.getSourceName(), ((DerivedValueSource)source).getExpression());
                }
                else {
                    errorMessage = String.format(Locale.ENGLISH, "Expecting only columns in context of <%s/>, but found formula [%s]", columnsAndFormulasSource.getSourceType().getElementName(), ((DerivedValueSource)source).getExpression());
                }
                throw new MappingException(errorMessage, mappingDocument.getOrigin());
            }
            columnSources.add((ColumnSource)source);
        }
        return columnSources;
    }
    
    public static List<RelationalValueSource> buildValueSources(final MappingDocument mappingDocument, final String containingTableName, final ColumnsAndFormulasSource columnsAndFormulasSource) {
        final List<RelationalValueSource> result = new ArrayList<RelationalValueSource>();
        if (StringHelper.isNotEmpty(columnsAndFormulasSource.getFormulaAttribute())) {
            validateUseOfFormulaAttribute(mappingDocument, columnsAndFormulasSource);
            result.add(new FormulaImpl(mappingDocument, containingTableName, columnsAndFormulasSource.getFormulaAttribute()));
        }
        else if (CollectionHelper.isNotEmpty(columnsAndFormulasSource.getColumnOrFormulaElements())) {
            validateUseOfColumnOrFormulaNestedElements(mappingDocument, columnsAndFormulasSource);
            for (final Object selectable : columnsAndFormulasSource.getColumnOrFormulaElements()) {
                if (selectable instanceof JaxbHbmColumnType) {
                    final JaxbHbmColumnType columnElement = (JaxbHbmColumnType)selectable;
                    result.add(new ColumnSourceImpl(mappingDocument, containingTableName, columnElement, columnsAndFormulasSource.getIndexConstraintNames(), columnsAndFormulasSource.getUniqueKeyConstraintNames()));
                }
                else {
                    if (!(selectable instanceof String)) {
                        throw new MappingException("Unexpected column/formula JAXB type : " + selectable.getClass().getName(), mappingDocument.getOrigin());
                    }
                    result.add(new FormulaImpl(mappingDocument, containingTableName, (String)selectable));
                }
            }
        }
        else {
            result.add(new ColumnAttributeSourceImpl(mappingDocument, containingTableName, columnsAndFormulasSource.getColumnAttribute(), columnsAndFormulasSource.getSizeSource(), interpretNullabilityToTruthValue(columnsAndFormulasSource.isNullable()), columnsAndFormulasSource.isUnique() ? TruthValue.TRUE : TruthValue.FALSE, columnsAndFormulasSource.getIndexConstraintNames(), columnsAndFormulasSource.getUniqueKeyConstraintNames()));
        }
        return result;
    }
    
    private static TruthValue interpretNullabilityToTruthValue(final Boolean nullable) {
        if (nullable == null) {
            return TruthValue.UNKNOWN;
        }
        return nullable ? TruthValue.TRUE : TruthValue.FALSE;
    }
    
    private static void validateUseOfFormulaAttribute(final MappingDocument sourceDocument, final ColumnsAndFormulasSource columnsAndFormulasSource) {
        if (StringHelper.isNotEmpty(columnsAndFormulasSource.getColumnAttribute())) {
            String errorMessage;
            if (columnsAndFormulasSource.getSourceType().canBeNamed() && StringHelper.isNotEmpty(columnsAndFormulasSource.getSourceName())) {
                errorMessage = String.format(Locale.ENGLISH, "column attribute and formula attribute may not be specified together near <%s name=\"%s\" column=\"%s\" formula=\"%s\" />", columnsAndFormulasSource.getSourceType().getElementName(), columnsAndFormulasSource.getSourceName(), columnsAndFormulasSource.getColumnAttribute(), columnsAndFormulasSource.getFormulaAttribute());
            }
            else {
                errorMessage = String.format(Locale.ENGLISH, "column attribute and formula attribute may not be specified together near <%s column=\"%s\" formula=\"%s\" />", columnsAndFormulasSource.getSourceType().getElementName(), columnsAndFormulasSource.getColumnAttribute(), columnsAndFormulasSource.getFormulaAttribute());
            }
            throw new MappingException(errorMessage, sourceDocument.getOrigin());
        }
        if (CollectionHelper.isNotEmpty(columnsAndFormulasSource.getColumnOrFormulaElements())) {
            String errorMessage;
            if (columnsAndFormulasSource.getSourceType().canBeNamed() && StringHelper.isNotEmpty(columnsAndFormulasSource.getSourceName())) {
                errorMessage = String.format(Locale.ENGLISH, "formula attribute may not be specified along with <column/> or <formula/> subelement(s) near <%s name=\"%s\" formula=\"%s\" />", columnsAndFormulasSource.getSourceType().getElementName(), columnsAndFormulasSource.getSourceName(), columnsAndFormulasSource.getFormulaAttribute());
            }
            else {
                errorMessage = String.format(Locale.ENGLISH, "formula attribute may not be specified along with <column/> or <formula/> subelement(s) near <%s formula=\"%s\" />", columnsAndFormulasSource.getSourceType().getElementName(), columnsAndFormulasSource.getFormulaAttribute());
            }
            throw new MappingException(errorMessage, sourceDocument.getOrigin());
        }
    }
    
    private static void validateUseOfColumnOrFormulaNestedElements(final MappingDocument sourceDocument, final ColumnsAndFormulasSource columnsAndFormulasSource) {
        if (StringHelper.isNotEmpty(columnsAndFormulasSource.getColumnAttribute())) {
            String errorMessage;
            if (columnsAndFormulasSource.getSourceType().canBeNamed() && StringHelper.isNotEmpty(columnsAndFormulasSource.getSourceName())) {
                errorMessage = String.format(Locale.ENGLISH, "column attribute may not be specified along with <column/> or <formula/> subelement(s) near <%s name=\"%s\" column=\"%s\" />", columnsAndFormulasSource.getSourceType().getElementName(), columnsAndFormulasSource.getSourceName(), columnsAndFormulasSource.getColumnAttribute());
            }
            else {
                errorMessage = String.format(Locale.ENGLISH, "column attribute may not be specified along with <column/> or <formula/> subelement(s) near <%s column=\"%s\" />", columnsAndFormulasSource.getSourceType().getElementName(), columnsAndFormulasSource.getColumnAttribute());
            }
            throw new MappingException(errorMessage, sourceDocument.getOrigin());
        }
    }
    
    private static void validateCustomWriteFragment(final MappingDocument sourceDocument, final ColumnsAndFormulasSource columnsAndFormulasSource, final JaxbHbmColumnType columnMapping, final String customWrite) {
        if (customWrite != null && !customWrite.matches("[^?]*\\?[^?]*")) {
            String errorMessage;
            if (columnsAndFormulasSource.getSourceType().canBeNamed() && StringHelper.isNotEmpty(columnsAndFormulasSource.getSourceName())) {
                errorMessage = String.format(Locale.ENGLISH, "write expression must contain exactly one value placeholder ('?') character near <column name=\"%s\" ... write=\"%s\" /> for <%s name=\"%s\" />", columnMapping.getName(), customWrite, columnsAndFormulasSource.getSourceType().getElementName(), columnsAndFormulasSource.getSourceName());
            }
            else {
                errorMessage = String.format(Locale.ENGLISH, "write expression must contain exactly one value placeholder ('?') character near <column name=\"%s\" ... write=\"%s\" /> for <%s />", columnMapping.getName(), customWrite, columnsAndFormulasSource.getSourceType().getElementName());
            }
            throw new MappingException(errorMessage, sourceDocument.getOrigin());
        }
    }
    
    public abstract static class AbstractColumnsAndFormulasSource implements ColumnsAndFormulasSource
    {
        @Override
        public String getFormulaAttribute() {
            return null;
        }
        
        @Override
        public String getColumnAttribute() {
            return null;
        }
        
        @Override
        public List getColumnOrFormulaElements() {
            return Collections.emptyList();
        }
        
        @Override
        public SizeSource getSizeSource() {
            return null;
        }
        
        @Override
        public Boolean isNullable() {
            return null;
        }
        
        @Override
        public Set<String> getIndexConstraintNames() {
            return Collections.emptySet();
        }
        
        @Override
        public boolean isUnique() {
            return false;
        }
        
        @Override
        public Set<String> getUniqueKeyConstraintNames() {
            return Collections.emptySet();
        }
    }
    
    public interface ColumnsAndFormulasSource
    {
        XmlElementMetadata getSourceType();
        
        String getSourceName();
        
        String getFormulaAttribute();
        
        List getColumnOrFormulaElements();
        
        String getColumnAttribute();
        
        SizeSource getSizeSource();
        
        Boolean isNullable();
        
        boolean isUnique();
        
        Set<String> getIndexConstraintNames();
        
        Set<String> getUniqueKeyConstraintNames();
    }
}
