// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.tree;

import java.util.List;
import java.util.ArrayList;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;
import java.util.Comparator;

public final class VisitOrder
{
    private Comparator<MappingTreeView.ClassMappingView> classComparator;
    private Comparator<MappingTreeView.FieldMappingView> fieldComparator;
    private Comparator<MappingTreeView.MethodMappingView> methodComparator;
    private Comparator<MappingTreeView.MethodArgMappingView> methodArgComparator;
    private Comparator<MappingTreeView.MethodVarMappingView> methodVarComparator;
    private boolean methodsFirst;
    private boolean methodVarsFirst;
    
    public static VisitOrder createByInputOrder() {
        return new VisitOrder();
    }
    
    public static VisitOrder createByName() {
        return new VisitOrder().classesBySrcName().fieldsBySrcNameDesc().methodsBySrcNameDesc().methodArgsByLvIndex().methodVarsByLvIndex();
    }
    
    public VisitOrder classComparator(final Comparator<MappingTreeView.ClassMappingView> comparator) {
        this.classComparator = comparator;
        return this;
    }
    
    public VisitOrder classesBySrcName() {
        return this.classComparator(compareBySrcName());
    }
    
    public VisitOrder fieldComparator(final Comparator<MappingTreeView.FieldMappingView> comparator) {
        this.fieldComparator = comparator;
        return this;
    }
    
    public VisitOrder fieldsBySrcNameDesc() {
        return this.fieldComparator(compareBySrcNameDesc());
    }
    
    public VisitOrder methodComparator(final Comparator<MappingTreeView.MethodMappingView> comparator) {
        this.methodComparator = comparator;
        return this;
    }
    
    public VisitOrder methodsBySrcNameDesc() {
        return this.methodComparator(compareBySrcNameDesc());
    }
    
    public VisitOrder methodArgComparator(final Comparator<MappingTreeView.MethodArgMappingView> comparator) {
        this.methodArgComparator = comparator;
        return this;
    }
    
    public VisitOrder methodArgsByPosition() {
        return this.methodArgComparator(Comparator.comparingInt(MappingTreeView.MethodArgMappingView::getArgPosition));
    }
    
    public VisitOrder methodArgsByLvIndex() {
        return this.methodArgComparator(Comparator.comparingInt(MappingTreeView.MethodArgMappingView::getLvIndex));
    }
    
    public VisitOrder methodVarComparator(final Comparator<MappingTreeView.MethodVarMappingView> comparator) {
        this.methodVarComparator = comparator;
        return this;
    }
    
    public VisitOrder methodVarsByLvtRowIndex() {
        return this.methodVarComparator(Comparator.comparingInt(MappingTreeView.MethodVarMappingView::getLvIndex).thenComparingInt(MappingTreeView.MethodVarMappingView::getLvtRowIndex));
    }
    
    public VisitOrder methodVarsByLvIndex() {
        return this.methodVarComparator(Comparator.comparingInt(MappingTreeView.MethodVarMappingView::getLvIndex).thenComparingInt(MappingTreeView.MethodVarMappingView::getStartOpIdx));
    }
    
    public VisitOrder methodsFirst(final boolean methodsFirst) {
        this.methodsFirst = methodsFirst;
        return this;
    }
    
    public VisitOrder fieldsFirst() {
        return this.methodsFirst(false);
    }
    
    public VisitOrder methodsFirst() {
        return this.methodsFirst(true);
    }
    
    public VisitOrder methodVarsFirst(final boolean varsFirst) {
        this.methodVarsFirst = varsFirst;
        return this;
    }
    
    public VisitOrder methodArgsFirst() {
        return this.methodVarsFirst(false);
    }
    
    public VisitOrder methodVarsFirst() {
        return this.methodVarsFirst(true);
    }
    
    public static <T extends MappingTreeView.ElementMappingView> Comparator<T> compareBySrcName() {
        return (a, b) -> compare(a.getSrcName(), b.getSrcName());
    }
    
