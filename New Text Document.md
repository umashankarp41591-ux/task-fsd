1\. Main Spring Boot application

package com.example.demo;



import org.springframework.boot.SpringApplication;

import org.springframework.boot.autoconfigure.SpringBootApplication;



@SpringBootApplication

public class DemoApplication {



&#x20;   public static void main(String\[] args) {

&#x20;       SpringApplication.run(DemoApplication.class, args);

&#x20;   }

}

Level 1 – Basic GET Mapping

BasicController.java

package com.example.demo.controller;



import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RestController;



@RestController

public class BasicController {



&#x20;   @GetMapping("/hello")

&#x20;   public String hello() {

&#x20;       return "Hello World";

&#x20;   }



&#x20;   @GetMapping("/student")

&#x20;   public String student() {

&#x20;       return "Welcome to Student Management System";

&#x20;   }



&#x20;   @GetMapping("/college")

&#x20;   public String college() {

&#x20;       return "Your College Name";

&#x20;   }



&#x20;   @GetMapping("/course")

&#x20;   public String course() {

&#x20;       return "Java Full Stack Development";

&#x20;   }



&#x20;   @GetMapping("/home")

&#x20;   public String home() {

&#x20;       return "Welcome to Home Page";

&#x20;   }



&#x20;   @GetMapping("/about")

&#x20;   public String about() {

&#x20;       return "About Our Application";

&#x20;   }



&#x20;   @GetMapping("/contact")

&#x20;   public String contact() {

&#x20;       return "Contact Us";

&#x20;   }



&#x20;   @GetMapping("/services")

&#x20;   public String services() {

&#x20;       return "Our Services";

&#x20;   }



&#x20;   @GetMapping("/api/company")

&#x20;   public String company() {

&#x20;       return "Your Company Name";

&#x20;   }



&#x20;   @GetMapping("/api/trainer")

&#x20;   public String trainer() {

&#x20;       return "Your Trainer Name";

&#x20;   }



&#x20;   @GetMapping("/api/department")

&#x20;   public String department() {

&#x20;       return "Computer Science and Business Systems";

&#x20;   }



&#x20;   @GetMapping("/api/location")

&#x20;   public String location() {

&#x20;       return "Karnataka";

&#x20;   }



&#x20;   @GetMapping("/api/status")

&#x20;   public String status() {

&#x20;       return "Server is running successfully";

&#x20;   }

}



Replace "Your College Name", "Your Company Name", and "Your Trainer Name" with your actual values.



Level 2 – Multiple GET Endpoints

StudentController.java

package com.example.demo.controller;



import org.springframework.web.bind.annotation.\*;



@RestController

