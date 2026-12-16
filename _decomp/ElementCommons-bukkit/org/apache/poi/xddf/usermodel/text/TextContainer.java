// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xddf.usermodel.text;

import org.openxmlformats.schemas.drawingml.x2006.main.CTTextCharacterProperties;
import java.util.Optional;
import java.util.function.Function;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextParagraphProperties;
import java.util.function.Predicate;

public interface TextContainer
{
     <R> Optional<R> findDefinedParagraphProperty(final Predicate<CTTextParagraphProperties> p0, final Function<CTTextParagraphProperties, R> p1);
    
     <R> Optional<R> findDefinedRunProperty(final Predicate<CTTextCharacterProperties> p0, final Function<CTTextCharacterProperties, R> p1);
}
