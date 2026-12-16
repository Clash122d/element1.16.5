// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.ErrorHandler;
import java.util.Iterator;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.runtime.IllegalAnnotationException;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBException;

public class IllegalAnnotationsException extends JAXBException
{
    private final transient List<IllegalAnnotationException> errors;
    private static final long serialVersionUID = 1L;
    
    public IllegalAnnotationsException(final List<IllegalAnnotationException> errors) {
        super(errors.size() + " counts of IllegalAnnotationExceptions");
        assert !errors.isEmpty() : "there must be at least one error";
        this.errors = Collections.unmodifiableList((List<? extends IllegalAnnotationException>)new ArrayList<IllegalAnnotationException>(errors));
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder(super.toString());
        sb.append('\n');
        for (final IllegalAnnotationException error : this.errors) {
            sb.append(error.toString()).append('\n');
        }
        return sb.toString();
    }
    
    public List<IllegalAnnotationException> getErrors() {
        return this.errors;
    }
    
    public static class Builder implements ErrorHandler
    {
        private final List<IllegalAnnotationException> list;
        
        public Builder() {
            this.list = new ArrayList<IllegalAnnotationException>();
        }
        
        @Override
        public void error(final IllegalAnnotationException e) {
            this.list.add(e);
        }
        
        public void check() throws IllegalAnnotationsException {
            if (this.list.isEmpty()) {
                return;
            }
            throw new IllegalAnnotationsException(this.list);
        }
    }
}