public class StudentController {



&#x20;   @GetMapping("/students")

&#x20;   public String getStudents() {

&#x20;       return "List of all students";

&#x20;   }



&#x20;   @GetMapping("/students/active")

&#x20;   public String activeStudents() {

&#x20;       return "List of active students";

&#x20;   }



&#x20;   @GetMapping("/students/inactive")

&#x20;   public String inactiveStudents() {

&#x20;       return "List of inactive students";

&#x20;   }



&#x20;   @GetMapping("/students/count")

&#x20;   public String studentCount() {

&#x20;       return "Total number of students";

&#x20;   }



&#x20;   // Level 3

&#x20;   @PostMapping("/students")

&#x20;   public String addStudent() {

&#x20;       return "Student added successfully";

&#x20;   }



&#x20;   // Level 4

&#x20;   @PutMapping("/students")

&#x20;   public String updateStudent() {

&#x20;       return "Student updated successfully";

&#x20;   }



&#x20;   // Level 5

&#x20;   @DeleteMapping("/students")

&#x20;   public String deleteStudent() {

&#x20;       return "Student deleted successfully";

&#x20;   }



&#x20;   // Level 6

&#x20;   @GetMapping("/api/students")

&#x20;   public String getApiStudents() {

&#x20;       return "API list of students";

&#x20;   }



&#x20;   @PostMapping("/api/students")

&#x20;   public String addApiStudent() {

&#x20;       return "API student added successfully";

&#x20;   }



&#x20;   @PutMapping("/api/students")

&#x20;   public String updateApiStudent() {

&#x20;       return "API student updated successfully";

&#x20;   }



&#x20;   @DeleteMapping("/api/students")

&#x20;   public String deleteApiStudent() {

&#x20;       return "API student deleted successfully";

&#x20;   }



&#x20;   // Level 7

&#x20;   @GetMapping("/api/student/all")

&#x20;   public String allStudents() {

&#x20;       return "All students";

&#x20;   }



&#x20;   @GetMapping("/api/student/active")

&#x20;   public String apiActiveStudents() {

&#x20;       return "Active students";

&#x20;   }



&#x20;   @GetMapping("/api/student/inactive")

&#x20;   public String apiInactiveStudents() {

&#x20;       return "Inactive students";

&#x20;   }



&#x20;   // Level 8

&#x20;   @GetMapping("/api/student")

&#x20;   public String studentGet() {

&#x20;       return "Student GET request";

&#x20;   }



&#x20;   @PostMapping("/api/student")

&#x20;   public String studentPost() {

&#x20;       return "Student POST request";

&#x20;   }



&#x20;   @PutMapping("/api/student")

&#x20;   public String studentPut() {

&#x20;       return "Student PUT request";

&#x20;   }



&#x20;   @DeleteMapping("/api/student")

&#x20;   public String studentDelete() {

&#x20;       return "Student DELETE request";

&#x20;   }

}

ProductController.java

package com.example.demo.controller;



import org.springframework.web.bind.annotation.\*;



@RestController

public class ProductController {



&#x20;   // Level 2

&#x20;   @GetMapping("/products")

&#x20;   public String products() {

&#x20;       return "List of all products";

&#x20;   }



&#x20;   @GetMapping("/products/available")

&#x20;   public String availableProducts() {

&#x20;       return "Available products";

&#x20;   }



&#x20;   @GetMapping("/products/out-of-stock")

&#x20;   public String outOfStockProducts() {

&#x20;       return "Out-of-stock products";

&#x20;   }



&#x20;   @GetMapping("/products/count")

&#x20;   public String productCount() {

&#x20;       return "Total number of products";

&#x20;   }



&#x20;   // Level 3

&#x20;   @PostMapping("/products")

&#x20;   public String addProduct() {

&#x20;       return "Product added successfully";

&#x20;   }



&#x20;   // Level 4

&#x20;   @PutMapping("/products")

&#x20;   public String updateProduct() {

&#x20;       return "Product updated successfully";

&#x20;   }



&#x20;   // Level 5

&#x20;   @DeleteMapping("/products")

&#x20;   public String deleteProduct() {

&#x20;       return "Product deleted successfully";

&#x20;   }



&#x20;   // Level 6

&#x20;   @GetMapping("/api/products")

&#x20;   public String apiProducts() {

&#x20;       return "API list of products";

&#x20;   }



&#x20;   @PostMapping("/api/products")

&#x20;   public String apiAddProduct() {

&#x20;       return "API product added successfully";

&#x20;   }



&#x20;   @PutMapping("/api/products")

&#x20;   public String apiUpdateProduct() {

&#x20;       return "API product updated successfully";

&#x20;   }



&#x20;   @DeleteMapping("/api/products")

&#x20;   public String apiDeleteProduct() {

&#x20;       return "API product deleted successfully";

&#x20;   }



&#x20;   // Level 7

&#x20;   @GetMapping("/api/product/all")

&#x20;   public String allProducts() {

&#x20;       return "All products";

&#x20;   }



&#x20;   @GetMapping("/api/product/electronics")

&#x20;   public String electronics() {

&#x20;       return "Electronics products";

&#x20;   }



&#x20;   @GetMapping("/api/product/clothing")

&#x20;   public String clothing() {

&#x20;       return "Clothing products";

&#x20;   }



&#x20;   // Level 8

&#x20;   @GetMapping("/api/product")

&#x20;   public String productGet() {

&#x20;       return "Product GET request";

&#x20;   }



&#x20;   @PostMapping("/api/product")

&#x20;   public String productPost() {

&#x20;       return "Product POST request";

&#x20;   }



&#x20;   @PutMapping("/api/product")

&#x20;   public String productPut() {

&#x20;       return "Product PUT request";

&#x20;   }



&#x20;   @DeleteMapping("/api/product")

&#x20;   public String productDelete() {

&#x20;       return "Product DELETE request";

&#x20;   }

}

