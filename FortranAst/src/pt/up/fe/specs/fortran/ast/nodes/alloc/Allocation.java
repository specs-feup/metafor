package pt.up.fe.specs.fortran.ast.nodes.alloc;

import org.suikasoft.jOptions.Datakey.DataKey;
import org.suikasoft.jOptions.Datakey.KeyFactory;
import org.suikasoft.jOptions.Interfaces.DataStore;
import pt.up.fe.specs.fortran.ast.nodes.FortranNode;
import pt.up.fe.specs.fortran.ast.nodes.expr.dataref.AllocObject;
import pt.up.fe.specs.fortran.ast.nodes.specification.shape.ExplicitShape;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Allocation extends FortranNode {
    public static final DataKey<Boolean> HAS_COARRAY_SHAPE = KeyFactory.bool("hasCoarrayShape");

    public Allocation(DataStore data, Collection<? extends FortranNode> children) {
        super(data, children);
    }

    public AllocObject getObject() {
        return getChild(AllocObject.class);
    }

    public List<ExplicitShape> getArrayShapes() {
        var shapes = getChildrenOf(ExplicitShape.class);

        return get(HAS_COARRAY_SHAPE) ? shapes.subList(0, shapes.size() - 1) : shapes;
    }

    public Optional<ExplicitShape> getCoarrayShape() {
        return get(HAS_COARRAY_SHAPE)
                ? getChildTry(ExplicitShape.class, getNumChildren() - 1)
                : Optional.empty();
    }

    @Override
    public String getCode() {
        var objectCode = getObject().getCode();

        var arrayShapes = getArrayShapes();
        var arrayShapesCode = arrayShapes.isEmpty() ? ""
                : arrayShapes.stream()
                        .map(ExplicitShape::getCode)
                        .collect(Collectors.joining(", ", "(", ")"));

        var coarrayShapeCode = getCoarrayShape()
                .map(shape -> "[" + shape.getCode() + "]")
                .orElse("");

        return objectCode + arrayShapesCode + coarrayShapeCode;
    }
}
