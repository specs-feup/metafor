package pt.up.fe.specs.fortran.ast.nodes.stmt.nullifystmt;

import org.suikasoft.jOptions.Interfaces.DataStore;
import pt.up.fe.specs.fortran.ast.nodes.FortranNode;

import java.util.Collection;

public abstract class Pointer extends FortranNode {
    public Pointer(DataStore data, Collection<? extends FortranNode> children) {
        super(data, children);
    }
}