EmployeeController.java

package com.example.demo.controller;



import org.springframework.web.bind.annotation.\*;



@RestController

public class EmployeeController {



&#x20;   @GetMapping("/employees")

&#x20;   public String employees() {

&#x20;       return "List of all employees";

&#x20;   }



&#x20;   @GetMapping("/employees/developers")

&#x20;   public String developers() {

&#x20;       return "List of developers";

&#x20;   }



&#x20;   @GetMapping("/employees/trainers")

&#x20;   public String trainers() {

&#x20;       return "List of trainers";

&#x20;   }



&#x20;   @GetMapping("/employees/managers")

&#x20;   public String managers() {

&#x20;       return "List of managers";

&#x20;   }



&#x20;   @PostMapping("/employees")

&#x20;   public String addEmployee() {

&#x20;       return "Employee created successfully";

&#x20;   }



&#x20;   @PutMapping("/employees")

&#x20;   public String updateEmployee() {

&#x20;       return "Employee updated successfully";

&#x20;   }



&#x20;   @DeleteMapping("/employees")

&#x20;   public String deleteEmployee() {

&#x20;       return "Employee deleted successfully";

&#x20;   }



&#x20;   // Level 6

&#x20;   @GetMapping("/api/employees")

&#x20;   public String apiEmployees() {

&#x20;       return "API list of employees";

&#x20;   }



&#x20;   @PostMapping("/api/employees")

&#x20;   public String apiAddEmployee() {

&#x20;       return "API employee created successfully";

&#x20;   }



&#x20;   @PutMapping("/api/employees")

&#x20;   public String apiUpdateEmployee() {

&#x20;       return "API employee updated successfully";

&#x20;   }



&#x20;   @DeleteMapping("/api/employees")

&#x20;   public String apiDeleteEmployee() {

&#x20;       return "API employee deleted successfully";

&#x20;   }



&#x20;   // Level 7

&#x20;   @GetMapping("/api/employee/all")

&#x20;   public String allEmployees() {

&#x20;       return "All employees";

&#x20;   }



&#x20;   @GetMapping("/api/employee/developers")

&#x20;   public String apiDevelopers() {

&#x20;       return "Developer employees";

&#x20;   }



&#x20;   @GetMapping("/api/employee/testers")

&#x20;   public String testers() {

&#x20;       return "Tester employees";

&#x20;   }



&#x20;   // Level 8

&#x20;   @GetMapping("/api/employee")

&#x20;   public String employeeGet() {

&#x20;       return "Employee GET request";

&#x20;   }



&#x20;   @PostMapping("/api/employee")

&#x20;   public String employeePost() {

&#x20;       return "Employee POST request";

&#x20;   }



&#x20;   @PutMapping("/api/employee")

&#x20;   public String employeePut() {

&#x20;       return "Employee PUT request";

&#x20;   }



&#x20;   @DeleteMapping("/api/employee")

&#x20;   public String employeeDelete() {

&#x20;       return "Employee DELETE request";

&#x20;   }

}

BookController.java

package com.example.demo.controller;



import org.springframework.web.bind.annotation.\*;



@RestController

