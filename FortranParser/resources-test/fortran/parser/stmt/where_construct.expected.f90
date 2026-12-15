PROGRAM WHERE_CONSTRUCT
    IMPLICIT NONE

    REAL :: values(5) = [-4.0, 0.0, 2.0, -1.0, 5.0]
    REAL :: result(5)

    ! Masked array assignment across three mutually exclusive cases
    WHERE (values > 0.0)
        result = 1.0 / values  ! Only runs where values > 0
    ELSEWHERE (values < 0.0)
        result = abs(values)  ! Runs where values <= 0 AND values < 0
    ELSEWHERE
        result = -99.0  ! Runs for remaining elements (values == 0)
    END WHERE

    PRINT *, "Values:", values
    PRINT *, "Result:", result

END PROGRAM WHERE_CONSTRUCT