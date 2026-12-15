package pt.up.fe.specs.fortran.ast.nodes.stmt.forall;

import org.suikasoft.jOptions.Interfaces.DataStore;
import pt.up.fe.specs.fortran.ast.nodes.FortranNode;
import pt.up.fe.specs.fortran.ast.nodes.stmt.AssignmentStmt;

import java.util.Collection;

public class ForallBodyAssignment extends ForallBodyConstruct {
    public ForallBodyAssignment(DataStore data, Collection<? extends FortranNode> children) {
        super(data, children);
    }

    public AssignmentStmt getAssignStmt() {
        return getChild(AssignmentStmt.class, 0);
    }

    @Override
    public String getCode() {
        return getAssignStmt().getCode();
    }
}