public class BookController {



&#x20;   @GetMapping("/books")

&#x20;   public String books() {

&#x20;       return "List of all books";

&#x20;   }



&#x20;   @GetMapping("/books/java")

&#x20;   public String javaBooks() {

&#x20;       return "Java books";

&#x20;   }



&#x20;   @GetMapping("/books/python")

&#x20;   public String pythonBooks() {

&#x20;       return "Python books";

&#x20;   }



&#x20;   @GetMapping("/books/database")

&#x20;   public String databaseBooks() {

&#x20;       return "Database books";

&#x20;   }



&#x20;   @PostMapping("/books")

&#x20;   public String addBook() {

&#x20;       return "Book added successfully";

&#x20;   }



&#x20;   @PutMapping("/books")

&#x20;   public String updateBook() {

&#x20;       return "Book updated successfully";

&#x20;   }



&#x20;   @DeleteMapping("/books")

&#x20;   public String deleteBook() {

&#x20;       return "Book deleted successfully";

&#x20;   }



&#x20;   // Level 6

&#x20;   @GetMapping("/api/books")

&#x20;   public String apiBooks() {

&#x20;       return "API list of books";

&#x20;   }



&#x20;   @PostMapping("/api/books")

&#x20;   public String apiAddBook() {

&#x20;       return "API book added successfully";

&#x20;   }



&#x20;   @PutMapping("/api/books")

&#x20;   public String apiUpdateBook() {

&#x20;       return "API book updated successfully";

&#x20;   }



&#x20;   @DeleteMapping("/api/books")

&#x20;   public String apiDeleteBook() {

&#x20;       return "API book deleted successfully";

&#x20;   }

}

CourseController.java

package com.example.demo.controller;



import org.springframework.web.bind.annotation.\*;



@RestController

public class CourseController {



&#x20;   @GetMapping("/courses")

&#x20;   public String courses() {

&#x20;       return "List of all courses";

&#x20;   }



&#x20;   @GetMapping("/courses/java")

&#x20;   public String javaCourses() {

&#x20;       return "Java courses";

&#x20;   }



&#x20;   @GetMapping("/courses/python")

&#x20;   public String pythonCourses() {

&#x20;       return "Python courses";

&#x20;   }



&#x20;   @GetMapping("/courses/mern")

&#x20;   public String mernCourses() {

&#x20;       return "MERN courses";

&#x20;   }



&#x20;   @PostMapping("/courses")

&#x20;   public String addCourse() {

&#x20;       return "Course created successfully";

&#x20;   }



&#x20;   @PutMapping("/courses")

&#x20;   public String updateCourse() {

&#x20;       return "Course updated successfully";

&#x20;   }



&#x20;   @DeleteMapping("/courses")

&#x20;   public String deleteCourse() {

&#x20;       return "Course deleted successfully";

&#x20;   }



&#x20;   // Level 6

&#x20;   @GetMapping("/api/courses")

&#x20;   public String apiCourses() {

&#x20;       return "API list of courses";

&#x20;   }



&#x20;   @PostMapping("/api/courses")

&#x20;   public String apiAddCourse() {

&#x20;       return "API course created successfully";

&#x20;   }



&#x20;   @PutMapping("/api/courses")

&#x20;   public String apiUpdateCourse() {

&#x20;       return "API course updated successfully";

&#x20;   }



&#x20;   @DeleteMapping("/api/courses")

&#x20;   public String apiDeleteCourse() {

&#x20;       return "API course deleted successfully";

&#x20;   }



&#x20;   // Level 7

&#x20;   @GetMapping("/api/course/all")

&#x20;   public String allCourses() {

&#x20;       return "All courses";

&#x20;   }



&#x20;   @GetMapping("/api/course/java")

&#x20;   public String apiJavaCourses() {

&#x20;       return "Java courses";

&#x20;   }



&#x20;   @GetMapping("/api/course/python")

&#x20;   public String apiPythonCourses() {

&#x20;       return "Python courses";

&#x20;   }



&#x20;   @GetMapping("/api/course/react")

&#x20;   public String reactCourses() {

&#x20;       return "React courses";

&#x20;   }



&#x20;   // Level 8

&#x20;   @GetMapping("/api/course")

&#x20;   public String courseGet() {

&#x20;       return "Course GET request";

&#x20;   }



&#x20;   @PostMapping("/api/course")

&#x20;   public String coursePost() {

&#x20;       return "Course POST request";

&#x20;   }



&#x20;   @PutMapping("/api/course")

&#x20;   public String coursePut() {

&#x20;       return "Course PUT request";

&#x20;   }



&#x20;   @DeleteMapping("/api/course")

&#x20;   public String courseDelete() {

&#x20;       return "Course DELETE request";

&#x20;   }

}

