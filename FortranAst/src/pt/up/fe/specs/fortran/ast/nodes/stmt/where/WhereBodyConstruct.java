package pt.up.fe.specs.fortran.ast.nodes.stmt.where;

import org.suikasoft.jOptions.Interfaces.DataStore;
import pt.up.fe.specs.fortran.ast.nodes.FortranNode;

import java.util.Collection;

public abstract class WhereBodyConstruct extends FortranNode {
    public WhereBodyConstruct(DataStore data, Collection<? extends FortranNode> children) {
        super(data, children);
    }
}
