PROGRAM FORALL_CONSTRUCT
    IMPLICIT NONE

    INTEGER :: i, j
    INTEGER :: mat(3, 3)

    FORALL (i = 1:3, j = 1:3)
        mat(i, j) = 0
    END FORALL

    FORALL (i = 1:3, j = 1:3, i <= j)
        mat(i, j) = merge(1, 5, i == j)
    END FORALL

    PRINT *, "Row 1:", mat(1, :)
    PRINT *, "Row 2:", mat(2, :)
    PRINT *, "Row 3:", mat(3, :)
END PROGRAM FORALL_CONSTRUCT