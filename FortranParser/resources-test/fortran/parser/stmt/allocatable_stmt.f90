program allocatable_stmt
    implicit none

    integer :: scalar_var           ! Plain scalar variable
    real    :: matrix               ! 2D array
    real    :: scalar_coarray       ! Scalar coarray (1 co-dimension)
    real    :: array_coarray        ! 1D array + 2 co-dimensions

    allocatable :: scalar_var, matrix(:, :), scalar_coarray[:], array_coarray(:)[:, :]

    allocate(scalar_var)
    allocate(matrix(2, 2))
    allocate(scalar_coarray[*])
    allocate(array_coarray(5)[1:2, 1:*])

    scalar_var = 100
    matrix = 1.0
    scalar_coarray = 42.0
    array_coarray(1) = 3.14

    print *, "Usual scalar var:", scalar_var
    print *, "Matrix (1,1):", matrix(1, 1)
    print *, "Scalar coarray:", scalar_coarray
    print *, "Array coarray (1):", array_coarray(1)

    deallocate(scalar_var)
    deallocate(matrix)
    deallocate(scalar_coarray)
    deallocate(array_coarray)
end program allocatable_stmt