    public static <T extends MappingTreeView.MemberMappingView> Comparator<T> compareBySrcNameDesc() {
        return (a, b) -> {
            final int cmp = compare(a.getSrcName(), b.getSrcName());
            return (cmp != 0) ? cmp : compare(a.getSrcDesc(), b.getSrcDesc());
        };
    }
    
    public static Comparator<MappingTreeView.ElementMappingView> compareBySrcNameShortFirst() {
        return (a, b) -> compareShortFirst(a.getSrcName(), b.getSrcName());
    }
    
    public static int compare(@Nullable final String a, @Nullable final String b) {
        if (a == null || b == null) {
            return compareNullLast(a, b);
        }
        return a.compareTo(b);
    }
    
    public static int compareShortFirst(@Nullable final String a, @Nullable final String b) {
        if (a == null || b == null) {
            return compareNullLast(a, b);
        }
        final int cmp = a.length() - b.length();
        return (cmp != 0) ? cmp : a.compareTo(b);
    }
    
    public static int compareShortFirst(final String a, final int startA, final int endA, final String b, final int startB, final int endB) {
        final int lenA = endA - startA;
        final int ret = Integer.compare(lenA, endB - startB);
        if (ret != 0) {
            return ret;
        }
        for (int i = 0; i < lenA; ++i) {
            final char ca = a.charAt(startA + i);
            final char cb = b.charAt(startB + i);
            if (ca != cb) {
                return ca - cb;
            }
        }
        return 0;
    }
    
    public static int byNameShortFirstNestaware(@Nullable final String a, @Nullable final String b) {
        if (a == null || b == null) {
            return compareNullLast(a, b);
        }
        int pos = 0;
        do {
            final int endA = a.indexOf(36, pos);
            final int endB = b.indexOf(36, pos);
            final int ret = compareShortFirst(a, pos, (endA >= 0) ? endA : a.length(), b, pos, (endB >= 0) ? endB : b.length());
            if (ret != 0) {
                return ret;
            }
            if (endA < 0 != endB < 0) {
                return (endA < 0) ? -1 : 1;
            }
            pos = endA + 1;
        } while (pos > 0);
        return 0;
    }
    
    public static int compareNullLast(@Nullable final String a, @Nullable final String b) {
        if (a == null) {
            if (b == null) {
                return 0;
            }
            return 1;
        }
        else {
            if (b == null) {
                return -1;
            }
            return a.compareTo(b);
        }
    }
    
    public <T extends MappingTreeView.ClassMappingView> Collection<T> sortClasses(final Collection<T> classes) {
        return sort(classes, this.classComparator);
    }
    
    public <T extends MappingTreeView.FieldMappingView> Collection<T> sortFields(final Collection<T> fields) {
        return sort(fields, this.fieldComparator);
    }
    
    public <T extends MappingTreeView.MethodMappingView> Collection<T> sortMethods(final Collection<T> methods) {
        return sort(methods, this.methodComparator);
    }
    
    public <T extends MappingTreeView.MethodArgMappingView> Collection<T> sortMethodArgs(final Collection<T> args) {
        return sort(args, this.methodArgComparator);
    }
    
    public <T extends MappingTreeView.MethodVarMappingView> Collection<T> sortMethodVars(final Collection<T> vars) {
        return sort(vars, this.methodVarComparator);
    }
    
    private static <T> Collection<T> sort(final Collection<T> inputs, final Comparator<? super T> comparator) {
        if (comparator == null || inputs.size() < 2) {
            return inputs;
        }
        final List<T> ret = new ArrayList<T>((Collection<? extends T>)inputs);
        ret.sort(comparator);
        return ret;
    }
    
    public boolean isMethodsFirst() {
        return this.methodsFirst;
    }
    
    public boolean isMethodVarsFirst() {
        return this.methodVarsFirst;
    }
}
