package com.example.studentcourseregistrationsystem

// Keep lists of students, courses, and enrollments in memory
val students = mutableListOf<Student>()
val courses = mutableListOf<Course>()
val enrollments = mutableListOf<Enrollment>()

fun main() {
    println("\n=== Student Course Registration System ===")
    // Loop to keep the application running until the user chooses to exit
    var isRunning = true
    while (isRunning) {
        displayMenu()
        print("Your selection: ")
        val input = readlnOrNull()?.trim()

        // Use a when expression to handle user choices
        when (input) {
            "1" -> registerNewStudent()
            "2" -> createNewCourse()
            "3" -> enrollStudentInCourse()
            "4" -> viewCourseStudents()
            "5" -> viewAllStudents()
            "6" -> viewAllCourses()
            "7", "exit" -> {
                println("Goodbye! Application closing...")
                isRunning = false
            }
            else -> println("Invalid option. Please type a number from 1 to 7.")
        }

        if (isRunning) println("\n--- Returning to Main Menu ---\n")
    }
}

fun displayMenu() {
    println("--- MAIN MENU ---")
    println("1. Register new student")
    println("2. Create new course")
    println("3. Enroll student in course")
    println("4. View each course students")
    println("5. View all students")
    println("6. View all courses")
    println("7. Exit")
    println("\nHOW TO USE:\n•Type a number (1-7) to select an option " +
            "\n• Press Enter to confirm your choice " +
            "\n• Type 7 0r 'exit' to quit the application \n")
}

fun registerNewStudent() {
    println("\n--- Register New Student ---")

    print("Enter Student ID (E.g. ST001): ")
    val id = readlnOrNull() ?:
    return
    if (students.any { it.id == id}) {
        println("Error Student ID $id already exists.")
        return
    }

    print("Enter Student Name: ")
    val name = readlnOrNull() ?:
    return

    print("Enter Student Email (Option, press enter to skip): ")
    val emailInput = readlnOrNull()
    val email = if (emailInput.isNullOrBlank()) null else emailInput

    print("Enter Student Major: ")
    val major = readlnOrNull() ?:
    return

    val newStudent = Student(id, name, email, major)
    students.add(newStudent)
    println("Success: Student ${newStudent.name} ($id) registered")
}

fun createNewCourse(){
    println("\n--- Create New Course ---")
    print("Enter Course ID (E.g. ST001): ")
    val courseId = readlnOrNull() ?:
    return

    if (courses.any {it.courseId == courseId}) {
        println("Error: Course ID $courseId already exists.")
        return
    }

    print("Enter Course Name: ")
    val courseName = readlnOrNull() ?:
    return

    print("Enter Course Credits (E.g. 7): ")
    val credits = readlnOrNull()?.toIntOrNull()
    if (credits == null || credits <= 0) {
        println("Error: Invalid number of credits.")
        return
    }

    val newCourse = Course(courseId, courseName, credits)
    courses.add(newCourse)
    println("Success: Course ${newCourse.courseName} ${newCourse.courseId} created with ${newCourse.credits} credits.")
}

fun enrollStudentInCourse() {
    println("\n--- Enroll Student in Course ---")
    print("Enter Student ID to enroll: ")
    val studentId = readlnOrNull() ?: return
    val student = students.find { it.id == studentId }

    if (student == null) {
        println("Error: Student with ID $studentId not found.")
        return
    }

    print("Enter Course ID for enrollment: ")
    val courseId = readlnOrNull() ?: return
    val course = courses.find { it.courseId == courseId }

    if (course == null) {
        println("Error: Course with ID $courseId not found.")
        return
    }

    // Check if already enrolled
    if (enrollments.any { it.studentId == studentId && it.courseId == courseId }) {
        println("Error: Student ${student.name} is already enrolled in ${course.courseName}.")
        return
    }

    val newEnrollment = Enrollment(studentId, courseId) // Create Enrollment object
    enrollments.add(newEnrollment) // Add to enrollments list
    println("Success: ${student.name} enrolled in ${course.courseName}!")
}

fun viewCourseStudents() {
    println("\n--- View Students by Course ---")
    print("Enter Course ID to view enrolled students: ")
    val courseId = readlnOrNull() ?: return

    val course = courses.find { it.courseId == courseId }
    if (course == null) { // Handle case when course doesn't exist
        println("Error: Course with ID $courseId not found.")
        return
    }

    // Filter enrollments for the specified course ID
    val studentsInCourse = enrollments
        .filter { it.courseId == courseId }
        .mapNotNull { studentEnrollment ->
            // For each enrollment, find and display the student details
            students.find { it.id == studentEnrollment.studentId }
        }

    println("\nStudents enrolled in ${course.courseName} (${course.courseId}): ${studentsInCourse.size} total")

    if (studentsInCourse.isEmpty()) { // Handle case when course has no students
        println("No students are currently enrolled in this course.")
        return
    }

    studentsInCourse.forEach { student ->
        println("ID: ${student.id} | Name: ${student.name} | Major: ${student.major}")
    }
}

fun viewAllStudents() {
    println("\n--- View All Students (${students.size} Total) ---")
    if (students.isEmpty()) {
        println("No students registered yet.")
        return
    }

    students.forEach {student ->
        println("ID: ${student.id} | Name: ${student.name} | Major: ${student.major} | Email: ${student.email ?: "N/A"}")
    }
}

fun viewAllCourses() {
    println("\n--- View All Courses (${courses.size} Total) ---")
    if (courses.isEmpty()) {
        println("No courses created yet.")
        return
    }

    courses.forEach { course ->
        // Calculate enrollment count
        val enrollmentCount = enrollments.count { it.courseId == course.courseId }

        // Display course details clearly 
        println("ID: ${course.courseId} | Name: ${course.courseName} | Credits: ${course.credits} | Students Enrolled: $enrollmentCount")
    }
}

