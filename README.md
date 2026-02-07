# LearnTrack-
        +----------------+
        |   Person       |
        |----------------|
        | id             |
        | firstName      |
        | lastName       |
        | email          |
        +--------^-------+
                 |
        +--------+-------+
        |   Student      |
        |----------------|
        | batch          |
        | active         |
        +----------------+

        +----------------+
        |   Course       |
        |----------------|
        | id             |
        | courseName     |
        | description    |
        | durationWeeks  |
        | active         |
        +----------------+

        +----------------+
        |  Enrollment    |
        |----------------|
        | id             |
        | studentId      |
        | courseId       |
        | status         |
        +----------------+

        +-------------------+
        | StudentService    |
        +-------------------+
        | addStudent()      |
        | findById()        |
        | listStudents()    |
        +-------------------+
