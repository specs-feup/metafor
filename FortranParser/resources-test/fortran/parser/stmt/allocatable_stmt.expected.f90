PROGRAM ALLOCATABLE_STMT
    IMPLICIT NONE

    INTEGER :: scalar_var  ! Plain scalar variable
    REAL :: matrix  ! 2D array
    REAL :: scalar_coarray  ! Scalar coarray (1 co-dimension)
    REAL :: array_coarray  ! 1D array + 2 co-dimensions

    ALLOCATABLE :: scalar_var, matrix(:, :), scalar_coarray[:], array_coarray(:)[:, :]

    ALLOCATE(scalar_var)
    ALLOCATE(matrix(2, 2))
    ALLOCATE(scalar_coarray[*])
    ALLOCATE(array_coarray(5)[1:2, 1:*])

    scalar_var = 100
    matrix = 1.0
    scalar_coarray = 42.0
    array_coarray(1) = 3.14

    PRINT *, "Usual scalar var:", scalar_var
    PRINT *, "Matrix (1,1):", matrix(1, 1)
    PRINT *, "Scalar coarray:", scalar_coarray
    PRINT *, "Array coarray (1):", array_coarray(1)

    DEALLOCATE(scalar_var)
    DEALLOCATE(matrix)
    DEALLOCATE(scalar_coarray)
    DEALLOCATE(array_coarray)
END PROGRAM ALLOCATABLE_STMT