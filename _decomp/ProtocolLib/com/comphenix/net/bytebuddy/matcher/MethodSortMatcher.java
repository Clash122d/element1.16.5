// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.matcher;

import com.comphenix.net.bytebuddy.utility.nullability.MaybeNull;
import com.comphenix.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import com.comphenix.net.bytebuddy.description.method.MethodDescription;

@HashCodeAndEqualsPlugin.Enhance
public class MethodSortMatcher<T extends MethodDescription> extends ElementMatcher.Junction.ForNonNullValues<T>
{
    private final Sort sort;
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> of(final Sort sort) {
        return (ElementMatcher.Junction<T>)sort.getMatcher();
    }
    
    public MethodSortMatcher(final Sort sort) {
        this.sort = sort;
    }
    
    @Override
    protected boolean doMatch(final T target) {
        return this.sort.isSort(target);
    }
    
    @Override
    public String toString() {
        return this.sort.getDescription();
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.sort.equals(((MethodSortMatcher)o).sort)));
    }
    
    @Override
    public int hashCode() {
        return super.hashCode() * 31 + this.sort.hashCode();
    }
    
    public enum Sort
    {
        METHOD("isMethod()") {
            @Override
            protected boolean isSort(final MethodDescription target) {
                return target.isMethod();
            }
        }, 
        CONSTRUCTOR("isConstructor()") {
            @Override
            protected boolean isSort(final MethodDescription target) {
                return target.isConstructor();
            }
        }, 
        TYPE_INITIALIZER("isTypeInitializer()") {
            @Override
            protected boolean isSort(final MethodDescription target) {
                return target.isTypeInitializer();
            }
        }, 
        VIRTUAL("isVirtual()") {
            @Override
            protected boolean isSort(final MethodDescription target) {
                return target.isVirtual();
            }
        }, 
        DEFAULT_METHOD("isDefaultMethod()") {
            @Override
            protected boolean isSort(final MethodDescription target) {
                return target.isDefaultMethod();
            }
        };
        
        private final String description;
        private final MethodSortMatcher<?> matcher;
        
        private Sort(final String description) {
            this.description = description;
            this.matcher = new MethodSortMatcher<Object>(this);
        }
        
        protected abstract boolean isSort(final MethodDescription p0);
        
        protected String getDescription() {
            return this.description;
        }
        
        protected MethodSortMatcher<?> getMatcher() {
            return this.matcher;
        }
    }
}