Level 7 – Orders

OrderController.java

package com.example.demo.controller;



import org.springframework.web.bind.annotation.\*;



@RestController

public class OrderController {



&#x20;   @GetMapping("/api/orders")

&#x20;   public String orders() {

&#x20;       return "All orders";

&#x20;   }



&#x20;   @GetMapping("/api/orders/pending")

&#x20;   public String pendingOrders() {

&#x20;       return "Pending orders";

&#x20;   }



&#x20;   @GetMapping("/api/orders/completed")

&#x20;   public String completedOrders() {

&#x20;       return "Completed orders";

&#x20;   }



&#x20;   @GetMapping("/api/orders/cancelled")

&#x20;   public String cancelledOrders() {

&#x20;       return "Cancelled orders";

&#x20;   }



&#x20;   // Level 8

&#x20;   @GetMapping("/api/order")

&#x20;   public String orderGet() {

&#x20;       return "Order GET request";

&#x20;   }



&#x20;   @PostMapping("/api/order")

&#x20;   public String orderPost() {

&#x20;       return "Order POST request";

&#x20;   }



&#x20;   @PutMapping("/api/order")

&#x20;   public String orderPut() {

&#x20;       return "Order PUT request";

&#x20;   }



&#x20;   @DeleteMapping("/api/order")

&#x20;   public String orderDelete() {

&#x20;       return "Order DELETE request";

&#x20;   }

}

Level 9 – Real-World APIs

CollegeController.java

package com.example.demo.controller;



import org.springframework.web.bind.annotation.\*;



@RestController

public class CollegeController {



&#x20;   @GetMapping("/api/college")

&#x20;   public String college() {

&#x20;       return "College Management System";

&#x20;   }



&#x20;   @GetMapping("/api/college/students")

&#x20;   public String students() {

&#x20;       return "College students";

&#x20;   }



&#x20;   @GetMapping("/api/college/faculty")

&#x20;   public String faculty() {

&#x20;       return "College faculty";

&#x20;   }



&#x20;   @PostMapping("/api/college/student")

&#x20;   public String addStudent() {

&#x20;       return "College student added successfully";

&#x20;   }



&#x20;   @PutMapping("/api/college/student")

&#x20;   public String updateStudent() {

&#x20;       return "College student updated successfully";

&#x20;   }



&#x20;   @DeleteMapping("/api/college/student")

&#x20;   public String deleteStudent() {

&#x20;       return "College student deleted successfully";

&#x20;   }

}

LibraryController.java

package com.example.demo.controller;



import org.springframework.web.bind.annotation.\*;



@RestController

public class LibraryController {



&#x20;   @GetMapping("/api/library/books")

&#x20;   public String books() {

&#x20;       return "Library books";

&#x20;   }



&#x20;   @GetMapping("/api/library/members")

&#x20;   public String members() {

&#x20;       return "Library members";

&#x20;   }



&#x20;   @PostMapping("/api/library/book")

&#x20;   public String addBook() {

&#x20;       return "Library book added successfully";

&#x20;   }



&#x20;   @PutMapping("/api/library/book")

&#x20;   public String updateBook() {

&#x20;       return "Library book updated successfully";

&#x20;   }



&#x20;   @DeleteMapping("/api/library/book")

&#x20;   public String deleteBook() {

&#x20;       return "Library book deleted successfully";

&#x20;   }

}

FoodController.java

package com.example.demo.controller;



import org.springframework.web.bind.annotation.\*;



@RestController

