package pt.up.fe.specs.fortran.ast.nodes.stmt.forall;

import org.suikasoft.jOptions.Interfaces.DataStore;
import pt.up.fe.specs.fortran.ast.nodes.FortranNode;
import pt.up.fe.specs.fortran.ast.nodes.stmt.pointerassign.PointerAssignStmt;

import java.util.Collection;

public class ForallPointerAssignment extends ForallAssignment {
    public ForallPointerAssignment(DataStore data, Collection<? extends FortranNode> children) {
        super(data, children);
    }

    public PointerAssignStmt getPointerAssignStmt() {
        return getChild(PointerAssignStmt.class, 0);
    }
}
