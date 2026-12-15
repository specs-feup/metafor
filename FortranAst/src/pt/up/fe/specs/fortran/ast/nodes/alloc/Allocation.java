package pt.up.fe.specs.fortran.ast.nodes.alloc;

import org.suikasoft.jOptions.Datakey.DataKey;
import org.suikasoft.jOptions.Datakey.KeyFactory;
import org.suikasoft.jOptions.Interfaces.DataStore;
import pt.up.fe.specs.fortran.ast.nodes.FortranNode;
import pt.up.fe.specs.fortran.ast.nodes.expr.dataref.AllocObject;
import pt.up.fe.specs.fortran.ast.nodes.specification.coshape.AllocCoarraySpec;
import pt.up.fe.specs.fortran.ast.nodes.specification.shape.ExplicitShape;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Allocation extends FortranNode {
    public Allocation(DataStore data, Collection<? extends FortranNode> children) {
        super(data, children);
    }

    public AllocObject getObject() {
        return getChild(AllocObject.class);
    }

    public List<ExplicitShape> getShapes() {
        return getChildrenOf(ExplicitShape.class);
    }

    public Optional<AllocCoarraySpec> getCoarraySpec() {
        return getChildTry(AllocCoarraySpec.class, getNumChildren() - 1);
    }

    @Override
    public String getCode() {
        var objectCode = getObject().getCode();

        var shapes = getShapes();
        var shapesCode = shapes.isEmpty() ? ""
                : shapes.stream()
                        .map(ExplicitShape::getCode)
                        .collect(Collectors.joining(", ", "(", ")"));

        var coarraySpecCode = getCoarraySpec()
                .map(AllocCoarraySpec::getCode)
                .orElse("");

        return objectCode + shapesCode + coarraySpecCode;
    }
}