public class FoodController {



&#x20;   @GetMapping("/api/food")

&#x20;   public String food() {

&#x20;       return "All food items";

&#x20;   }



&#x20;   @GetMapping("/api/food/veg")

&#x20;   public String vegFood() {

&#x20;       return "Vegetarian food";

&#x20;   }



&#x20;   @GetMapping("/api/food/nonveg")

&#x20;   public String nonVegFood() {

&#x20;       return "Non-vegetarian food";

&#x20;   }



&#x20;   @PostMapping("/api/food")

&#x20;   public String addFood() {

&#x20;       return "Food added successfully";

&#x20;   }



&#x20;   @PutMapping("/api/food")

&#x20;   public String updateFood() {

&#x20;       return "Food updated successfully";

&#x20;   }



&#x20;   @DeleteMapping("/api/food")

&#x20;   public String deleteFood() {

&#x20;       return "Food deleted successfully";

&#x20;   }

}

MovieController.java

package com.example.demo.controller;



import org.springframework.web.bind.annotation.\*;



@RestController

public class MovieController {



&#x20;   @GetMapping("/api/movies")

&#x20;   public String movies() {

&#x20;       return "All movies";

&#x20;   }



&#x20;   @GetMapping("/api/movies/available")

&#x20;   public String availableMovies() {

&#x20;       return "Available movies";

&#x20;   }



&#x20;   @GetMapping("/api/movies/upcoming")

&#x20;   public String upcomingMovies() {

&#x20;       return "Upcoming movies";

&#x20;   }



&#x20;   @PostMapping("/api/movies")

&#x20;   public String addMovie() {

&#x20;       return "Movie added successfully";

&#x20;   }



&#x20;   @PutMapping("/api/movies")

&#x20;   public String updateMovie() {

&#x20;       return "Movie updated successfully";

&#x20;   }



&#x20;   @DeleteMapping("/api/movies")

&#x20;   public String deleteMovie() {

&#x20;       return "Movie deleted successfully";

&#x20;   }

}

Level 10 – Challenge Controllers

BankController.java

package com.example.demo.controller;



import org.springframework.web.bind.annotation.\*;



@RestController

public class BankController {



&#x20;   @GetMapping("/api/bank/accounts")

&#x20;   public String accounts() {

&#x20;       return "All bank accounts";

&#x20;   }



&#x20;   @PostMapping("/api/bank/account")

&#x20;   public String addAccount() {

&#x20;       return "Bank account created successfully";

&#x20;   }



&#x20;   @PutMapping("/api/bank/account")

&#x20;   public String updateAccount() {

&#x20;       return "Bank account updated successfully";

&#x20;   }



&#x20;   @DeleteMapping("/api/bank/account")

&#x20;   public String deleteAccount() {

&#x20;       return "Bank account deleted successfully";

&#x20;   }

}

HospitalController.java

package com.example.demo.controller;



import org.springframework.web.bind.annotation.\*;



@RestController

public class HospitalController {



&#x20;   @GetMapping("/api/hospital/patients")

&#x20;   public String patients() {

&#x20;       return "All hospital patients";

&#x20;   }



&#x20;   @GetMapping("/api/hospital/doctors")

&#x20;   public String doctors() {

&#x20;       return "All hospital doctors";

&#x20;   }



&#x20;   @PostMapping("/api/hospital/patient")

&#x20;   public String addPatient() {

&#x20;       return "Patient added successfully";

&#x20;   }



&#x20;   @PutMapping("/api/hospital/patient")

&#x20;   public String updatePatient() {

&#x20;       return "Patient updated successfully";

&#x20;   }



&#x20;   @DeleteMapping("/api/hospital/patient")

&#x20;   public String deletePatient() {

&#x20;       return "Patient deleted successfully";

&#x20;   }

}

PlacementController.java

package com.example.demo.controller;



import org.springframework.web.bind.annotation.\*;



@RestController

