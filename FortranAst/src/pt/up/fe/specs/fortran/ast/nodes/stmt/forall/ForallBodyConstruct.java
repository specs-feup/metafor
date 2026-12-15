package pt.up.fe.specs.fortran.ast.nodes.stmt.forall;

import org.suikasoft.jOptions.Interfaces.DataStore;
import pt.up.fe.specs.fortran.ast.nodes.FortranNode;

import java.util.Collection;

public abstract class ForallBodyConstruct extends FortranNode {
    public ForallBodyConstruct(DataStore data, Collection<? extends FortranNode> children) {
        super(data, children);
    }
}
