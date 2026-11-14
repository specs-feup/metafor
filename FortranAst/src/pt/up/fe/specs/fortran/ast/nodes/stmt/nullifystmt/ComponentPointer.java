package pt.up.fe.specs.fortran.ast.nodes.stmt.nullifystmt;

import org.suikasoft.jOptions.Interfaces.DataStore;
import pt.up.fe.specs.fortran.ast.nodes.FortranNode;
import pt.up.fe.specs.fortran.ast.nodes.expr.dataref.StructureComponent;

import java.util.Collection;

public class ComponentPointer extends Pointer {
    public ComponentPointer(DataStore data, Collection<? extends FortranNode> children) {
        super(data, children);
    }

    public StructureComponent getComponent() {
        return getChild(StructureComponent.class, 0);
    }

    @Override
    public String getCode() {
        return getComponent().getCode();
    }
}
