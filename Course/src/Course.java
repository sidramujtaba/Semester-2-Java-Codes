public class Course
{
    // The starting size of the students array.
    private static final int DEFAULT_CAPACITY = 5;

    // Stores the name of the course.
    private String courseName;

    // Stores the names of enrolled students.
    private String[] students;

    // Stores how many students are currently enrolled.
    private int numberOfStudents;


    // Constructor: creates a new Course object.
    public Course(String courseName)
    {
        // Save the received course name in the object.
        this.courseName = courseName;

        // Create an array with space for 5 students.
        this.students = new String[DEFAULT_CAPACITY];

        // A new course initially has no students.
        this.numberOfStudents = 0;
    }


    // Returns the name of the course.
    public String getCourseName()
    {
        return courseName;
    }


    // Adds a student to the course.
    public void addStudent(String student)
    {
        // Check whether the students array is full.
        if (numberOfStudents == students.length)
        {
            // Create a new array twice the size of the old array.
            String[] newStudents =
                    new String[students.length * 2];

            // Copy every student from the old array
            // into the new larger array.
            for (int i = 0; i < students.length; i++)
            {
                newStudents[i] = students[i];
            }

            // Make students refer to the new larger array.
            students = newStudents;
        }

        // Put the new student in the next empty position.
        students[numberOfStudents] = student;

        // Increase the number of enrolled students.
        numberOfStudents++;
    }


    // Removes a student from the course.
    public void dropStudent(String student)
    {
        // -1 means the student has not been found yet.
        int index = -1;

        // Search through the enrolled students.
        for (int i = 0; i < numberOfStudents; i++)
        {
            // Check whether the current name matches.
            if (students[i].equals(student))
            {
                // Save the position of the student.
                index = i;

                // Stop searching because the student was found.
                break;
            }
        }

        // If index is still -1, the student was not found.
        if (index == -1)
        {
            return;
        }

        // Move all students after the removed student
        // one position to the left.
        for (int i = index;
             i < numberOfStudents - 1;
             i++)
        {
            students[i] = students[i + 1];
        }

        // Remove the duplicated value from the last position.
        students[numberOfStudents - 1] = null;

        // Decrease the number of enrolled students.
        numberOfStudents--;
    }


    // Returns an array containing only enrolled students.
    public String[] getStudents()
    {
        // Create an array with the exact number of students.
        String[] currentStudents =
                new String[numberOfStudents];

        // Copy enrolled students into the new array.
        for (int i = 0; i < numberOfStudents; i++)
        {
            currentStudents[i] = students[i];
        }

        // Send the new array back to the caller.
        return currentStudents;
    }


    // Returns the number of enrolled students.
    public int getNumberOfStudents()
    {
        return numberOfStudents;
    }


    // Removes all students from the course.
    public void clear()
    {
        // Create a new empty array of the original size.
        students = new String[DEFAULT_CAPACITY];

        // The course now contains zero students.
        numberOfStudents = 0;
    }
}