public class PlacementController {



&#x20;   @GetMapping("/api/placement/students")

&#x20;   public String students() {

&#x20;       return "Placement students";

&#x20;   }



&#x20;   @GetMapping("/api/placement/companies")

&#x20;   public String companies() {

&#x20;       return "Placement companies";

&#x20;   }



&#x20;   @GetMapping("/api/placement/drives")

&#x20;   public String drives() {

&#x20;       return "Placement drives";

&#x20;   }



&#x20;   @PostMapping("/api/placement/student")

&#x20;   public String addStudent() {

&#x20;       return "Placement student added successfully";

&#x20;   }



&#x20;   @PutMapping("/api/placement/student")

&#x20;   public String updateStudent() {

&#x20;       return "Placement student updated successfully";

&#x20;   }



&#x20;   @DeleteMapping("/api/placement/student")

&#x20;   public String deleteStudent() {

&#x20;       return "Placement student deleted successfully";

&#x20;   }

}

LMSController.java

package com.example.demo.controller;



import org.springframework.web.bind.annotation.\*;



@RestController

public class LMSController {



&#x20;   @GetMapping("/api/lms/courses")

&#x20;   public String courses() {

&#x20;       return "LMS courses";

&#x20;   }



&#x20;   @GetMapping("/api/lms/students")

&#x20;   public String students() {

&#x20;       return "LMS students";

&#x20;   }



&#x20;   @GetMapping("/api/lms/trainers")

&#x20;   public String trainers() {

&#x20;       return "LMS trainers";

&#x20;   }



&#x20;   @PostMapping("/api/lms/course")

&#x20;   public String addCourse() {

&#x20;       return "LMS course created successfully";

&#x20;   }



&#x20;   @PutMapping("/api/lms/course")

&#x20;   public String updateCourse() {

&#x20;       return "LMS course updated successfully";

&#x20;   }



&#x20;   @DeleteMapping("/api/lms/course")

&#x20;   public String deleteCourse() {

&#x20;       return "LMS course deleted successfully";

&#x20;   }

}

ExpenseController.java

package com.example.demo.controller;



import org.springframework.web.bind.annotation.\*;



@RestController

public class ExpenseController {



&#x20;   @GetMapping("/api/expenses")

&#x20;   public String expenses() {

&#x20;       return "All expenses";

&#x20;   }



&#x20;   @GetMapping("/api/expenses/monthly")

&#x20;   public String monthlyExpenses() {

&#x20;       return "Monthly expenses";

&#x20;   }



&#x20;   @GetMapping("/api/expenses/yearly")

&#x20;   public String yearlyExpenses() {

&#x20;       return "Yearly expenses";

&#x20;   }



&#x20;   @PostMapping("/api/expenses")

&#x20;   public String addExpense() {

&#x20;       return "Expense added successfully";

&#x20;   }



&#x20;   @PutMapping("/api/expenses")

&#x20;   public String updateExpense() {

&#x20;       return "Expense updated successfully";

&#x20;   }



&#x20;   @DeleteMapping("/api/expenses")

&#x20;   public String deleteExpense() {

&#x20;       return "Expense deleted successfully";

&#x20;   }

}

Important mapping concept



The main thing these exercises are teaching is:



@GetMapping("/students")



handles:



GET /students



while:



@PostMapping("/students")



handles:



POST /students



and:



@PutMapping("/students")



handles:



PUT /students



and:



@DeleteMapping("/students")



handles:



DELETE /students



So the same URL can have different methods without causing a mapping conflict.



For example:



@GetMapping("/api/student")

public String getStudent() {

&#x20;   return "GET student";

}



@PostMapping("/api/student")

public String addStudent() {

&#x20;   return "POST student";

}



This is exactly the HTTP-method combination being practiced in Level 8.



You can test the endpoints using Postman, IntelliJ's HTTP Client, or a browser for the GET endpoints. For example:



GET http://localhost:8080/hello

GET http://localhost:8080/students

GET http://localhost:8080/api/status

GET http://localhost:8080/api/course/java

POST http://localhost:8080/students

PUT http://localhost:8080/students

DELETE http://localhost:8080/students

